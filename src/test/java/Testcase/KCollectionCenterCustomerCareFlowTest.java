package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.KCollectionCenterCustomerCareFlow.ALoginPage;
import com.AndroidTest.KCollectionCenterCustomerCareFlow.BCustomerCarePage;
import com.AndroidTest.KCollectionCenterCustomerCareFlow.CLogoutPage;
import org.testng.annotations.Test;

public class KCollectionCenterCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void collectionCenterCustomerCareFlow() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0500123001",
                "Admin@194");

        ExtentTestListener.logStep("Collection Center Login Completed Successfully");

        //Customer Care:
        BCustomerCarePage callPage = new BCustomerCarePage(driver);
        callPage.clickCallIcon();
        Thread.sleep(2000);
        callPage.clickCallButton();
        Thread.sleep(3000);
        callPage.navigateBackToHomePage();
        Thread.sleep(2000);

        //Logout:
        CLogoutPage logoutPage = new CLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection Center Customer Care Completed Successfully");
    }
}