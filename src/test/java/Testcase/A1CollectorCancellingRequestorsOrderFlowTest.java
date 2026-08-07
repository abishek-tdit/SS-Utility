package Testcase;

import Base.BaseClassMobile;

import Base.ExtentTestListener;
import com.AndroidTest.A1CollectorCancellingRequestorsOrderFlow.ALoginPage;
import com.AndroidTest.A1CollectorCancellingRequestorsOrderFlow.BRequestOrderRO;
import com.AndroidTest.A1CollectorCancellingRequestorsOrderFlow.CCancelOrderPage;
import com.AndroidTest.A1CollectorCancellingRequestorsOrderFlow.DLogoutPage;
import org.testng.annotations.Test;

public class A1CollectorCancellingRequestorsOrderFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorCancelOrderFlow() throws Exception {
        try {

            //Rahul  : 0500055447
            //TDIT   : 0500000654

            //Login:
            ALoginPage loginPage = new ALoginPage();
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