package com.mweka.natwende.cache;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@ApplicationScoped
public class CacheProvider {

    private final ConcurrentMap<String, ConcurrentMap<Object, Object>> caches = new ConcurrentHashMap<>();

    public ConcurrentMap<Object, Object> getCache(String cacheName) {
        return caches.computeIfAbsent(cacheName, ignored -> new ConcurrentHashMap<>());
    }
}
