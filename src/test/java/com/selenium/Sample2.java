package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Sample2 {
	
	@Test(description="valid details")

	public  void login1() throws InterruptedException {
		
		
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
		
	        
	        driver.close();

	}
	
	  
	@Test(description="Invalid details")

	public  void login2() throws InterruptedException {
		
		 WebDriver driver = new EdgeDriver();

		 driver.get("https://www.saucedemo.com/");

	        Thread.sleep(4000);

	        
	        WebElement lg = driver.findElement(By.id("user-name"));
	        lg.sendKeys("invalid_user");

	        
	        WebElement ps = driver.findElement(By.id("password"));
	        ps.sendKeys("hello@123");
	        
	        Thread.sleep(4000);

	       
	        WebElement btn = driver.findElement(By.id("login-button"));
	        btn.click();
		
	        
	        driver.close();
		
	}

}
