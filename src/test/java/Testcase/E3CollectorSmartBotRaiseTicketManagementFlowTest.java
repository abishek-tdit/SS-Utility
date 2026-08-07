package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow.DTicketHistoryPage;
import org.testng.annotations.Test;

public class E3CollectorSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //Abi  : 0578907890
        //TDIT : 0500000654

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500000654",
                        "Admin@194");
        Thread.sleep(5000);

        //Smart Bot:
        BSmartBotPage smartBotPage = new BSmartBotPage();
        smartBotPage.openRaiseTicket();

        //Raise - Ticket:
        CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
        raiseSupportTicketPage.raiseSupportTicket();

        //Ticket - History:
        DTicketHistoryPage ticketHistoryPage = new DTicketHistoryPage();
        ticketHistoryPage.openTicketHistory();

        ExtentTestListener.logStep("Smart Bot Raise Ticket Management Completed");
    }
}