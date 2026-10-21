package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.ExtentTestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Base.BaseClassMobile.driver;

public class CLoginWebExecutivePageForArabicApproval {

    public static WebDriver webDriver;
    public static WebDriverWait wait;

    public void loginExecutive(String username, String password) {

        try {

            // Launch Chrome
            webDriver = new ChromeDriver();
            webDriver.manage().window().maximize();

            wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));

            // Open URL
            webDriver.get("https://qa-bo-executive.smartsortsupport.com/login");

            ExtentTestListener.logStep("Executive Login Page Opened");

            // Username
            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("email1")));

            usernameField.clear();
            usernameField.sendKeys(username);

            ExtentTestListener.logStep("Username Entered");

            // Password
            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[@type='password']")));

            passwordField.clear();
            passwordField.sendKeys(password);

            ExtentTestListener.logStep("Password Entered");

            // Login Button
            WebElement signInBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[text()='Sign In']")));

            signInBtn.click();

            ExtentTestListener.logStep("Executive Login Successful");

            Thread.sleep(8000);


            // =========================================================
            // Wait until loader disappears
            // =========================================================
            By loader = By.cssSelector("div.loader-container");

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(loader));

            ExtentTestListener.logStep(
                    "Executive dashboard loading completed");

            // =========================================================
            // Pending Approvals
            // =========================================================
            By pendingApprovalsLocator =
                    By.xpath("//span[normalize-space()='Pending Approvals']");

            WebElement pendingApprovals = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            pendingApprovalsLocator));

            pendingApprovals.click();

            ExtentTestListener.logStep(
                    "Pending Approvals clicked successfully");

            // Click submenu
            WebElement submenu = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[@class='submenu-label']")));

            submenu.click();

            ExtentTestListener.logStep("Pending Approvals submenu clicked");

            // =====================================================
            // Find Shankar
            // =====================================================

            WebElement Shankar = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//td[normalize-space()='Shankar']")));

            ExtentTestListener.logStep("Shankar found successfully");

            // =====================================================
            // First Approve
            // =====================================================

            WebElement firstApprove = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(@class,'green-button') and normalize-space()='Approve']")));

            firstApprove.click();

            ExtentTestListener.logStep("First Approve button clicked");



            // =====================================================
            // Second Approve
            // =====================================================

            WebElement secondApprove = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(@class,'green-button') and contains(@class,'ng-star-inserted') and normalize-space()='Approve']")));

            secondApprove.click();

            ExtentTestListener.logStep("Second Approve button clicked");



            Thread.sleep(2000);

            // Close Chrome only
            webDriver.quit();

            ExtentTestListener.logStep("Chrome Browser Closed");

            // Bring Mobile App to foreground again
            driver.activateApp("com.smartsort.utilities");

            Thread.sleep(3000);

            ExtentTestListener.logStep("Returned to Mobile Application");

            // Debug
            ExtentTestListener.logStep(
                    "Mobile Session ID = " +
                            driver.getSessionId());

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Executive Login Failed : " + e.getMessage());
            throw new RuntimeException("Executive Login Failed", e);
        }
    }
}