package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.KCollectionCenterCustomerCareFlow.ACustomerCarePage;
import com.AndroidTest.KCollectionCenterCustomerCareFlow.BLogoutPage;
import org.testng.annotations.Test;

public class KCollectionCenterCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 21)
    public void collectionCenterCustomerCareFlow() throws Exception {

        //Customer Care:
        ACustomerCarePage callPage = new ACustomerCarePage(driver);
        callPage.clickCallIcon();
        Thread.sleep(2000);
        callPage.clickCallButton();
        Thread.sleep(3000);
        callPage.navigateBackToHomePage();
        Thread.sleep(2000);

        //Logout:
        BLogoutPage logoutPage = new BLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection Center Customer Care Completed Successfully");
    }
}