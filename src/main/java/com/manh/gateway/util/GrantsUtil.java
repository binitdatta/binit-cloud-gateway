//package com.manh.gateway.util;
//
//
//
//import com.manh.cp.fw.core.rest.RestApiResponse;
//import com.manh.cp.fw.entity.client.dto.MessageDTO;
//import com.manh.cp.organization.organization.client.dto.GrantDTO;
//import org.apache.commons.lang3.StringUtils;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.*;
//import org.springframework.stereotype.Component;
//import org.springframework.util.CollectionUtils;
//import org.springframework.web.client.RestClientException;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.util.UriComponentsBuilder;
//import org.springframework.web.util.UriTemplate;
//
//import java.util.*;
//
//@Component
//public class GrantsUtil {
//
//    private static final Logger logger = LoggerFactory.getLogger(GrantsUtil.class);
//
//    private final GrantsCacheWrapper cacheWrapper;
//    private final RestTemplate restClient;
//    private final AccessTokenHelper accessTokenHelper;
//
//    @Value("${application.rest.protocol:http}")
//    private String urlScheme;
//
//    private static final String COMPONENT_NAME = "COM-MANH-CP-ORGANIZATION";
//    private static final String ORG_GRANTS_URL = "/api/organization/grant/list/grantsForUser/";
//
//    public GrantsUtil(GrantsCacheWrapper cacheWrapper,
//                      RestTemplate restClient,
//                      AccessTokenHelper accessTokenHelper) {
//        this.cacheWrapper = cacheWrapper;
//        this.restClient = restClient;
//        this.accessTokenHelper = accessTokenHelper;
//    }
//
//    public List<GrantDTO> getUserGrants(String userId, String organizationId, String tenantId) {
//        logger.trace(">> Entering getUserGrants()");
//        String grantsKey = StringUtils.isEmpty(tenantId)
//                ? userId + "::" + organizationId
//                : tenantId + "::" + userId + "::" + organizationId;
//
//        return cacheWrapper.put(grantsKey,
//                key -> fetchGrantsFromOrgComponent(userId, organizationId, tenantId));
//    }
//
//    private List<GrantDTO> fetchGrantsFromOrgComponent(String userId, String organizationId, String tenantId) {
//        List<GrantDTO> allGrants = null;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
//
//        String accessToken = accessTokenHelper.getAdminAccessToken(tenantId);
//        headers.setBearerAuth(accessToken);
//
//        String uri = UriComponentsBuilder
//                .fromHttpUrl(urlScheme + "://" + COMPONENT_NAME.toUpperCase() + ORG_GRANTS_URL + userId)
//                .queryParam("organizationId", organizationId)
//                .build(false)
//                .toUriString();
//
//        try {
//            ResponseEntity<RestApiResponse<List<GrantDTO>>> response = restClient.exchange(
//                    uri,
//                    HttpMethod.GET,
//                    new HttpEntity<>(headers),
//                    new ParameterizedTypeReference<>() {}
//            );
//
//            if (response.getStatusCode() != HttpStatus.OK) {
//                logger.error("Error fetching grants for user {}, org {}, tenant {}: {}",
//                        userId, organizationId, tenantId,
//                        Optional.ofNullable(response.getBody())
//                                .map(RestApiResponse::getData)
//                                .filter(MessageDTO.class::isInstance)
//                                .map(MessageDTO.class::cast)
//                                .map(MessageDTO::getDescription)
//                                .orElse("Unknown error"));
//                return allGrants;
//            }
//
//            allGrants = response.getBody().getData();
//
//            if (CollectionUtils.isEmpty(allGrants)) {
//                logger.warn("No grants found for user {}, org {}, tenant {}", userId, organizationId, tenantId);
//            } else {
//                logger.info("Found {} grants for user {}, org {}, tenant {}", allGrants.size(), userId, organizationId, tenantId);
//            }
//
//        } catch (RestClientException e) {
//            logger.error("Exception while fetching grants for user {}, org {}, tenant {}", userId, organizationId, tenantId, e);
//            throw new RuntimeException("Failed to fetch user grants", e);
//        }
//
//        return allGrants;
//    }
//
//    public void clearCache() {
//        cacheWrapper.clearCache();
//    }
//
//    public int getCacheSize() {
//        return cacheWrapper.getCache().size();
//    }
//
//    public Set<String> getCacheKeys() {
//        return cacheWrapper.getCache().keySet();
//    }
//
//    public List<GrantDTO> getContents(String cacheKey) {
//        return cacheWrapper.getCache().get(cacheKey);
//    }
//
//    // Proxy methods to the cache wrapper
//    public Collection<?> getAuthorizedURIs(String tenantId, String userId, String organization, String method) {
//        return cacheWrapper.getAuthorizedURIs(tenantId, userId, organization, method);
//    }
//
//    public void addAccessToURI(String tenantId, String userId, String organization, String method, UriTemplate uriTemplate) {
//        logger.debug("Granting access: tenant {}, user {}, org {}, method {}, uriTemplate {}",
//                tenantId, userId, organization, method, uriTemplate.toString());
//        cacheWrapper.addAccessToURI(tenantId, userId, organization, method, uriTemplate);
//    }
//
//    public boolean isUserAlreadyClearedForURI(String tenantId, String userId, String organization, String method, String requestURI) {
//        return cacheWrapper.isUserAlreadyClearedForURI(tenantId, userId, organization, method, requestURI);
//    }
//
//    @Deprecated
//    public Collection<?> getAuthorizedURIs(String userId, String organization, String method) {
//        return getAuthorizedURIs(null, userId, organization, method);
//    }
//
//    @Deprecated
//    public void addAccessToURI(String userId, String organization, String method, UriTemplate uriTemplate) {
//        addAccessToURI(null, userId, organization, method, uriTemplate);
//    }
//
//    @Deprecated
//    public boolean isUserAlreadyClearedForURI(String userName, String organization, String method, String requestURI) {
//        return isUserAlreadyClearedForURI(null, userName, organization, method, requestURI);
//    }
//}
//
