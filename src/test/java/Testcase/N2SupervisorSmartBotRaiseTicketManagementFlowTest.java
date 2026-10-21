package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.N2SupervisorSmartBotRaiseTicketManagementFlow.ASmartBotPage;
import com.AndroidTest.N2SupervisorSmartBotRaiseTicketManagementFlow.BRaiseSupportTicketPage;
import com.AndroidTest.N2SupervisorSmartBotRaiseTicketManagementFlow.CTicketHistoryPage;
import org.testng.annotations.Test;

public class N2SupervisorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 25)
    public void supervisorSmartBotRaiseTicketManagementFlow() throws InterruptedException {

        //Open SmartBot:
        ASmartBotPage smartBotPage = new ASmartBotPage();
        smartBotPage.openSmartBot();

        //Raise Support Ticket:
        BRaiseSupportTicketPage raiseSupportTicketPage = new BRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        //List of Tickets:
        CTicketHistoryPage TicketHistory = new CTicketHistoryPage();
        TicketHistory.TicketHistory();

        ExtentTestListener.logStep("Supervisor SmartBot Raise Ticket Management Flow Completed Successfully");
    }
}