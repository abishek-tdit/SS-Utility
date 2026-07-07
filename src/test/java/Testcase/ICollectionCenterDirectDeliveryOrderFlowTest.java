package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.ICollectionCenterDirectDeliveryOrderFlow.ALoginPage;
import com.AndroidTest.ICollectionCenterDirectDeliveryOrderFlow.BDirectQuantityOrdersPage;
import com.AndroidTest.ICollectionCenterDirectDeliveryOrderFlow.CCompleteOrder;
import org.testng.annotations.Test;

public class ICollectionCenterDirectDeliveryOrderFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void GCollectionCenterDirectDeliveryOrderFlow() throws Exception {

        // Ajees : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                            "Admin@194");

        //Direct - Order
        BDirectQuantityOrdersPage ordersPage = new BDirectQuantityOrdersPage();
        ordersPage.clickDirectQuantityOrders();
        ordersPage.clickRecentOrder();
        ordersPage.clickProceedToComplete();
        ordersPage.clickProceedOrder();
        ordersPage.enterAluminiumKg("10");

        //Complete - Order
        CCompleteOrder completeOrder = new CCompleteOrder();
        completeOrder.clickSubmit();
        completeOrder.clickProceed();
        completeOrder.clickOkPopup();

        System.out.println("Collection Center Direct Delivery Order Flow Completed");
    }
}