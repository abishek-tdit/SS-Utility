package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.OCollectorSupervisorCustomerCareFlow.ACustomerCarePage;
import com.AndroidTest.OCollectorSupervisorCustomerCareFlow.BLogoutPage;
import org.testng.annotations.Test;

public class OCollectorSupervisorCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 26)
    public void collectorSupervisorCustomerCareFlow() throws Exception {

        //Customer Care:
        ACustomerCarePage callPage = new ACustomerCarePage(driver);
        callPage.clickCallIcon();
        Thread.sleep(2000);
        callPage.clickCallButton();
        Thread.sleep(3000);
        callPage.navigateBackToHomePage();
        Thread.sleep(2000);

        //Logout Supervisor:
        BLogoutPage logout = new BLogoutPage();
        logout.logoutSupervisor();

        ExtentTestListener.logStep("Collector Supervisor Customer Care Completed Successfully");

    }
}