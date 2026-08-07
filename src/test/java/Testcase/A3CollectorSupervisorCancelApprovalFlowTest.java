package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.A3CollectorSupervisorCancelApprovalFlow.*;
import org.testng.annotations.Test;

public class A3CollectorSupervisorCancelApprovalFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void cancelApprovalCollectorSupervisorFlow() throws Exception {

        //Charlesind     : 0512345600 Supervisor

        //Login:
        ASupervisorLoginPage loginPage = new ASupervisorLoginPage();
        loginPage.login("0512345600",
                           "Admin@194");

        ExtentTestListener.logStep("Login Completed Successfully");

        //Cancel Approval:
        BCancelApprovalPage cancelApprovalPage = new BCancelApprovalPage();
        cancelApprovalPage.openCancelledOrders();

        // Launch Chrome
        CLoginWebExecutivePage executiveLogin = new CLoginWebExecutivePage();
        executiveLogin.loginExecutive(
                "SOEQA",
                "SOEQA");

        //Order History:
        DOrderHistoryPage.openCancelledOrderDetails();

        // Logout Supervisor:
        ELogoutSupervisorPage logout = new ELogoutSupervisorPage();
        logout.logoutSupervisor();

        ExtentTestListener.logStep("Cancel Approval Collector Supervisor Flow Completed");
    }
}