package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.OCollectorSupervisorNotificationValidationFlow.ALoginPage;
import com.AndroidTest.OCollectorSupervisorNotificationValidationFlow.BNotificationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OCollectorSupervisorNotificationValidationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void SupervisorNotificationFlowTest() throws InterruptedException {

        //Operations Supervisor  : 0558248664
        //Abishek Supervisor     : 0512345600

        //Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0512345600",
                        "Admin@194");

        // Notification Page
        BNotificationPage notificationPage = new BNotificationPage(driver);
        notificationPage.clickNotificationIcon();

        Assert.assertTrue(notificationPage.isNotificationScreenDisplayed(),
                "Notification Screen is NOT displayed.");

        notificationPage.validateAllNotifications();
        driver.navigate().back();

        System.out.println("Supervisor Notification Validation Flow Completed Successfully");
    }
}