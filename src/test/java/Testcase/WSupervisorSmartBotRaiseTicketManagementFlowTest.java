package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.WSupervisorSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.WSupervisorSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.WSupervisorSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.WSupervisorSmartBotRaiseTicketManagementFlow.DTicketHistoryPage;
import org.testng.annotations.Test;

public class WSupervisorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void supervisorSmartBotRaiseTicketManagementFlow() throws InterruptedException {

        //Charlesind     : 0512345600

        //Login:
//        ASupervisorLoginPage loginPage = new ASupervisorLoginPage();
//        loginPage.login(
//                "0512345600",
//                "Admin@194");

        //Open SmartBot:
        BSmartBotPage smartBotPage = new BSmartBotPage();
        smartBotPage.openSmartBot();

        //Raise Support Ticket:
        CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        //List of Tickets:
        DTicketHistoryPage TicketHistory = new DTicketHistoryPage();
        TicketHistory.TicketHistory();

        ExtentTestListener.logStep("========== Supervisor SmartBot Raise Ticket Management Flow Completed Successfully ==========");
    }
}