package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow.DTicketHistoryPage;
import org.testng.annotations.Test;

public class RCollectorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //.Charelsind  Collector : 0578907890

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0578907890",
                        "Admin@194");

        //Smart Bot
        BSmartBotPage smartBotPage = new BSmartBotPage();
        smartBotPage.openRaiseTicket();

        //Raise - Ticket
        CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        // Ticket - History
        DTicketHistoryPage ticketHistoryPage = new DTicketHistoryPage();
        ticketHistoryPage.openTicketHistory();

        System.out.println("Smart Bot Raise Ticket Management Completed");
    }
}