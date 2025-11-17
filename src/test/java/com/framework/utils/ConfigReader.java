package com.framework.utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop = new Properties();

    public static void load() {
        try (InputStream is = new FileInputStream("config/config.properties")) {
            prop.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}
