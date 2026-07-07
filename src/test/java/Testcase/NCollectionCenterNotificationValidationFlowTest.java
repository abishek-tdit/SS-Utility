package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.NCollectionCenterNotificationValidationFlow.ALoginPage;
import com.AndroidTest.NCollectionCenterNotificationValidationFlow.BNotificationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NCollectionCenterNotificationValidationFlowTest extends BaseClassMobile {

    @Test
    public void CollectionCenterNotificationFlowTest() throws InterruptedException {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        // Notification Page
        BNotificationPage notificationPage = new BNotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(
                notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        System.out.println("Collection Center Notification Flow Completed Successfully.");
    }
}