package com.gts.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;

import java.time.Duration;

public class TouchPointLeads {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
        System.out.println("🚀 Browser launched and setup complete.");
    }

    @Test
    public void loginAndAddContact() {
        try {
            // --- Step 1: Go to URL and login ---
            driver.get("https://ucm.easysys.co.uk/");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='email-div']/div[3]/div[2]/a"))).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0116")))
                    .sendKeys("prashantkumar@4plconsultancy.co.uk");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("i0118")))
                    .sendKeys("Touchpoint567@");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click(); // Submit password

            // Optional: Handle "Stay signed in"
            try {
                wait.until(ExpectedConditions.elementToBeClickable(By.id("idSIButton9"))).click();
            } catch (Exception ignored) {
                System.out.println("ℹ️ 'Stay signed in' prompt not shown.");
            }

            wait.until(ExpectedConditions.urlContains("clientselection"));
            System.out.println("✅ Login successful.");

            // --- Step 2: Click on "Test Client" ---
            WebElement testClientElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h5/a[contains(text(), 'Test Client')]")));
            js.executeScript("arguments[0].click();", testClientElement);
            Thread.sleep(3000);

            // --- Step 3: Navigate to Address Book > Contact ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cssmenu']/ul/li[1]/a"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cssmenu']/ul/li[1]/ul/li[1]/a"))).click();
            Thread.sleep(3000);

            // --- Step 8: Click on View button for the first contact ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='example']/tbody/tr[1]/td[2]/a/i"))).click();
            Thread.sleep(3000);

            // --- Step 9: Click on Convert Lead button ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div/div/div/div/div[1]/div/div[2]/div[1]/a"))).click();
            Thread.sleep(2000);

            // --- Step 10: Confirm conversion (Yes, Convert to Lead) ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[14]/div/div[3]/button[1]"))).click();
            Thread.sleep(2000);

            // --- Step 11: Click OK on confirmation dialog ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[14]/div/div[3]/button[1]"))).click();
            Thread.sleep(3000);

            // --- Step 12: Navigate to Sales > Lead ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cssmenu']/ul/li[3]/a"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cssmenu']/ul/li[3]/ul/li[1]/a"))).click();
            Thread.sleep(3000);

            // --- Step 13: Click on View button for the first lead ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='example']/tbody/tr[1]/td[1]/a/i"))).click();
            Thread.sleep(3000);

            System.out.println("✅ Lead conversion and navigation to Sales > Lead completed.");

        } catch (Exception e) {
            System.err.println("❌ Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Browser closed.");
        }
    }
}
