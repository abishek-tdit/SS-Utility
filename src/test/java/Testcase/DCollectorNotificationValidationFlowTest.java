package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.DCollectorNotificationValidationFlow.ANotificationPage;
import com.AndroidTest.DCollectorNotificationValidationFlow.BCollectorBoardValidationPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DCollectorNotificationValidationFlowTest extends BaseClassMobile {

    ANotificationPage notificationPage;

    @BeforeClass
    public void setupPages() {
        notificationPage = new ANotificationPage(driver);
    }

    @Test(priority = 10)
    public void verifyNotificationFlow() throws Exception {

        //Notification Icon:
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        //Collector Board - scheduled:
        BCollectorBoardValidationPage collectorBoardPage = new BCollectorBoardValidationPage();
        collectorBoardPage.collectorBoard();

        ExtentTestListener.logStep("Collector Notification Flow Completed Successfully.");

    }
}
