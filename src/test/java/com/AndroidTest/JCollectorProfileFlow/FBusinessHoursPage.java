package com.AndroidTest.JCollectorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class FBusinessHoursPage extends BaseClassMobile {

    public void clickBusinessHours() {

        try {

            System.out.println("Clicking Business Hours...");

            WebElement businessHoursBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Business Hours")
                    )
            );

            businessHoursBtn.click();

            System.out.println("✅ Business Hours Clicked Successfully");

            Thread.sleep(3000);

            // Print all android.view.View elements
            List<WebElement> allViews = driver.findElements(
                    AppiumBy.className("android.view.View")
            );

            System.out.println("========================================");
            System.out.println("Total Views Found : " + allViews.size());

            for (int i = 0; i < allViews.size(); i++) {

                try {

                    String desc = allViews.get(i).getAttribute("content-desc");

                    System.out.println(
                            "Index = " + i +
                                    " | Content-Desc = " + desc
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Index = " + i +
                                    " | Unable to read content-desc"
                    );
                }
            }

            System.out.println("========================================");

            // Click Back Button
            System.out.println("Clicking Back Button...");

            WebElement backBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Back")
                    )
            );

            backBtn.click();

            System.out.println("✅ Back Button Clicked Successfully");

        } catch (Exception e) {

            System.out.println("❌ Business Hours Click Failed : " + e.getMessage());
            throw new RuntimeException("Business Hours Click Failed", e);
        }
    }
}