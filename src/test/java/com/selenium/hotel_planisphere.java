
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class hotel_planisphere {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void signup() throws InterruptedException {

        driver.get("https://hotel-example-site.takeyaqa.dev/en-US/signup.html");

        driver.findElement(By.id("email"))
              .sendKeys("maneesha123@gmail.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("password-confirmation"))
              .sendKeys("Test@123");

        driver.findElement(By.id("username"))
              .sendKeys("Maneesha Manaph");

        driver.findElement(By.xpath("//label[contains(.,'PREMIUM Membership')]"))
              .click();

        driver.findElement(By.id("address"))
              .sendKeys("homee 1");

        driver.findElement(By.id("tel"))
              .sendKeys("70250899820");

        Select s = new Select(driver.findElement(By.id("gender")));

        s.selectByIndex(2);

        driver.findElement(By.id("birthday"))
              .sendKeys("31-10-2004");

        driver.findElement(By.id("notification")).click();

        driver.findElement(By.xpath("//button[text()='Sign up']")).click();

        Thread.sleep(3000);

        // Verify Signup

        Assert.assertTrue(
            driver.getCurrentUrl().contains("mypage"),
            "Signup Failed"
        );

        System.out.println("Signup Successful");

    }

    // LOGIN MODULE

    @Test(priority = 2)
    public void login() {

        driver.get("https://hotel-example-site.takeyaqa.dev/en-US/login.html");

        driver.findElement(By.id("email"))
              .sendKeys("maneesha123@gmail.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // Verify Login

        Assert.assertTrue(
            driver.getCurrentUrl().contains("mypage"),
            "Login Failed"
        );

        System.out.println("Login Successful");
        
    }
        
        
     // RESERVATION MODULE

        @Test(priority = 3)
        public void reserve() {

            driver.get("https://hotel-example-site.takeyaqa.dev/en-US/plans.html");
            
            driver.findElement(By.xpath("//a[@href='./reserve.html?plan-id=0']")).click();
            
            driver.findElement(By.id("date")).sendKeys("20-12-2026");
            
            driver.findElement(By.id("term")).sendKeys("3");
            
            driver.findElement(By.id("head-count")).sendKeys("2");
            
            driver.findElement(By.id("breakfast")).click();

            driver.findElement(By.id("early-check-in")).click();
            
            driver.findElement(By.id("username")).sendKeys("Maneesha");
            
            Select s = new Select(driver.findElement(By.id("contact")));

            s.selectByIndex(2);
            
            
            driver.findElement(By.id("comment")).sendKeys("hyyyy");
            
            
            
            

            
        }

    }

    
    


