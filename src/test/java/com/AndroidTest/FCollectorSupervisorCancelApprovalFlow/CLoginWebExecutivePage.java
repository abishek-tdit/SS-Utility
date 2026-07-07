package com.AndroidTest.FCollectorSupervisorCancelApprovalFlow;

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
            webDriver.get("https://boangular.smartsortsupport.com/login");

            System.out.println("Executive Login Page Opened");

            // Username
            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("email1")
                    )
            );

            usernameField.clear();
            usernameField.sendKeys(username);

            System.out.println("Username Entered");

            // Password
            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[@type='password']")
                    )
            );

            passwordField.clear();
            passwordField.sendKeys(password);

            System.out.println("Password Entered");

            // Login Button
            WebElement signInBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[text()='Sign In']")
                    )
            );

            signInBtn.click();

            System.out.println("Executive Login Successful");

            Thread.sleep(5000);

            // Swipe table horizontally to left
            for (int i = 0; i < 2; i++) {

                JavascriptExecutor js = (JavascriptExecutor) webDriver;

                js.executeScript(
                        "window.scrollBy(500,0);");

                Thread.sleep(1500);
            }

            System.out.println("Table Swiped Left");

// Click Approve Icon (Green Tick)
            WebElement approveIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//i[contains(@class,'approve-icon')])[1]")
                    )
            );

            approveIcon.click();

            System.out.println("Approve Icon Clicked");

            Thread.sleep(2000);

            //reason dropdown
            WebElement reasonDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[@aria-label='Select Reason']")
                    )
            );

            reasonDropdown.click();

            System.out.println("Reason Dropdown Clicked");

            Thread.sleep(2000);

            //select reason
            WebElement reason = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[normalize-space()='Unable to reach the requestor']")
                    )
            );

            reason.click();

            System.out.println("Reason Selected");

            Thread.sleep(2000);

            //approve
            WebElement approveBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[normalize-space()='Approve']")
                    )
            );

            approveBtn.click();

            System.out.println("Final Approval Completed");

            Thread.sleep(3000);

            // Close Chrome only
            webDriver.quit();

            System.out.println("Chrome Browser Closed");

// Bring Mobile App to foreground again
            driver.activateApp("com.smartsort.utilities");

            Thread.sleep(3000);

            System.out.println("Returned to Mobile Application");

// Debug
            System.out.println(
                    "Mobile Session ID = " +
                            driver.getSessionId()
            );


        } catch (Exception e) {

            System.out.println("Executive Login Failed : " + e.getMessage());
            throw new RuntimeException("Executive Login Failed", e);
        }
    }
}