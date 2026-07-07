package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.TCollectionCenterSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.TCollectionCenterSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.TCollectionCenterSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.TCollectionCenterSmartBotRaiseTicketManagementFlow.DListOfTicketsPage;
import org.testng.annotations.Test;

public class TCollectionCenterSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void verifyCollectionCenterSmartBotRaiseSupportTicket() throws InterruptedException {

        try {

            System.out.println("========== Collection Center SmartBot Raise Support Ticket Test Started ==========");

            // Ajees     : 0500123011 Individual CC
            // TTFVaasan : 0500123001 Corporate  CC

            // Login
            ALoginPage loginPage = new ALoginPage();
           loginPage.login("0500123001",
                            "Admin@194");

            Thread.sleep(3000);

            // Open SmartBot
            BSmartBotPage smartBotPage = new BSmartBotPage();
            smartBotPage.openSmartBot();

            Thread.sleep(3000);

            // Raise Support Ticket
            CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
            raiseSupportTicketPage.raiseSupportTicket();

            Thread.sleep(3000);

            // List of Tickets
            DListOfTicketsPage listOfTicketsPage = new DListOfTicketsPage();
            listOfTicketsPage.listOfTickets();

            System.out.println("========== Collection Center SmartBot Raise Support Ticket Test Passed ==========");

        }
        catch (Exception e)
        {
            System.out.println("========== Raise  Ticket Test Failed ==========");
            e.printStackTrace();
            throw e;
        }
    }
}