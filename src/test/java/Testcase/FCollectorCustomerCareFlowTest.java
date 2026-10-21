package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.FCollectorCustomerCareFlow.ACustomerCarePage;
import com.AndroidTest.FCollectorCustomerCareFlow.BLogoutPage;
import org.testng.annotations.Test;

public class FCollectorCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 14)
    public void collectorCustomerCareFlow() throws Exception {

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
        logoutPage.Logout();

        ExtentTestListener.logStep("Collector Customer Care Completed Successfully");

    }
}