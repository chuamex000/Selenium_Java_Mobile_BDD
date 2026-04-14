package com.kevin.qa.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class TestBase {
    public static AndroidDriver driver;

    public static void setup() throws MalformedURLException {
        if (driver == null) {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName("KevinEmulator");
            options.setApp("C:\\Users\\Kevin\\Downloads\\ApiDemos-debug.apk");
            options.setAutomationName("UiAutomator2");
            options.setAppWaitDuration(Duration.ofSeconds(30));

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        } else {
            // Ito ang importante: Reset app state bago ang next scenario
            driver.terminateApp("io.appium.android.apis");
            driver.activateApp("io.appium.android.apis");
        }
    }
}