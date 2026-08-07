package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.N1SupervisorSmartBotChatFlow.ALoginPage;
import com.AndroidTest.N1SupervisorSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class N1SupervisorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void supervisorSmartBotChatFlowTest() throws Exception {

        //Charlesind     : 0512345600

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0512345600",
                "Admin@194");

        //Smart Bot Chat:
        BSmartBotChatPage smartBotChatPage = new BSmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        ExtentTestListener.logStep("USupervisor SmartBot Chat Flow Login Test Completed Successfully.");
    }
}