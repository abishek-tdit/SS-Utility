package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.ALoginPage;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.BUnacceptedOrdersPage;
import com.AndroidTest.BCollectionCenterAcceptOrderFlow.CLogoutPage;
import org.testng.annotations.Test;

public class BCollectionCenterAcceptOrderFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void collectionCenterAcceptOrderFlowTest() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Unaccepted - Orders:
        BUnacceptedOrdersPage unacceptedOrdersPage = new BUnacceptedOrdersPage();
        unacceptedOrdersPage.clickUnacceptedOrders();
        unacceptedOrdersPage.clickOrder();
        unacceptedOrdersPage.swipeToAccept();
        unacceptedOrdersPage.clickOkPopup();

        ExtentTestListener.logStep("Accept Order Flow Completed");
        //Logout Page:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection center  Order 2nd  Flow Completed Successfully");
    }
}