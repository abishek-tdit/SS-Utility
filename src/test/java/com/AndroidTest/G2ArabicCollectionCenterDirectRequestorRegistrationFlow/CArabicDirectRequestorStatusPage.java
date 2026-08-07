package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CArabicDirectRequestorStatusPage extends BaseClassMobile {

    public void validateDirectRequestStatusPage() {

        try {

            // Scroll to Direct Request Status
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"حالة الطلب المباشر\"))"));

            // Click Direct Request Status
            WebElement directRequestStatus = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.accessibilityId("حالة الطلب المباشر")));

            directRequestStatus.click();

            ExtentTestListener.logStep("Direct Request Status clicked");

            Thread.sleep(3000);

            // Validate Approved Tab
            WebElement approvedTab = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.view.View[contains(@content-desc,'موافقة')]")));

            if (approvedTab.isDisplayed()) {
                ExtentTestListener.logStep("Approved Tab displayed");
            }
            else
            {
                throw new RuntimeException("❌ Approved Tab not displayed");
            }

            // Validate Rejected Tab
            WebElement rejectedTab = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.view.View[contains(@content-desc,'مرفوض')]")));

            if (rejectedTab.isDisplayed()) {
                ExtentTestListener.logStep("Rejected Tab displayed");
            }
            else
            {
                throw new RuntimeException("❌ Rejected Tab not displayed");
            }

            // Validate Page Opened Successfully
            WebElement pageTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.view.View[contains(@content-desc,'حالة التسجيل')]")));

            if (pageTitle.isDisplayed()) {
                ExtentTestListener.logStep("Registration Status Page Opened Successfully");
            }
            else
            {
                throw new RuntimeException("Registration Status Page Not Opened");
            }

            ExtentTestListener.logStep("Direct Request Status Page Validation Passed");

        }
        catch (Exception e)
        {

            ExtentTestListener.logStep("Direct Request Status Validation Failed");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}