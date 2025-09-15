package com.november.journalApp.cache;

import com.november.journalApp.entity.AppCacheEntity;
import com.november.journalApp.repository.AppCacheRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public enum keys {
        WEATHER_API,
        QUOTES_API;
    }

    @Autowired
    private AppCacheRepo appCacheRepo;

    public Map<String, String> APP_CACHE;

    @PostConstruct
    public void init() {
        APP_CACHE = new HashMap<>();
        List<AppCacheEntity> all = appCacheRepo.findAll();
        for(AppCacheEntity entity : all) {
            APP_CACHE.put(entity.getKey(), entity.getValue());
        }
    }
}
