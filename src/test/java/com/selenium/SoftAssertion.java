
package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {

    WebDriver driver = new EdgeDriver();

    @Test
    public void FirstTest() throws InterruptedException {

        SoftAssert soft = new SoftAssert();

        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        Thread.sleep(4000);

        // 1st Assertion - Title checking
        String actual = driver.getTitle();
        System.out.println(actual);

        String exp = "Myntra";

        soft.assertEquals(actual, exp);
        System.out.println("1st assertion completed");

        // 2nd Assertion - Search bar visibility
        WebElement search = driver.findElement(By.name("q"));

        soft.assertTrue(search.isDisplayed());
        System.out.println("2nd assertion completed");

       

        // Report all assertion failures
        soft.assertAll();
    }
}
