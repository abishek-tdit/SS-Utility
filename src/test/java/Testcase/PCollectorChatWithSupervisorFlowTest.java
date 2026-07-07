package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.PCollectorChatWithSupervisorFlow.*;
import org.testng.annotations.Test;
public class PCollectorChatWithSupervisorFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //Charelsi Collector : 0578907890
        // Login
        ACollectorLoginPage1 loginPage1 = new ACollectorLoginPage1();
        loginPage1.login("0578907890",
                         "Admin@194");

        //Chat Supervisor
        BChatSupervisorPage chatPage = new BChatSupervisorPage();
        chatPage.chatWithSupervisor();

        //Logout Collector
        CLogoutCollectorPage logoutPage = new CLogoutCollectorPage(driver);
        logoutPage.clearStorage();

        //Operations Supervisor  : 0558248664
        //Abishek Supervisor     : 0512345600
        //Supervisor Login
        DSupervisorLoginPage loginPage2 = new DSupervisorLoginPage();
        loginPage2.login("0512345600",
                         "Admin@194");

        //Open Collector Chat (Charelsind)
        EChatCollectorPage page = new EChatCollectorPage();
        page.scrollToViewTeamPerformance();

        //Logout
        FLogoutSupervisorPage logout = new FLogoutSupervisorPage();
        logout.logoutFromDevice();

        //Charelsi Collector : 0578907890
        //Collector Login verify
        GCollectorLoginChatCheckPage loginPage = new GCollectorLoginChatCheckPage();
        loginPage.login("0578907890",
                        "Admin@194");

        System.out.println("Chat Supervisor Flow Completed Successfully");
    }
}