package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.J2CollectionCenterSmartBotRaiseTicketManagementFlow.ASmartBotPage;
import com.AndroidTest.J2CollectionCenterSmartBotRaiseTicketManagementFlow.BRaiseSupportTicketPage;
import com.AndroidTest.J2CollectionCenterSmartBotRaiseTicketManagementFlow.CListOfTicketsPage;
import org.testng.annotations.Test;

public class J2CollectionCenterSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 20)
    public void verifyCollectionCenterSmartBotRaiseSupportTicket() throws InterruptedException {

        try {
            Thread.sleep(3000);
            //Open SmartBot:
            ASmartBotPage smartBotPage = new ASmartBotPage();
            smartBotPage.openSmartBot();

            Thread.sleep(3000);

            //Raise Support Ticket:
            BRaiseSupportTicketPage raiseSupportTicketPage = new BRaiseSupportTicketPage();
            raiseSupportTicketPage.raiseSupportTicket();

            Thread.sleep(3000);

            //List of Tickets:
            CListOfTicketsPage listOfTicketsPage = new CListOfTicketsPage();
            listOfTicketsPage.listOfTickets();

            ExtentTestListener.logStep("========== Collection Center SmartBot Raise Support Ticket Test Passed ==========");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("========== Raise  Ticket Test Failed ==========");
            e.printStackTrace();
            throw e;
        }
    }
}