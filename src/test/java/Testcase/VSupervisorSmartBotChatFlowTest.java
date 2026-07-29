package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.VSupervisorSmartBotChatFlow.ALoginPage;
import com.AndroidTest.VSupervisorSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class VSupervisorSmartBotChatFlowTest extends BaseClassMobile {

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