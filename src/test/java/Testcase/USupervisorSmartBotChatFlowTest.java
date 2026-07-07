package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.USupervisorSmartBotChatFlow.ALoginPage;
import com.AndroidTest.USupervisorSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class USupervisorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void supervisorSmartBotChatFlowTest() throws Exception {

        //.Operations Supervisor  : 0558248664
        //.Abishek Supervisor     : 0512345600

        //.Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login(
                "0512345600",
                "Admin@194");

        // Smart Bot Chat
        BSmartBotChatPage smartBotChatPage = new BSmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        System.out.println("USupervisor SmartBot Chat Flow Login Test Completed Successfully.");
    }
}