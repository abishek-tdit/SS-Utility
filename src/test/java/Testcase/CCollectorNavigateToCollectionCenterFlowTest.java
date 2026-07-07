package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.ALoginPage;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.BCollectorNavigateToCollectionCenterDOPage;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.CLogoutPage;
import org.testng.annotations.Test;

public class CCollectorNavigateToCollectionCenterFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void ALoginPage() throws Exception {

        //.Charelsi Collector : 0578907890

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0578907890",
                        "Admin@194");

        //Collector Navigate To Collection Center
        BCollectorNavigateToCollectionCenterDOPage doPage = new BCollectorNavigateToCollectionCenterDOPage();
        doPage.openAcceptedDeliveryOrders();

        //Logout
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        System.out.println("Collection Center Login Flow Completed");
    }
}