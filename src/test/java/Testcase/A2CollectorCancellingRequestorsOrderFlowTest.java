package Testcase;

import Base.BaseClassMobile;

import Base.ExtentTestListener;
import com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow.A2LoginPage;
import com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow.BRequestOrderRO;
import com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow.CCancelOrderPage;
import com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow.DLogoutPage;
import org.testng.annotations.Test;

public class A2CollectorCancellingRequestorsOrderFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void collectorCancelOrderFlow() throws Exception {
        try {
            Thread.sleep(5000);
            //=========================================================
            // Launch SS Utility App
            //=========================================================

            driver.activateApp("com.smartsort.utilities");
            ExtentTestListener.logStep("SS Utility App Launched Successfully");

            //Rahul  : 0500055447
            //TDIT   : 0500000654
            //Login:
            A2LoginPage loginPage = new A2LoginPage();
            loginPage.login("0500055447",
                            "Admin@194");

            Thread.sleep(5000);

            // Click Request Orders (RO):
            BRequestOrderRO requestOrderPage = new BRequestOrderRO();
            requestOrderPage.clickFirstRequestOrder();

            //Cancel order:
            CCancelOrderPage cancelOrderPage = new CCancelOrderPage();
            cancelOrderPage.cancelOrder();

            //Logout:
            DLogoutPage logoutPage = new DLogoutPage(driver);
            logoutPage.clearStorage();

            ExtentTestListener.logStep("Collector Cancel Order Flow Completed Successfully");
        }
        catch (Exception e)
        {

            ExtentTestListener.logStep("Collector Cancel Order Flow Failed : " + e.getMessage());
            throw e;
        }
    }
}