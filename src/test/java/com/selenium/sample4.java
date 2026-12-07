
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class sample4 {

    WebDriver driver;

    @BeforeGroups(groups="smoke")
    public void setup() {
        driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com/");
    }
    
    
    
    @Test(groups="smoke")

    public void login1() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

    }
    
    
    
    
   @Test(groups="invalid")
   
   public void login2() throws InterruptedException {

       driver.findElement(By.id("user-name")).sendKeys("invalid_user");

       driver.findElement(By.id("password")).sendKeys("@@@123");

       driver.findElement(By.id("login-button")).click();

   }
   
   


    @AfterGroups(groups="smoke")
    public void teardown() {

        driver.close();

    }
}
