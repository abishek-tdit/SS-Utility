package com.AndroidTest.GCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class CDirectRequestorStatusPage extends BaseClassMobile {

    public void verifyDirectRequestorStatusTabs() {

        try {

            // Scroll to Direct Requestor Status
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Direct Requestor Status\"))"
                    )
            );

            // Click Direct Requestor Status
            WebElement directRequestorStatus = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Direct Requestor Status")
                    )
            );

            directRequestorStatus.click();
            System.out.println("Direct Requestor Status clicked");
            Thread.sleep(3000);

            // Verify Approved Tab
            WebElement approvedTab = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Approved\")"
                            )
                    )
            );

            Assert.assertTrue(approvedTab.isDisplayed(),
                    "Approved Tab is not displayed");

            System.out.println("✅ Approved Tab verified");


// Verify Rejected Tab
            WebElement rejectedTab = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Rejected\")"
                            )
                    )
            );

            Assert.assertTrue(rejectedTab.isDisplayed(),
                    "Rejected Tab is not displayed");

            System.out.println("✅ Rejected Tab verified");

        } catch (Exception e) {
            System.out.println("Failed to verify Direct Requestor Status tabs");
            e.printStackTrace();
        }
    }
}