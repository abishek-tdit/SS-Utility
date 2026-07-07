package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.MCollectorNotificationValidationFlow.ALoginPage;
import com.AndroidTest.MCollectorNotificationValidationFlow.BNotificationPage;

import com.AndroidTest.MCollectorNotificationValidationFlow.CCollectorBoardValidationPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MCollectorNotificationValidationFlowTest extends BaseClassMobile {

    ALoginPage loginPage;
    BNotificationPage notificationPage;

    @BeforeClass
    public void setupPages() {
        loginPage = new ALoginPage();
        notificationPage = new BNotificationPage(driver);
    }

    @Test
    public void verifyNotificationFlow() throws InterruptedException {

        //Charelsi Collector : 0578907890

        //Login:
        loginPage.login("0578907890",
                        "Admin@194");

        //Notification Icon
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification screen is not displayed.");

        notificationPage.validateAllNotifications();
        notificationPage.goBackToHome();

        // Collector Board - scheduled
        CCollectorBoardValidationPage collectorBoardPage = new CCollectorBoardValidationPage();
        collectorBoardPage.collectorBoard();

    }
}
