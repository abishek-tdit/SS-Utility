package Base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.net.URL;
import java.time.Duration;

import java.io.File;
import java.util.Collections;

import org.apache.commons.io.FileUtils;

public class BaseClassMobile {

    public static AndroidDriver driver;
    public static WebDriverWait wait;

    public static ExtentReports extent;

    @BeforeSuite
    public void setUp() throws Exception {

        System.out.println("===== BEFORE SUITE : Launching Mobile App =====");

        extent = ExtentManager.getExtent();


        if (driver == null) {

            DesiredCapabilities cap = new DesiredCapabilities();

            cap.setCapability("platformName", "Android");
            cap.setCapability("automationName", "UiAutomator2");
            cap.setCapability("deviceName", "Android");

            // App details
            cap.setCapability("appPackage", "com.smartsort.utilities");
            cap.setCapability("appActivity", "com.smartsort.utilities.MainActivity");

            // Stability (very important)
            cap.setCapability("uiautomator2ServerInstallTimeout", 180000);
            cap.setCapability("uiautomator2ServerLaunchTimeout", 180000);
            cap.setCapability("adbExecTimeout", 180000);
            cap.setCapability("disableWindowAnimation", true);
            cap.setCapability("autoLaunch", true);
            cap.setCapability("ignoreUnimportantViews", false);

            // Prevent session crash issues
            cap.setCapability("don'tStopAppOnReset", true);
            cap.setCapability("newCommandTimeout", 1800);  //
            cap.setCapability("autoGrantPermissions", true);
            cap.setCapability("appium:ignoreHiddenApiPolicyError", true);
            cap.setCapability("noReset", true);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"),
                    cap);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            wait = new WebDriverWait(driver, Duration.ofSeconds(40));


            System.out.println("Mobile Application Launched Successfully");
        }
    }

    public String takeScreenshot(String testName) {

        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

        try {

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved: " + path);

        }
        catch (Exception e) {
            System.out.println("Screenshot failed");
        }

        return path;
    }

    public AndroidDriver getDriver() {
        return driver;
    }
    public WebDriverWait getWait() {

        return wait;
    }

    public static void hideKeyboardIfVisible() {

        try {
            driver.hideKeyboard();
            System.out.println("Keyboard hidden");
        } catch (Exception e) {
            System.out.println("Keyboard not visible");
        }
    }
    public WebElement waitUntilVisible(By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitUntilClickable(By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    //=========================================================
    // Scroll Down (Finger Swipes Up)
    //=========================================================

    public static void scrollDown() {

        Dimension size = driver.manage().window().getSize();

        int x = size.width / 2;
        int startY = (int) (size.height * 0.80);
        int endY = (int) (size.height * 0.20);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x,
                startY));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                x,
                endY));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
    public static void relaunchApp() {

        try {

            System.out.println("Restarting Utility App...");

            driver.activateApp("com.smartsort.utilities");

            Thread.sleep(5000);

            wait = new WebDriverWait(driver, Duration.ofSeconds(40));

            System.out.println("Utility App Relaunched");

        } catch (Exception e) {

            System.out.println("Unable to relaunch app");
            e.printStackTrace();
        }
    }


    public static void restartSession() {

        try {

            System.out.println("Restarting Appium Session");

            if (driver != null) {
                driver.quit();
            }

            DesiredCapabilities cap = new DesiredCapabilities();

            cap.setCapability("platformName", "Android");
            cap.setCapability("automationName", "UiAutomator2");
            cap.setCapability("deviceName", "HA69Z5PJ8PROEYHA");
            cap.setCapability("appPackage", "com.smartsort.utilities");
            cap.setCapability("appActivity", "com.smartsort.utilities.MainActivity");
            cap.setCapability("autoLaunch", true);
            cap.setCapability("noReset", true);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"),
                    cap
            );

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            wait = new WebDriverWait(driver, Duration.ofSeconds(40));

            System.out.println("Session Restarted");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    @AfterSuite(alwaysRun = true)
    public void tearDown() {

        if (extent != null) {
            extent.flush();
        }

        System.out.println("===== AFTER SUITE : Closing Mobile App =====");

        try {
            if (driver != null) {
                // driver.quit();
                // driver = null;
            }
        } catch (Exception e) {
            System.out.println("Driver already closed");
        }
    }
}