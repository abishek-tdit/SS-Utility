package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.UCollectionCenterSmartBotRaiseTicketManagementFlow.ALoginPage;
import com.AndroidTest.UCollectionCenterSmartBotRaiseTicketManagementFlow.BSmartBotPage;
import com.AndroidTest.UCollectionCenterSmartBotRaiseTicketManagementFlow.CRaiseSupportTicketPage;
import com.AndroidTest.UCollectionCenterSmartBotRaiseTicketManagementFlow.DListOfTicketsPage;
import org.testng.annotations.Test;

public class UCollectionCenterSmartBotRaiseTicketManagementFlowTest extends BaseClassMobile {

    @Test(priority = 2)
    public void verifyCollectionCenterSmartBotRaiseSupportTicket() throws InterruptedException {

        try {

            //TTFVaasan : 0500123001

//            //Login:
//            ASupervisorLoginPage loginPage = new ASupervisorLoginPage();
//           loginPage.login("0500123001",
//                            "Admin@194");
//
//            Thread.sleep(3000);

            //Open SmartBot:
            BSmartBotPage smartBotPage = new BSmartBotPage();
            smartBotPage.openSmartBot();

            Thread.sleep(3000);

            //Raise Support Ticket:
            CRaiseSupportTicketPage raiseSupportTicketPage = new CRaiseSupportTicketPage();
            raiseSupportTicketPage.raiseSupportTicket();

            Thread.sleep(3000);

            //List of Tickets:
            DListOfTicketsPage listOfTicketsPage = new DListOfTicketsPage();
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