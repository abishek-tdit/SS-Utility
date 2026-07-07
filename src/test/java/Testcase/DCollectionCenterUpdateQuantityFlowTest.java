package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.DCollectionCenterUpdateQuantityFlow.ALoginPage;
import com.AndroidTest.DCollectionCenterUpdateQuantityFlow.BPickupQuantityOrdersPage;
import com.AndroidTest.DCollectionCenterUpdateQuantityFlow.CLogoutPage;
import org.testng.annotations.Test;

public class DCollectionCenterUpdateQuantityFlowTest extends BaseClassMobile {

    @Test(priority = 4)
    public void ALoginPage() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Pickup Quantity - Orders
        BPickupQuantityOrdersPage pickupQuantityOrdersPage = new BPickupQuantityOrdersPage();
        pickupQuantityOrdersPage.clickPickupQuantityOrders();

        //Logout Page
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        System.out.println("Collection Center Update Quantity Flow Completed");
    }
}