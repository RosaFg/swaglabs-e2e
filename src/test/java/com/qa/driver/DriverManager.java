package com.qa.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.InputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public final class DriverManager {
    private static AndroidDriver driver;
    private static final Properties CFG = new Properties();

    static {
        try (InputStream in = DriverManager.class.getResourceAsStream("/config.properties")) {
            CFG.load(in);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo leer config.properties", e);
        }
    }

    private DriverManager() {}

    /** Permite sobreescribir con -Dclave=valor desde Maven o IntelliJ. */
    private static String cfg(String key) {
        return System.getProperty(key, CFG.getProperty(key, ""));
    }

    public static AndroidDriver start() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setUdid(cfg("device.name"))
                .setAppPackage(cfg("app.package"))
                .setAppActivity(cfg("app.activity"))
                .setNoReset(false)
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));
        if (!cfg("platform.version").isBlank()) {
            options.setPlatformVersion(cfg("platform.version"));
        }
        driver = new AndroidDriver(new URL(cfg("appium.url")), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        return driver;
    }

    public static AndroidDriver get() {
        return driver;
    }

    public static void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
