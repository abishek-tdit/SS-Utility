package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.ASmartBotPage;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.BRaiseSupportTicketPage;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.CTicketHistoryPage;
import org.testng.annotations.Test;

public class E3CollectorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 13)
    public void SmartBotTicketManagement() throws Exception {

        //Smart Bot:
        Thread.sleep(5000);
        ASmartBotPage smartBotPage = new ASmartBotPage();
        smartBotPage.openRaiseTicket();

        //Raise - Ticket:
        BRaiseSupportTicketPage raiseSupportTicketPage = new BRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        //Ticket - History:
        CTicketHistoryPage ticketHistoryPage = new CTicketHistoryPage();
        ticketHistoryPage.openTicketHistory();

        ExtentTestListener.logStep("Smart Bot Raise Ticket Management Completed");
    }
}