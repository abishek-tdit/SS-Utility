package Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class MobileUtility {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public MobileUtility(AndroidDriver driver) {

        this.driver = driver;

        // Fast explicit wait
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    //==========================
    // FIND ELEMENT
    //==========================

    private WebElement find(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }
    //==========================
    // SEND KEYS
    //==========================

    public void sendKeys(By locator, String value) {

        WebElement element = find(locator);

        element.click();
        element.clear();
        element.sendKeys(value);
    }

    //==========================
    // NORMAL CLICK
    //==========================

    public void click(By locator) {

        wait.until(
                        ExpectedConditions.elementToBeClickable(locator))
                .click();
    }

    //==========================
    // MOBILE CLICK
    //==========================

    public void mobileClick(By locator) {

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));

        driver.executeScript(
                "mobile: clickGesture",
                Map.of(
                        "elementId",
                        ((RemoteWebElement) element).getId()));
    }

    //==========================
    // WAITS
    //==========================

    public WebElement waitForVisible(By locator) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
        return null;
    }

    public void waitForClickable(By locator) {

        wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    //==========================
    // HIDE KEYBOARD
    //==========================

    public void hideKeyboard() {

        try {

            driver.hideKeyboard();

        } catch (Exception ignored) {

        }
    }

    //==========================
    // SCROLL TO TEXT
    //==========================

    public void scrollToText(String text) {

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".setMaxSearchSwipes(10)"
                                + ".scrollIntoView(new UiSelector().textContains(\""
                                + text + "\"))"));
    }

    //==========================
    // SCROLL TO DESCRIPTION
    //==========================

    public void scrollToDescription(String description) {

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".setMaxSearchSwipes(10)"
                                + ".scrollIntoView(new UiSelector().descriptionContains(\""
                                + description + "\"))"));
    }

    //==========================
    // SWIPE UP
    //==========================

    public void swipeUp() {

        Dimension size = driver.manage().window().getSize();

        driver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", size.width / 2,
                        "top", (int) (size.height * 0.80),
                        "width", 100,
                        "height", 600,
                        "direction", "up",
                        "percent", 0.75));
    }

    //==========================
    // SWIPE DOWN
    //==========================

    public void swipeDown() {

        Dimension size = driver.manage().window().getSize();

        driver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", size.width / 2,
                        "top", (int) (size.height * 0.30),
                        "width", 100,
                        "height", 600,
                        "direction", "down",
                        "percent", 0.75));
    }
    public WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitGone(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }
    //==========================
    // LONG PRESS
    //==========================

    public void longPress(By locator) {

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));

        driver.executeScript(
                "mobile: longClickGesture",
                Map.of(
                        "elementId",
                        ((RemoteWebElement) element).getId(),
                        "duration", 1500));
    }
}