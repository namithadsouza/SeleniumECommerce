package org.ecommerce.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties prop = new Properties();
    static {
        try (InputStream inputStream = ConfigReader.class.getResourceAsStream("/config.properties")){
            if(inputStream==null){
                throw new ExceptionInInitializerError("unable to read config.properties");
            }
            prop.load(inputStream);
        }catch (IOException e){
            throw new RuntimeException("config.properties not found");
        }
    }

    public static String get(String key) {
        String value = System.getProperty(key, prop.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static String get(String key, String defaultValue) {
        return System.getProperty(key, prop.getProperty(key, defaultValue)).trim();
    }
}
