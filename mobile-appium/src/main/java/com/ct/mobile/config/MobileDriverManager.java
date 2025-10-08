package com.ct.mobile.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.Capabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileDriverManager {
    public static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        return driver;
    }

    public static void startDriver(String platform, String serverUrl) {
        if (driver != null) return;

        Config cfg = new Config(platform);
        Capabilities caps = "ios".equalsIgnoreCase(platform)
                ? DesiredCapsFactory.forIOS(cfg)
                : DesiredCapsFactory.forAndroid(cfg);

        try {
            URL url = new URL(serverUrl != null ? serverUrl : System.getProperty("appiumServerUrl", "http://127.0.0.1:4723/"));
            driver = "ios".equalsIgnoreCase(platform)
                    ? new IOSDriver(url, caps)
                    : new AndroidDriver(url, caps);

            // Configurar esperas implícitas - Criterio 4
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Driver inicializado con esperas implícitas de 10 segundos");

        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void stopDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}
