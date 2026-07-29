package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.ALoginPage;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.BCollectorNavigateToCollectionCenterDOPage;
import com.AndroidTest.CCollectorNavigateToCollectionCenterFlow.CLogoutPage;
import org.testng.annotations.Test;

public class CCollectorNavigateToCollectionCenterFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void collectorNavigateToCollectionCenterTest() throws Exception {

        //Rahul  : 0500055447
        //TDIT   : 0500000654

        // Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500055447",
                        "Admin@194");

        //Collector Navigate To Collection Center:
        BCollectorNavigateToCollectionCenterDOPage doPage = new BCollectorNavigateToCollectionCenterDOPage();
        doPage.openAcceptedDeliveryOrders();

        //Logout:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collector  Navigate 3rd  Flow Completed Successfully");
    }
}