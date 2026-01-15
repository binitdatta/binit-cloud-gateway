package com.manh.gateway.util;


import com.manh.cp.organization.organization.client.dto.ResourcesDTO;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriTemplate;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@Component
public class ResourcesCacheWrapper {

    private static final Logger logger = LoggerFactory.getLogger(ResourcesCacheWrapper.class);

    private Map<String, List<ResourcesDTO>> resourcesMap;
    private Map<String, UriTemplate> resourceToUriTemplateMap;

    @Value("${zuulserver.cache.resources.maxsize:50000}")
    private long maxCacheSize;

    @PostConstruct
    public void buildCache() {
        resourcesMap = new ConcurrentHashMap<>();
        resourceToUriTemplateMap = new ConcurrentHashMap<>();
        logger.info("ResourcesCacheWrapper initialized with max cache size {}", maxCacheSize);
    }

    public List<ResourcesDTO> put(String key, Function<? super String, ? extends List<ResourcesDTO>> mappingFunction) {
        return resourcesMap.computeIfAbsent(key, mappingFunction);
    }

    public UriTemplate getUriTemplate(String resourceUri) {
        // Fast path
        UriTemplate template = resourceToUriTemplateMap.get(resourceUri);
        if (template != null) {
            return template;
        }

        // Lock-free check and insert
        synchronized (resourceToUriTemplateMap) {
            if (resourceToUriTemplateMap.size() > maxCacheSize) {
                logger.warn("UriTemplate map exceeded {} entries. Clearing cache.", maxCacheSize);
                resourceToUriTemplateMap.clear();
            }
            return resourceToUriTemplateMap.computeIfAbsent(resourceUri, UriTemplate::new);
        }
    }

    @Scheduled(fixedDelayString = "${zuulserver.cache.resources.ttl:1209600000}")
    public void clearCache() {
        logger.info("Scheduled cache clear: Resources and URI templates");
        resourcesMap.clear();
        resourceToUriTemplateMap.clear();
    }

    public Map<String, List<ResourcesDTO>> getCache() {
        return resourcesMap;
    }

    public void remove(String resourceKey) {
        resourcesMap.remove(resourceKey);
        resourceToUriTemplateMap.clear(); // Aggressive invalidation
    }
}

