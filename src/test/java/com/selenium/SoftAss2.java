package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAss2 {

    WebDriver driver;

    @Test
    public void FirstTest() throws InterruptedException {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        Thread.sleep(4000);

        SoftAssert soft = new SoftAssert();

        // 1st Assertion - Title checking
        String actual = driver.getTitle();
        String exp = "Myntra";

        soft.assertEquals(actual, exp);

        System.out.println("1st assertion completed");

        soft.assertAll();
        
    }

    @Test
    public void SecondTest() throws InterruptedException {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        Thread.sleep(4000);

        SoftAssert soft = new SoftAssert();

        // 2nd Assertion - Search bar visibility
        WebElement search = driver.findElement(By.name("q"));

        soft.assertTrue(search.isDisplayed());

        System.out.println("2nd assertion completed");

        soft.assertAll();
        
    }
}