package com.gts.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class LoginAssertion {

    @Test
    public void verifyLoginFunctionality() {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Wait setup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            // Step 1: Open Touchpoint login page
            driver.get("https://ucm.easysys.co.uk/");

            // Step 2: Click "Sign in with Microsoft"
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='email-div']/div[3]/div[2]/a"))).click();

            // Step 3: Enter username
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0116")))
                .sendKeys("prashantkumar@4plconsultancy.co.uk");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            // Step 4: Enter password
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0118")))
                .sendKeys("Touchpoint567@");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            // Step 5: Handle "Stay signed in?" prompt
            try {
                WebElement staySignedInBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9")));
                staySignedInBtn.click();
            } catch (Exception e) {
                System.out.println("Stay signed in prompt not shown.");
            }

            // Step 6: Assertion - Wait until URL contains dashboard/client info
            wait.until(ExpectedConditions.urlContains("clientselection"));

            // Assertion: Title contains "Client Selection"
            String actualTitle = driver.getTitle();
            Assert.assertTrue(actualTitle.contains("Client Selection"), "Login failed - Unexpected page title!");

            // Assertion: Dashboard element is visible
            WebElement clientCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5/a[contains(text(), 'Test Client')]")));
            Assert.assertTrue(clientCard.isDisplayed(), "Login failed - Client card not visible!");

            System.out.println("✅ Login Test Passed Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("❌ Test failed due to exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
