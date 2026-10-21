package Testcase;

import Base.BaseClassMobile;

import Base.ExtentTestListener;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.ARequestOrderRO;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.BCollectorRescheduleOrderPage;
import com.AndroidTest.B2CollectorRescheduleOrderRequestFlow.CLogoutPage;
//import com.AndroidTest.HCollectorRescheduleOrderRequestFlow.DCollectorRescheduleRequestPage;
import org.testng.annotations.Test;

public class B2CollectorRescheduleOrderRequestFlowTest extends BaseClassMobile {

    @Test(priority = 6)
    public void collectorRescheduleOrderRequestFlow() throws Exception {

        //=========================================================
        // Launch SS Utility App
        driver.activateApp("com.smartsort.utilities");
        ExtentTestListener.logStep("SS Utility App Launched Successfully");
        Thread.sleep(6000);

        ExtentTestListener.logStep("Collector Login Successful");

        //Click Request Orders (RO):
        ARequestOrderRO requestOrderPage = new ARequestOrderRO();
        requestOrderPage.clickRequestOrder();

        //Reschedule Order:
        BCollectorRescheduleOrderPage reschedulePage = new BCollectorRescheduleOrderPage();
        reschedulePage.rescheduleRequestorOrder();

        //Logout:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collector Reschedule Order Successful");

    }
}