package com.example.device.service;

import com.example.device.config.StorageProperties;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class MonitoringService {

    private final JdbcTemplate jdbcTemplate;
    private final StorageProperties storageProperties;

    public MonitoringService(JdbcTemplate jdbcTemplate, StorageProperties storageProperties) {
        this.jdbcTemplate = jdbcTemplate;
        this.storageProperties = storageProperties;
    }

    public Map<String, Object> overview() {
        Map<String, Object> data = new LinkedHashMap<>();
        File storage = new File(storageProperties.getRootDir());
        data.put("serverTime", LocalDateTime.now());
        data.put("storagePath", storage.getAbsolutePath());
        data.put("storageTotalMb", storage.exists() ? storage.getTotalSpace() / 1024 / 1024 : 0);
        data.put("storageFreeMb", storage.exists() ? storage.getFreeSpace() / 1024 / 1024 : 0);
        data.put("databaseStatus", databaseStatus());
        data.put("databaseTime", jdbcTemplate.queryForObject("select now()", String.class));
        return data;
    }

    private String databaseStatus() {
        Integer value = jdbcTemplate.queryForObject("select 1", Integer.class);
        return value != null && value == 1 ? "UP" : "DOWN";
    }
}
