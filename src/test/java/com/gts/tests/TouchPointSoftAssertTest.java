package com.gts.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class TouchPointSoftAssertTest {

    @Test
    public void verifyLoginWithSoftAssertions() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.manage().window().maximize();

        SoftAssert softAssert = new SoftAssert();  // ✅ Initialize SoftAssert

        try {
            driver.get("https://ucm.easysys.co.uk/");

            // Step 1: Microsoft login link
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='email-div']/div[3]/div[2]/a"))).click();

            // Step 2: Enter email
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0116")))
                .sendKeys("prashantkumar@4plconsultancy.co.uk");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            // Step 3: Enter password
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0118")))
                .sendKeys("Touchpoint567@");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            // Step 4: Handle Stay Signed In prompt
            try {
                WebElement stayBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9")));
                stayBtn.click();
            } catch (Exception e) {
                System.out.println("Stay signed in prompt not displayed.");
            }

            // Step 5: Assert URL contains 'clientselection'
            wait.until(ExpectedConditions.urlContains("clientselection"));
            String currentUrl = driver.getCurrentUrl();
            softAssert.assertTrue(currentUrl.contains("clientselection"),
                "❌ URL does not contain 'clientselection'");

            // Step 6: Assert page title
            String actualTitle = driver.getTitle();
            softAssert.assertTrue(actualTitle.contains("Client Selection"),
                "❌ Title does not contain 'Client Selection'");

            // Step 7: Assert Test Client card exists
            WebElement clientCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5/a[contains(text(), 'Test Client')]")));
            softAssert.assertTrue(clientCard.isDisplayed(),
                "❌ 'Test Client' card not visible");

            System.out.println("⚠️ Test executed, verifying all soft assertions...");
            softAssert.assertAll();  // ✅ Report all collected failures

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
