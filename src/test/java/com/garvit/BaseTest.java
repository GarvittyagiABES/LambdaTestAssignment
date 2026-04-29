package com.garvit;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

    public RemoteWebDriver driver;
    public WebDriverWait wait;

    public void setup(String testName) throws MalformedURLException {

        MutableCapabilities capabilities = new MutableCapabilities();

        capabilities.setCapability("browserName", "chrome");
        capabilities.setCapability("browserVersion", "latest");
        capabilities.setCapability("platformName", "Windows 10");

        HashMap<String, Object> ltOptions = new HashMap<>();

        ltOptions.put("build", "Amazon Parallel Build");
        ltOptions.put("name", testName);
        ltOptions.put("video", true);

        capabilities.setCapability("lt:options", ltOptions);

        driver = new RemoteWebDriver(
                new URL("https://garvittyaginawla:LT_nCVL30yTrXoKWhWS87fi3VgEhniLRk73985VLEzqvMimHec@hub.lambdatest.com/wd/hub"),
                capabilities
        );

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}