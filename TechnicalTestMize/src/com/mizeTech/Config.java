package com.mizeTech;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private final Properties props = new Properties();

    public Config(String filename) {
        try (FileInputStream input = new FileInputStream(filename)) {
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + filename, e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }

    public String getOrDefault(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }
}