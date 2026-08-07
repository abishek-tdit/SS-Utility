package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.FCollectorCustomerCareFlow.ALoginPage;
import com.AndroidTest.FCollectorCustomerCareFlow.BCustomerCarePage;
import com.AndroidTest.FCollectorCustomerCareFlow.CLogoutPage;
import org.testng.annotations.Test;

public class FCollectorCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorCustomerCareFlow() throws Exception {

        //Abi  : 0578907890
        //TDIT : 0500000654

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0500000654",
                "Admin@194");

        ExtentTestListener.logStep("Collector Login Completed Successfully");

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

        ExtentTestListener.logStep("Collector Customer Care Completed Successfully");

    }
}