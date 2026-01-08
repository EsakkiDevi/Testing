package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class AmazonTest {
    public static void main(String args[]) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
      //  driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
        driver.get("https://www.amazon.in/");
      // WebElement searchbox=driver.findElement(By.id("twotabsearchtextbox"));
      
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("twotabsearchtextbox")
            )
        );

        searchBox.sendKeys("Iphone x");
        
        driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
        driver.findElement(By.linkText("iPhone 15 (128 GB) - Blue")).click();
        if (driver.findElements(By.id("quantity")).size() > 0) {
            Select qty = new Select(driver.findElement(By.id("quantity")));
            qty.selectByValue("2");
            System.out.println("Quantity selected");
        } else {
            System.out.println("Quantity option not available for this product");
        }
        
        driver.findElement(By.id("add-to-cart-button")).click();
        
    }
}
