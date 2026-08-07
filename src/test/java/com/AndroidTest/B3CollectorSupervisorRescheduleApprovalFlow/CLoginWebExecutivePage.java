package com.AndroidTest.B3CollectorSupervisorRescheduleApprovalFlow;

import Base.ExtentTestListener;
import Utility.BOrderDataReschedule;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;

import static Base.BaseClassMobile.driver;

public class CLoginWebExecutivePage {

    public static WebDriver webDriver;
    public static WebDriverWait wait;

    public void loginExecutive(String username, String password) {

        try {

            // Launch Chrome
            webDriver = new ChromeDriver();
            webDriver.manage().window().maximize();

            wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));

            // Open URL
            webDriver.get("https://qa-bo-executive.smartsortsupport.com");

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

            // Wait for page to load after login
            WebElement rescheduleMenu = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[normalize-space()='SOE Reschedule Approval']")));

            rescheduleMenu.click();

            ExtentTestListener.logStep("SOE Reschedule Approval clicked");

            // Swipe table horizontally to left
            for (int i = 0; i < 2; i++) {
                JavascriptExecutor js = (JavascriptExecutor) webDriver;
                js.executeScript(
                        "window.scrollBy(500,0);");

                Thread.sleep(1500);
            }

            ExtentTestListener.logStep("Table Swiped Left");

            //
            String approveXpath =
                    "//tr[td[contains(normalize-space(),'" + BOrderDataReschedule.orderNumberReschedule + "')]]" +
                            "//i[contains(@class,'approve-icon')]";

            WebElement approveIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(approveXpath)));

            approveIcon.click();

            ExtentTestListener.logStep("Approve icon clicked for Order : " + BOrderDataReschedule.orderNumberReschedule);
            Thread.sleep(2000);

            //reason dropdown
            WebElement reasonDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[@aria-label='Select Reason']")));

            reasonDropdown.click();

            ExtentTestListener.logStep("Reason Dropdown Clicked");

            Thread.sleep(2000);

            //select reason
            WebElement reason = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[normalize-space()='Assign to another Collector']")));

            reason.click();

            ExtentTestListener.logStep("Reason Selected");

            Thread.sleep(2000);

            //approve
            WebElement approveBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[normalize-space()='Approve']")));

            approveBtn.click();

            ExtentTestListener.logStep("Final Approval Completed");

            Thread.sleep(3000);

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