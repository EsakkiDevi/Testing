package com.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class sauceECommerce {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // IMPORTANT LINE
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

        driver.get("https://www.saucedemo.com/");
        System.out.println("Application opened");

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
              .click();
        System.out.println("Login successful");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
              .click();
        System.out.println("Product added");

        driver.findElement(By.className("shopping_cart_link"))
              .click();
        System.out.println("Cart opened");

        // NOW checkout will be found
        driver.findElement(By.id("checkout"))
              .click();
        System.out.println("Checkout page opened");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("Browser closed");
    }
}
