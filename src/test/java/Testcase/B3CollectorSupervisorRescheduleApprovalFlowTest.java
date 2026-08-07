package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.B3CollectorSupervisorRescheduleApprovalFlow.*;
import org.testng.annotations.Test;

public class B3CollectorSupervisorRescheduleApprovalFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void RescheduleApprovalCollectorSupervisorFlow() throws Exception {

        //Charlesind     : 0512345600 Supervisor

        //Login:
//        ASupervisorLoginPage loginPage = new ASupervisorLoginPage();
//        loginPage.login("0512345600",
//                "Admin@194");
//
//        ExtentTestListener.logStep("Login Completed Successfully");
//
//        // Reschedule Approval
//        BRescheduleApprovalPage rescheduleApprovalPage = new BRescheduleApprovalPage();
//        rescheduleApprovalPage.openRescheduleOrders();
//
//        // Launch Chrome
//        CLoginWebExecutivePage executiveLogin = new CLoginWebExecutivePage();
//        executiveLogin.loginExecutive(
//                "SOEQA",
//                "SOEQA");

        //Order History:
        DOrderHistoryPage.openCancelledOrderDetails();

        // Logout Supervisor:
        ELogoutSupervisorPage logout = new ELogoutSupervisorPage();
        logout.logoutSupervisor();

        ExtentTestListener.logStep("Cancel Approval Collector Supervisor Flow Completed");
    }
}
