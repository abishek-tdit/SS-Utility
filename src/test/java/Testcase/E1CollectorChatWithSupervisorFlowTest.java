package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.E1CollectorChatWithSupervisorFlow.*;
import org.testng.annotations.Test;
public class E1CollectorChatWithSupervisorFlowTest extends BaseClassMobile {

    @Test(priority = 11)
    public void CollectorChatSupervisor() throws Exception {

        //Chat Supervisor:
        AChatSupervisorPage chatPage = new AChatSupervisorPage();
        chatPage.chatWithSupervisor();

        //Logout Collector:
        BLogoutCollectorPage logoutPage = new BLogoutCollectorPage(driver);
        logoutPage.clearStorage();

        //Supervisor Login:
        CSupervisorLoginPage loginPage2 = new CSupervisorLoginPage();
        loginPage2.login("0512345600", "Admin@194");

        //Open Collector Chat (Charelsind):
        DChatCollectorPage page = new DChatCollectorPage();
        page.scrollToViewTeamPerformance();

        //Logout:
        ELogoutSupervisorPage logout = new ELogoutSupervisorPage();
        logout.logoutFromDevice();

        //Collector Login verify
        FCollectorLoginChatCheckPage loginPage = new FCollectorLoginChatCheckPage();
        loginPage.login("0500055447", "Admin@194");

        ExtentTestListener.logStep("Chat Supervisor Flow Completed Successfully");
    }
}