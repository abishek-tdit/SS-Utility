package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.NCollectorNotificationValidationFlow.ALoginPage;
import com.AndroidTest.NCollectorNotificationValidationFlow.BNotificationPage;
import com.AndroidTest.NCollectorNotificationValidationFlow.CCollectorBoardValidationPage;
import com.AndroidTest.NCollectorNotificationValidationFlow.DLogoutPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NCollectorNotificationValidationFlowTest extends BaseClassMobile {

    ALoginPage loginPage;
    BNotificationPage notificationPage;

    @BeforeClass
    public void setupPages() {
        loginPage = new ALoginPage();
        notificationPage = new BNotificationPage(driver);
    }

    @Test(priority = 1)
    public void verifyNotificationFlow() throws Exception {

        //Charelsi Collector : 0578907890
        //TDIT               : 0500000654

        //Login:
        loginPage.login("0500000654",
                        "Admin@194");

        //Notification Icon:
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        //Collector Board - scheduled:
        CCollectorBoardValidationPage collectorBoardPage = new CCollectorBoardValidationPage();
        collectorBoardPage.collectorBoard();

        //Logout:
        DLogoutPage logoutPage = new DLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collector Notification Flow Completed Successfully.");

    }
}
