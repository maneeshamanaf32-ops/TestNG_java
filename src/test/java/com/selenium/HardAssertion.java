
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class HardAssertion {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");
    }

    // TEST 1 - TITLE CHECKING

    @Test
    public void titleTest() {

        String actualtitle = driver.getTitle();

        System.out.println("Actual Title: " + actualtitle);

        Assert.assertNotEquals(actualtitle, "Myntra");

        System.out.println("Title Test Passed");
    }


    // TEST 2 - LOGIN TEXT CHECKING

    @Test
    public void loginTest() {

        WebElement login = driver.findElement(By.xpath("//span[text()='Login']"));

        String actualtext = login.getText();

        System.out.println("Login Text: " + actualtext);

        Assert.assertEquals(actualtext, "Login");

        System.out.println("Login Testessss Passed");
    }


    // TEST 3 - SEARCH BOX VISIBILITY

    @Test
    public void searchTest() {

        WebElement search = driver.findElement(
            By.xpath("//input[@placeholder='Search for Products, Brands and More']")
        );

        search.sendKeys("iPhone 17");

        String actual = search.getAttribute("value");

        String expected = "Samsung";

        Assert.assertEquals(actual, expected);

        System.out.println("Search Test Passed");

    }


    @AfterMethod
    public void close() {

        driver.quit();
    }
}
