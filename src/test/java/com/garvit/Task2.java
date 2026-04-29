package com.garvit;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task2 extends BaseTest {

    @BeforeMethod
    public void startSession() throws MalformedURLException {

        setup("Galaxy Search Test");
    }

    @Test
    public void galaxyTest() {

        try {

            driver.get("https://www.amazon.com");

            driver.manage().window().maximize();

            WebElement searchBox = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[@id='twotabsearchtextbox']"))
            );

            searchBox.click();

            searchBox.sendKeys("Samsung Galaxy");

            WebElement searchButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[@id='nav-search-submit-button']"))
            );

            searchButton.click();

            WebElement addToCartButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[@id='a-autoid-1-announce']"))
            );

            addToCartButton.click();

            WebElement priceText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@id='a10f49e5-8147-4409-aaae-6fbd305c9cf0']/div/div/div/div/span/div/div/div/div[2]/div/div/div[4]/div[1]/div/div[1]/div/div[1]/a/span/span[2]/span[2]"))
            );

            String textValue = priceText.getText();

            System.out.println("Task2 Price: " + textValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void closeSession() {

        tearDown();
    }
}