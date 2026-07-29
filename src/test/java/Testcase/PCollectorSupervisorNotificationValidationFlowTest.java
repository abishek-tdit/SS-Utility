package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.PCollectorSupervisorNotificationValidationFlow.ALoginPage;
import com.AndroidTest.PCollectorSupervisorNotificationValidationFlow.BNotificationPage;
import com.AndroidTest.PCollectorSupervisorNotificationValidationFlow.CLogoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PCollectorSupervisorNotificationValidationFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void SupervisorNotificationFlowTest() throws Exception {

        //Charlesind     : 0512345600

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0512345600",
                        "Admin@194");

        //Notification:
        BNotificationPage notificationPage = new BNotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification Screen is NOT displayed.");

        notificationPage.validateAllNotifications();
        driver.navigate().back();

//        //Logout Supervisor:
//        CLogoutPage logout = new CLogoutPage();
//        logout.logoutSupervisor();

        ExtentTestListener.logStep("Supervisor Notification Validation Flow Completed Successfully");
    }
}