package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.MCollectorSupervisorNotificationValidationFlow.ANotificationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MCollectorSupervisorNotificationValidationFlowTest
        extends BaseClassMobile {

    @Test(priority = 23)
    public void SupervisorNotificationFlowTest() throws Exception {

        // Notification Page
        ANotificationPage notificationPage = new ANotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");
        notificationPage.validateAllNotifications();

        ExtentTestListener.logStep("Collection Center Notification Flow Completed Successfully.");
    }
}