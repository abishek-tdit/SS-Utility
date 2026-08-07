package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.OCollectorSupervisorCustomerCareFlow.ALoginPage;
import com.AndroidTest.OCollectorSupervisorCustomerCareFlow.BCustomerCarePage;
import com.AndroidTest.OCollectorSupervisorCustomerCareFlow.CLogoutPage;
import org.testng.annotations.Test;

public class OCollectorSupervisorCustomerCareFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void collectorSupervisorCustomerCareFlow() throws Exception {

        //Charlesind     : 0512345600

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0512345600",
                "Admin@194");

        ExtentTestListener.logStep("Supervisor Login Completed Successfully");

        //Customer Care:
        BCustomerCarePage callPage = new BCustomerCarePage(driver);
        callPage.clickCallIcon();
        Thread.sleep(2000);
        callPage.clickCallButton();
        Thread.sleep(3000);
        callPage.navigateBackToHomePage();
        Thread.sleep(2000);

        //Logout Supervisor:
        CLogoutPage logout = new CLogoutPage();
        logout.logoutSupervisor();

        ExtentTestListener.logStep("Collector Supervisor Customer Care Completed Successfully");

    }
}