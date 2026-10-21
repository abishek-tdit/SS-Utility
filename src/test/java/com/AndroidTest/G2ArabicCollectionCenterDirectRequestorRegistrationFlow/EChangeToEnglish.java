package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EChangeToEnglish extends BaseClassMobile {

    //=========================================================
    // Locators
    //=========================================================

    private final By ACCOUNT =
            AppiumBy.accessibilityId("الحساب");

    private final By LANGUAGE_MENU =
            AppiumBy.accessibilityId("عرض القائمة");

    private final By ENGLISH =
            AppiumBy.accessibilityId("English");


    //=========================================================
    // Change Arabic to English
    //=========================================================

    public void changeToEnglish() {

        // Click Account
        scrollDown();
        wait.until(ExpectedConditions.elementToBeClickable(ACCOUNT)).click();
        System.out.println("الحساب (Account) clicked successfully");

        // Click Language Menu
        wait.until(ExpectedConditions.elementToBeClickable(LANGUAGE_MENU)).click();
        System.out.println("عرض القائمة (Language menu) clicked successfully");

        // Click English
        wait.until(ExpectedConditions.elementToBeClickable(ENGLISH)).click();
        System.out.println("English selected successfully");

//        // Verify English is displayed
//        wait.until(ExpectedConditions.presenceOfElementLocated(
//                AppiumBy.accessibilityId("Account")
//        ));

        System.out.println("Language changed from Arabic to English successfully");
    }
}
