package Testcase;

import Base.BaseClassMobile;

import com.AndroidTest.ECollectorCancellingRequestorsOrderFlow.ALoginPage;
import com.AndroidTest.ECollectorCancellingRequestorsOrderFlow.BRequestOrderRO;
import com.AndroidTest.ECollectorCancellingRequestorsOrderFlow.CCancelOrderPage;
import com.AndroidTest.ECollectorCancellingRequestorsOrderFlow.DLogoutPage;
import org.testng.annotations.Test;

public class ECollectorCancellingRequestorsOrderFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorCancelOrderFlow() throws Exception {

        try {

            //Login
            ALoginPage loginPage = new ALoginPage();
            loginPage.login("0578907890",
                            "Admin@194");

            Thread.sleep(5000);

            // Click Request Orders (RO)
            BRequestOrderRO requestOrderPage = new BRequestOrderRO();
            requestOrderPage.clickFirstRequestOrder();

            //Cancel order
            CCancelOrderPage cancelOrderPage = new CCancelOrderPage();
            cancelOrderPage.cancelOrder();

            //Logout
            DLogoutPage logoutPage = new DLogoutPage(driver);
            logoutPage.clearStorage();

            System.out.println("Collector Cancel Order Flow Completed Successfully");
        }
        catch (Exception e) {

            System.out.println("Collector Cancel Order Flow Failed : " + e.getMessage());
            throw e;
        }
    }
}