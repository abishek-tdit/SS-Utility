package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.OCollectionCenterNotificationValidationFlow.ALoginPage;
import com.AndroidTest.OCollectionCenterNotificationValidationFlow.BNotificationPage;
import com.AndroidTest.OCollectionCenterNotificationValidationFlow.CLogoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OCollectionCenterNotificationValidationFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void CollectionCenterNotificationFlowTest() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                             "Admin@194");

        //Notification Page:
        BNotificationPage notificationPage = new BNotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(
                notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        //Logout:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection Center Notification Flow Completed Successfully.");
    }
}