package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ECheckUpdatePage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void checkForUpdate() throws InterruptedException {

        System.out.println("Clicking CHECK UPDATE...");

        WebElement checkUpdate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("CHECK UPDATE")));

        checkUpdate.click();

        System.out.println("CHECK UPDATE clicked.");
        Thread.sleep(5000);

        System.out.println("Waited 5 seconds. Latest version message should be displayed in mobile.");
    }
}