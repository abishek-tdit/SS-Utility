package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.E1CollectorChatWithSupervisorFlow.*;
import org.testng.annotations.Test;
public class E1CollectorChatWithSupervisorFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //Abi  : 0578907890
        //TDIT : 0500000654

        //Login:
        ACollectorLoginPage1 loginPage1 = new ACollectorLoginPage1();
        loginPage1.login("0500000654",
                         "Admin@194");

        //Chat Supervisor:
        BChatSupervisorPage chatPage = new BChatSupervisorPage();
        chatPage.chatWithSupervisor();

        //Logout Collector:
        CLogoutCollectorPage logoutPage = new CLogoutCollectorPage(driver);
        logoutPage.clearStorage();

        //Charlesind     : 0512345600
        //Supervisor Login:
        DSupervisorLoginPage loginPage2 = new DSupervisorLoginPage();
        loginPage2.login("0512345600",
                         "Admin@194");

        //Open Collector Chat (Charelsind):
        EChatCollectorPage page = new EChatCollectorPage();
        page.scrollToViewTeamPerformance();

        //Logout:
        FLogoutSupervisorPage logout = new FLogoutSupervisorPage();
        logout.logoutFromDevice();

        //Abi  : 0578907890
        //TDIT : 0500000654
        //Collector Login verify
        GCollectorLoginChatCheckPage loginPage = new GCollectorLoginChatCheckPage();
        loginPage.login("0500000654",
                        "Admin@194");

        ExtentTestListener.logStep("Chat Supervisor Flow Completed Successfully");
    }
}