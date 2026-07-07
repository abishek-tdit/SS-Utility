package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow.DTicketHistoryPage;
import org.testng.annotations.Test;

public class VSupervisorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void supervisorSmartBotRaiseTicketManagementFlow() throws InterruptedException {

        System.out.println("========== Supervisor SmartBot Raise Ticket Management Flow Started ==========");

        //.Operations Supervisor  : 0558248664
        //.Abishek Supervisor     : 0512345600

        //.Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0512345600",
                "Admin@194");

        // Open SmartBot
        BSmartBotPage smartBotPage = new BSmartBotPage();
        smartBotPage.openSmartBot();

        // Raise Support Ticket
        CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        // List of Tickets
        DTicketHistoryPage TicketHistory = new DTicketHistoryPage();
        TicketHistory.TicketHistory();

        System.out.println("========== Supervisor SmartBot Raise Ticket Management Flow Completed Successfully ==========");
    }
}