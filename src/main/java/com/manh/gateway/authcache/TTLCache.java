/*
 * Copyright &#169; 2023 Manhattan Associates, Inc. All Rights Reserved.
 *
 * Confidential, Proprietary and Trade Secrets Notice
 *
 * Use of this software is governed by a license agreement. This software
 * contains confidential, proprietary and trade secret information of
 * Manhattan Associates, Inc. and is protected under United States and
 * international copyright and other intellectual property laws. Use, disclosure,
 * reproduction, modification, distribution, or storage in a retrieval system in
 * any form or by any means is prohibited without the prior express written
 * permission of Manhattan Associates, Inc.
 *
 * Manhattan Associates, Inc.
 * 2300 Windy Ridge Parkway, 10th Floor
 * Atlanta, GA 30339 USA
 */
package com.manh.gateway.authcache;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TTLCache
{
    private final Map<String, CacheObject> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> T cache(String key, Object data, int ttl)
    {
        return (T) cache.put(key, new CacheObject(data, ttl * 1000L));
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key)
    {
        if (cache.containsKey(key))
        {
            CacheObject cacheObject = cache.get(key);
            if (!cacheObject.expired())
                return (T) cache.get(key).getData();
        }

        return null;
    }

    public void clearCache()
    {
        cache.clear();
    }

    private static class CacheObject
    {
        private final Object data;

        private final long cachedAt;

        private final long expirationDuration;

        CacheObject(Object data, long expirationDuration)
        {
            this.data = Objects.requireNonNull(data);
            this.expirationDuration = expirationDuration;
            this.cachedAt = System.currentTimeMillis();
        }

        Object getData()
        {
            return data;
        }

        long getCachedAt()
        {
            return cachedAt;
        }

        long getExpirationDuration()
        {
            return expirationDuration;
        }

        boolean expired()
        {
            return (cachedAt + expirationDuration < System.currentTimeMillis());
        }
    }
}
