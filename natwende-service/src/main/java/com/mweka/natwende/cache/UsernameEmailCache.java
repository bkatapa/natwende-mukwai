package com.mweka.natwende.cache;

import java.util.concurrent.ConcurrentHashMap;

import jakarta.annotation.PostConstruct;

import jakarta.inject.Inject;

import jakarta.inject.Singleton;
import io.quarkus.runtime.Startup;
import com.mweka.natwende.service.util.ServiceLocator;

@Singleton

@Startup

public class UsernameEmailCache {
	@Inject
	private ServiceLocator serviceLocator;
	
	@PostConstruct
	public void init() {
		new ConcurrentHashMap<>();		
	}
	
	public void updateCacheMap() {
		
	}
}
