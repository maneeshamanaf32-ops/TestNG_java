
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class sample1 {

    @Test
    public void loginTest() throws InterruptedException {

        WebDriver driver = new EdgeDriver();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(4000);

        
        WebElement lg = driver.findElement(By.id("user-name"));
        lg.sendKeys("standard_user");

        
        WebElement ps = driver.findElement(By.id("password"));
        ps.sendKeys("secret_sauce");
        
        Thread.sleep(4000);

       
        WebElement btn = driver.findElement(By.id("login-button"));
        btn.click();

       
        
    }
}
