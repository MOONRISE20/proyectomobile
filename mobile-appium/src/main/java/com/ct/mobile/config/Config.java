package com.ct.mobile.config;

import java.io.File;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private final Properties properties = new Properties();

    public Config(String platform) {
        String file = "/config/" + ("ios".equalsIgnoreCase(platform) ? "ios.properties" : "android.properties");
        try (InputStream is = getClass().getResourceAsStream(file)) {
            if (is == null) {
                throw new IllegalStateException("No se encontró el archivo de configuración: " + file);
            }
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración", e);
        }
        properties.putAll(System.getProperties());

        // Convertir ruta relativa del APK a absoluta
        normalizeAppPath();
    }

    private void normalizeAppPath() {
        String appPath = properties.getProperty("app");
        if (appPath != null && !appPath.isEmpty()) {
            File appFile = new File(appPath);
            if (!appFile.isAbsolute()) {
                // Convertir a ruta absoluta desde el directorio del proyecto
                appFile = new File(System.getProperty("user.dir"), appPath);
            }
            if (!appFile.exists()) {
                throw new IllegalStateException("El APK no existe en: " + appFile.getAbsolutePath());
            }
            properties.setProperty("app", appFile.getAbsolutePath());
            System.out.println("✓ APK encontrado: " + appFile.getAbsolutePath());
        }
    }

    public String get(String key) {
        return properties.getProperty(key);
    }
}
