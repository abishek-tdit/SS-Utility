package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.A3CollectorSupervisorCancelApprovalFlow.*;
import org.testng.annotations.Test;

public class A3CollectorSupervisorCancelApprovalFlowTest extends BaseClassMobile {

    @Test(priority = 3)
    public void cancelApprovalCollectorSupervisorFlow() throws Exception {

        //Charles     : 0512345600 Supervisor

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
                "SOEApprovals",
                "Admin@194");

        // Order History → Cancel Orders → Saved Order → View Details
        DOrderHistoryPage orderHistoryPage = new DOrderHistoryPage();
        orderHistoryPage.verifyCancelledOrderApproval();

        ExtentTestListener.logStep( "Collector Supervisor Cancel Approval Flow Completed Successfully");

        // Logout Supervisor:
        ELogoutSupervisorPage logoutPage = new ELogoutSupervisorPage();
        logoutPage.logoutSupervisor();

        ExtentTestListener.logStep("Cancel Approval Collector Supervisor Flow Completed");
    }
}