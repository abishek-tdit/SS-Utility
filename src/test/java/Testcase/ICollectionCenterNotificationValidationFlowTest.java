package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.ICollectionCenterNotificationValidationFlow.ANotificationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ICollectionCenterNotificationValidationFlowTest extends BaseClassMobile {

    @Test(priority = 18)
    public void CollectionCenterNotificationFlowTest() throws Exception {

        //Notification Page:
        ANotificationPage notificationPage = new ANotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        ExtentTestListener.logStep("Collection Center Notification Flow Completed Successfully.");
    }
}