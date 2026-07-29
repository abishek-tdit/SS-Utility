package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.ECollectionCenterDirectDeliveryOrderFlow.ADirectQuantityOrdersPage;
import com.AndroidTest.ECollectionCenterDirectDeliveryOrderFlow.BCompleteOrder;
import com.AndroidTest.ECollectionCenterDirectDeliveryOrderFlow.CLogoutPage;
import org.testng.annotations.Test;

public class ECollectionCenterDirectDeliveryOrderFlowTest extends BaseClassMobile {

    @Test(priority = 5)
    public void GCollectionCenterDirectDeliveryOrderFlow() throws Exception {

        //TTFVaasan : 0500123001

        //Direct - Order:
        ADirectQuantityOrdersPage ordersPage = new ADirectQuantityOrdersPage();
        ordersPage.clickDirectQuantityOrders();
        ordersPage.clickRecentOrder();
        ordersPage.clickProceedToComplete();
        ordersPage.clickProceedOrder();
        ordersPage.enterAluminiumKg("10");

        //Complete - Order:
        BCompleteOrder completeOrder = new BCompleteOrder();
        completeOrder.clickSubmit();
        completeOrder.clickProceed();
        completeOrder.clickOkPopup();

        //Logout:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection Center Direct Delivery Order Flow Completed");
    }
}