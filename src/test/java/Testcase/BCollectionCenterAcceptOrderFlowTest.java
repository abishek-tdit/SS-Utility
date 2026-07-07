package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.ALoginPage;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.BUnacceptedOrdersPage;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.CLogoutPage;
import org.testng.annotations.Test;

public class BCollectionCenterAcceptOrderFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void loginTest() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Unaccepted - Orders
        BUnacceptedOrdersPage unacceptedOrdersPage = new BUnacceptedOrdersPage();
        unacceptedOrdersPage.clickUnacceptedOrders();
        unacceptedOrdersPage.clickOrder();
        unacceptedOrdersPage.swipeToAccept();
        unacceptedOrdersPage.clickOkPopup();

        //Logout Page
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        System.out.println("Accept Order Flow Completed");
    }
}