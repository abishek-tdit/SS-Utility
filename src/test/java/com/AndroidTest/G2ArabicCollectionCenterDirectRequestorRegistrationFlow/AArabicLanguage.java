package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class AArabicLanguage extends BaseClassMobile {

    private static final int WAIT_TIME = 15;



    // Account
    private static final By ACCOUNT = AppiumBy.accessibilityId("Account");

    // Show menu
    private static final By SHOW_MENU = AppiumBy.accessibilityId("Show menu");

    private static final By ARABIC_LANGUAGE = AppiumBy.xpath(
            "//android.widget.Button[contains(@content-desc,'العربية')]");


    // =========================================================
    // CLICK ACCOUNT
    // =========================================================

    public static void clickAccount() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));

        try {

            if (isElementVisible(ACCOUNT)) {

                WebElement account = wait.until
                        (ExpectedConditions.elementToBeClickable(ACCOUNT));

                account.click();

                ExtentTestListener.logStep("Account clicked successfully - Account was already visible");

                return;
            }


            ExtentTestListener.logStep("Account not visible - Scrolling down to find Account"
            );


            // Maximum 5 scroll attempts
            for (int i = 1; i <= 5; i++) {

                scrollDown1();

                ExtentTestListener.logStep("Scrolled down - Attempt " + i);


                // -------------------------------------------------
                // Check Account after scrolling
                // -------------------------------------------------

                if (isElementVisible(ACCOUNT)) {

                    WebElement account =
                            wait.until(ExpectedConditions.elementToBeClickable(ACCOUNT));

                    account.click();

                    ExtentTestListener.logStep("Account clicked successfully after scrolling - Attempt "
                                    + i);

                    return;
                }
            }


            // -------------------------------------------------
            // Account was not found
            // -------------------------------------------------

            throw new RuntimeException("Account element was not found after 5 scroll attempts");
        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed to click Account: " + e.getMessage());

            throw e;
        }
    }


    // =========================================================
    // CLICK SHOW MENU
    // =========================================================

    public static void clickShowMenu() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));

        try {

            WebElement showMenu =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(SHOW_MENU)
                    );

            showMenu.click();

            ExtentTestListener.logStep(
                    "Show menu clicked successfully"
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Failed to click Show menu: " + e.getMessage()
            );

            throw e;
        }
    }


    // =========================================================
    // CLICK ARABIC LANGUAGE
    //
    // Actual content-desc may be:
    //
    // " العربية"
    //
    // Therefore XPath contains() is used.
    // =========================================================

    public static void clickArabicLanguage() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));

        try {

            ExtentTestListener.logStep(
                    "Waiting for Arabic language option"
            );


            // -------------------------------------------------
            // Wait until Arabic is present
            // -------------------------------------------------

            WebElement arabic =
                    wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                    ARABIC_LANGUAGE
                            )
                    );


            // -------------------------------------------------
            // If Arabic exists but is not displayed,
            // scroll slightly
            // -------------------------------------------------

            if (!arabic.isDisplayed()) {

                ExtentTestListener.logStep(
                        "Arabic option found but not visible - scrolling"
                );

                scrollDown1();

                arabic =
                        wait.until(
                                ExpectedConditions.presenceOfElementLocated(
                                        ARABIC_LANGUAGE
                                )
                        );
            }


            // -------------------------------------------------
            // Wait until clickable
            // -------------------------------------------------

            arabic =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    ARABIC_LANGUAGE
                            )
                    );


            // -------------------------------------------------
            // Click Arabic
            // -------------------------------------------------

            arabic.click();

            ExtentTestListener.logStep(
                    "Arabic language selected successfully"
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Failed to select Arabic language: " + e.getMessage()
            );

            throw e;
        }
    }


    // =========================================================
    // NAVIGATE BACK
    // =========================================================

    public static void navigateBack() {

        try {

            driver.navigate().back();

            ExtentTestListener.logStep(
                    "Navigated back successfully"
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Failed to navigate back: " + e.getMessage()
            );

            throw e;
        }
    }


    // =========================================================
    // CHECK ELEMENT VISIBILITY
    // =========================================================

    private static boolean isElementVisible(By locator) {

        try {

            WebElement element =
                    driver.findElement(locator);

            return element.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }


    // =========================================================
    // SCROLL DOWN
    // =========================================================

    private static void scrollDown1() {

        try {

            driver.executeScript(
                    "mobile: scrollGesture",
                    Map.of(
                            "left", 100,
                            "top", 300,
                            "width", 500,
                            "height", 1000,
                            "direction", "down",
                            "percent", 0.75
                    )
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Scroll failed: " + e.getMessage()
            );

            throw e;
        }
    }
}