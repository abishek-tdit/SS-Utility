package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.FCollectorSupervisorCancelApprovalFlow.*;

import org.testng.annotations.Test;

public class FCollectorSupervisorCancelApprovalFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void cancelApprovalCollectorSupervisorFlow() throws Exception {

        //.Operations Supervisor  : 0558248664
        //.Abishek Supervisor     : 0512345600

        //.Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0512345600",
                        "Admin@194");

        System.out.println("Login Completed Successfully");

        //Cancel Approval:
        BCancelApprovalPage cancelApprovalPage = new BCancelApprovalPage();
        cancelApprovalPage.openCancelledOrders();

//        // Launch Chrome
//        CLoginWebExecutivePage executiveLogin = new CLoginWebExecutivePage();
//
//        executiveLogin.loginExecutive(
//                "SOE2",
//                "SOE2");

        //Order History
        DOrderHistoryPage.openCancelledOrderDetails();

        // Logout Supervisor
        ELogoutSupervisorPage logout = new ELogoutSupervisorPage();
        logout.logoutSupervisor();

        System.out.println("Cancel Approval Collector Supervisor Flow Completed");
    }
}