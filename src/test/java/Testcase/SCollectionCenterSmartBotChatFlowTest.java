package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.SCollectionCenterSmartBotChatFlow.ALoginPage;
import com.AndroidTest.SCollectionCenterSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class SCollectionCenterSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                       "Admin@194");

        // Smart Bot Chat
        BSmartBotChatPage smartBotChatPage = new BSmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        System.out.println("Smart Bot Chat Completed Successfully");
    }
}