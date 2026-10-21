package com.AndroidTest.A3CollectorSupervisorCancelApprovalFlow;

import Base.ExtentTestListener;
import utilities.COrderDataDoorPickup;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Base.BaseClassMobile.driver;

public class CLoginWebExecutivePage {

    // =========================================================
    // Web Driver
    // =========================================================

    public static WebDriver webDriver;
    public static WebDriverWait wait;

    private static final int WAIT_TIME = 30;

    // =========================================================
    // Login Locators
    // =========================================================

    private final By USERNAME_FIELD =
            By.id("email1");

    private final By PASSWORD_FIELD =
            By.xpath("//input[@type='password']");

    private final By SIGN_IN_BUTTON =
            By.xpath("//span[normalize-space()='Sign In']");

    // =========================================================
    // NEW EXECUTIVE PORTAL LOCATORS
    // =========================================================

    private final By SOE_ORDER_CANCEL =
            By.xpath("//span[normalize-space()='SOE Order Cancel']");

    private final By APPROVE_ICON =
            By.xpath(".//i[@class='pi pi-check-circle approve-icon']");

    private final By REASON_DROPDOWN =
            By.xpath("//span[@aria-label='Select Reason']");

    private final By DUPLICATE_ORDER =
            By.xpath("//span[normalize-space()='Duplicate order']");

    private final By APPROVE_BUTTON =
            By.xpath("//span[normalize-space()='Approve']");


    // =========================================================
    // Main Method
    // =========================================================

    public void loginExecutive(String username, String password) {

        try {

            // =====================================================
            // Launch Chrome
            // =====================================================

            ExtentTestListener.logStep(
                    "Launching Executive Chrome Browser"
            );

            webDriver = new ChromeDriver();

            webDriver.manage().window().maximize();

            wait = new WebDriverWait(
                    webDriver,
                    Duration.ofSeconds(WAIT_TIME)
            );

            // =====================================================
            // Open Executive Portal
            // =====================================================

            webDriver.get(
                    "https://qa-bo-executive.smartsortsupport.com"
            );

            ExtentTestListener.logStep(
                    "Executive Login Page Opened"
            );

            // =====================================================
            // Enter Username
            // =====================================================

            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            USERNAME_FIELD
                    )
            );

            usernameField.clear();
            usernameField.sendKeys(username);

            ExtentTestListener.logStep(
                    "Username Entered"
            );

            // =====================================================
            // Enter Password
            // =====================================================

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            PASSWORD_FIELD
                    )
            );

            passwordField.clear();
            passwordField.sendKeys(password);

            ExtentTestListener.logStep(
                    "Password Entered"
            );

            // =====================================================
            // Click Sign In
            // =====================================================

            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            SIGN_IN_BUTTON
                    )
            );

            signInButton.click();

            ExtentTestListener.logStep(
                    "Executive Login Successful"
            );

            // =====================================================
            // SOE Order Cancel
            // =====================================================

            WebElement soeOrderCancel = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            SOE_ORDER_CANCEL
                    )
            );

            soeOrderCancel.click();

            ExtentTestListener.logStep(
                    "SOE Order Cancel clicked successfully"
            );

            // =====================================================
            // Get Saved Order Number
            // =====================================================

            String orderNumber =
                    COrderDataDoorPickup.orderNumberDoorPickup;

            if (orderNumber == null ||
                    orderNumber.trim().isEmpty()) {

                throw new RuntimeException(
                        "Door Pickup Order Number is empty or null"
                );
            }

            orderNumber = orderNumber.trim();

            ExtentTestListener.logStep(
                    "Searching Executive Portal for Order : "
                            + orderNumber
            );

            // =====================================================
            // Order Row Locator
            // =====================================================

            By orderRowLocator = By.xpath(
                    "//tr[.//td[contains(normalize-space(.),'"
                            + orderNumber
                            + "')]]"
            );

            // =====================================================
            // Wait For Order Row
            // =====================================================

            WebElement orderRow = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            orderRowLocator
                    )
            );

            ExtentTestListener.logStep(
                    "Order Row Found : "
                            + orderNumber
            );

            // =====================================================
            // JavaScript Executor
            // =====================================================

            JavascriptExecutor js =
                    (JavascriptExecutor) webDriver;

            // =====================================================
            // Scroll Order Row Into View
            // =====================================================

            js.executeScript(
                    "arguments[0].scrollIntoView({block:'center', inline:'center'});",
                    orderRow
            );

            ExtentTestListener.logStep(
                    "Order Row Scrolled Into View"
            );

            // =====================================================
            // Locate Approve Icon Inside Order Row
            // =====================================================

            WebElement approveIcon = wait.until(
                    ExpectedConditions.presenceOfNestedElementLocatedBy(
                            orderRow,
                            APPROVE_ICON
                    )
            );

            ExtentTestListener.logStep(
                    "Approve Icon Found For Order : "
                            + orderNumber
            );

            // =====================================================
            // Scroll Approve Icon Into View
            // =====================================================

            js.executeScript(
                    "arguments[0].scrollIntoView({block:'center', inline:'center'});",
                    approveIcon
            );

            // =====================================================
            // Click Approve Icon
            // =====================================================

            try {

                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                approveIcon
                        )
                );

                approveIcon.click();

            }
            catch (Exception clickException) {

                ExtentTestListener.logStep(
                        "Normal Approve Icon Click Failed. "
                                + "Trying JavaScript click."
                );

                js.executeScript(
                        "arguments[0].click();",
                        approveIcon
                );
            }

            ExtentTestListener.logStep(
                    "Approve Icon Clicked For Order : "
                            + orderNumber
            );

            // =====================================================
            // Reason Dropdown
            // =====================================================

            WebElement reasonDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            REASON_DROPDOWN
                    )
            );

            reasonDropdown.click();

            ExtentTestListener.logStep(
                    "Reason Dropdown Clicked"
            );

            // =====================================================
            // Select Duplicate Order
            // =====================================================

            WebElement duplicateOrder = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            DUPLICATE_ORDER
                    )
            );

            duplicateOrder.click();

            ExtentTestListener.logStep(
                    "Duplicate Order Reason Selected"
            );

            // =====================================================
            // Final Approve
            // =====================================================

            WebElement approveButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            APPROVE_BUTTON
                    )
            );

            approveButton.click();

            ExtentTestListener.logStep(
                    "Final Approve Button Clicked"
            );

            // =====================================================
            // Wait Until Approval Processing Completes
            // =====================================================

            wait.until(
                    ExpectedConditions.or(
                            ExpectedConditions.invisibilityOf(
                                    approveButton
                            ),
                            ExpectedConditions.stalenessOf(
                                    approveButton
                            )
                    )
            );

            ExtentTestListener.logStep(
                    "Executive Cancel Approval Processing Completed"
            );

            // =====================================================
            // Close Chrome
            // =====================================================

            if (webDriver != null) {

                webDriver.quit();

                ExtentTestListener.logStep(
                        "Chrome Browser Closed"
                );
            }

            webDriver = null;

            // =====================================================
            // Bring Utility App Back To Foreground
            // =====================================================

            if (driver != null) {

                driver.activateApp(
                        "com.smartsort.utilities"
                );

                ExtentTestListener.logStep(
                        "Returned to Mobile Application"
                );

                // =================================================
                // Mobile Session Debug
                // =================================================

                ExtentTestListener.logStep(
                        "Mobile Session ID = "
                                + driver.getSessionId()
                );
            }

        }
        catch (Exception e) {

            // =====================================================
            // Failure Log
            // =====================================================

            ExtentTestListener.logStep(
                    "Executive Approval Flow Failed : "
                            + e.getMessage()
            );

            // =====================================================
            // Close Browser If Failure Occurs
            // =====================================================

            try {

                if (webDriver != null) {

                    webDriver.quit();

                    webDriver = null;
                }

            }
            catch (Exception ignored) {
            }

            // =====================================================
            // Re-Throw Exception
            // =====================================================

            throw new RuntimeException(
                    "Executive Approval Flow Failed",
                    e
            );
        }
    }
}
