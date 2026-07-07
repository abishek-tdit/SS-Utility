package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.QCollectorSmartBotChatFlow.ALoginPage;
import com.AndroidTest.QCollectorSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class QCollectorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //.Charelsi Collector : 0578907890

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0578907890",
                         "Admin@194");

        //Smart Bot Chat
        BSmartBotChatPage smartBotPage = new BSmartBotChatPage();
        smartBotPage.openSmartBotChat();

        System.out.println("Smart Bot Chat Completed Successfully");
    }
}