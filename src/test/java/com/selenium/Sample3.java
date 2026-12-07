
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Sample3 {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    public void login1() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

    }

    @Test
    public void product() throws InterruptedException {

        login1();

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        Thread.sleep(4000);
    }

    @AfterMethod
    public void closeBrowser() {

        driver.quit();

    }
}
