package Testcase;

import Base.BaseClassMobile;

import Base.ExtentTestListener;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.ALoginPage;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.BRequestOrderRO;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.CCollectorRescheduleOrderPage;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.DLogoutPage;
//import com.AndroidTest.HCollectorRescheduleOrderRequestFlow.DCollectorRescheduleRequestPage;
import org.testng.annotations.Test;

public class B2CollectorRescheduleOrderRequestFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorRescheduleOrderRequestFlow() throws Exception {

        //=========================================================
        // Launch SS Utility App
        //=========================================================

        driver.activateApp("com.smartsort.utilities");
        ExtentTestListener.logStep("SS Utility App Launched Successfully");
        Thread.sleep(6000);

        //Rahul  : 0500055447
        //TDIT   : 0500000654

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500055447",
                        "Admin@194");

        ExtentTestListener.logStep("Collector Login Successful");

        //Click Request Orders (RO):
        BRequestOrderRO requestOrderPage = new BRequestOrderRO();
        requestOrderPage.clickRequestOrder();

        //Reschedule Order:
        CCollectorRescheduleOrderPage reschedulePage = new CCollectorRescheduleOrderPage();
        reschedulePage.rescheduleRequestorOrder();

        //Logout:
        DLogoutPage logoutPage = new DLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collector Reschedule Order Successful");

    }
}