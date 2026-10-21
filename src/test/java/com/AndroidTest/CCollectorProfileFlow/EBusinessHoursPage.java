package com.AndroidTest.CCollectorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class EBusinessHoursPage extends BaseClassMobile {

    public void clickBusinessHours() {

        try {

            ExtentTestListener.logStep("Clicking Business Hours...");

            WebElement businessHoursBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Business Hours")));

            businessHoursBtn.click();

            ExtentTestListener.logStep("Business Hours Clicked Successfully");

            Thread.sleep(3000);

            // Print all android.view.View elements
            List<WebElement> allViews = driver.findElements(
                    AppiumBy.className("android.view.View"));

            System.out.println("========================================");
            ExtentTestListener.logStep("Total Views Found : " + allViews.size());

            for (int i = 0; i < allViews.size(); i++) {

                try {

                    String desc = allViews.get(i).getAttribute("content-desc");

                    ExtentTestListener.logStep(
                            "Index = " + i +
                                    " | Content-Desc = " + desc);

                }
                catch (Exception e)
                {
                    ExtentTestListener.logStep(
                            "Index = " + i +
                                    " | Unable to read content-desc");
                }
            }

            System.out.println("========================================");

            // Click Back Button
            ExtentTestListener.logStep("Clicking Back Button...");

            WebElement backBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Back")));

            backBtn.click();

            ExtentTestListener.logStep("Back Button Clicked Successfully");
            driver.navigate().back();

        }
        catch (Exception e) {

            ExtentTestListener.logStep("❌ Business Hours Click Failed : " + e.getMessage());
            throw new RuntimeException("Business Hours Click Failed", e);
        }
    }
}