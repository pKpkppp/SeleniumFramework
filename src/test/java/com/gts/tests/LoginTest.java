package com.gts.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @BeforeTest
    public void launchApplication() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
        System.out.println("✅ Browser launched");
    }

    @AfterTest
    public void closeApplication() {
        driver.quit();
        System.out.println("✅ Browser closed");
    }

    @BeforeMethod
    public void connectToDB() {
        System.out.println("🔌 Simulated DB connection");
    }

    @AfterMethod
    public void disconnectFromDB() {
        System.out.println("🔌 Simulated DB disconnection");
    }

    @Test
    public void loginToTouchPointAndPerformNavigation() {
        try {
            // Step 1: Go to TouchPoint login
            driver.get("https://ucm.easysys.co.uk/");
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='email-div']/div[3]/div[2]/a"))).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0116")))
                .sendKeys("prashantkumar@4plconsultancy.co.uk");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0118")))
                .sendKeys("Touchpoint567@");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            // Handle optional "Stay signed in" prompt
            try {
                wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();
            } catch (Exception e) {
                System.out.println("ℹ️ No 'Stay signed in' prompt.");
            }

            wait.until(ExpectedConditions.urlContains("clientselection"));
            System.out.println("✅ Login successful. On client selection page.");

            // Step 2: Click "Test Client"
            WebElement testClientLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("/html/body/div[2]/div/div/div/div/div/div[2]/div/div/div[6]/div/div[2]/div/h5/a")));
            js.executeScript("arguments[0].scrollIntoView(true);", testClientLink);
            js.executeScript("arguments[0].click();", testClientLink);
            Thread.sleep(3000);
            
            

            // Step 3: Open settings
            WebElement settingButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='menuF']/div/div/div/div[2]/div/div[1]/div/ul/li/a/i")));
            js.executeScript("arguments[0].click();", settingButton);
            Thread.sleep(3000);
            
            

            // Step 4: Navigate to Users
            WebElement usersOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='testDiv']/ul/li[3]/a")));
            js.executeScript("arguments[0].click();", usersOption);
            Thread.sleep(3000);
            
            

            // Step 5: Click "Add User"
            WebElement addUserButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='addclientbutton']")));
            js.executeScript("arguments[0].click();", addUserButton);
            Thread.sleep(3000);
            
            
            

            // Step 5.1: Click Cancel to close the modal
            WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='previous_save']/button[1]")));
            js.executeScript("arguments[0].click();", cancelButton);
            System.out.println("✅ Cancelled Add User form.");
            Thread.sleep(3000);
            
            

            /**
             * ❓ Why pagination works only after cancel:
             * When 'Add User' modal is open, it overlays the main content, 
             * making underlying elements like pagination unclickable.
             * After clicking "Cancel", the modal disappears, 
             * restoring interactivity to the main page (e.g., pagination buttons).
             */

            // Step 6: Click on pagination (e.g., page 5)
            WebElement pagination = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='example_paginate']/span/a[5]")));
            js.executeScript("arguments[0].scrollIntoView(true);", pagination);
            js.executeScript("arguments[0].click();", pagination);
            System.out.println("✅ Pagination to page 5 clicked.");
            Thread.sleep(3000);
            

        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
        }
    }
}
