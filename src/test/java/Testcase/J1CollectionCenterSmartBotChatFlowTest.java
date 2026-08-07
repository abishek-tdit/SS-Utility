package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.J1CollectionCenterSmartBotChatFlow.ALoginPage;
import com.AndroidTest.J1CollectionCenterSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class J1CollectionCenterSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                       "Admin@194");
        Thread.sleep(5000);

        //Smart Bot Chat:
        BSmartBotChatPage smartBotChatPage = new BSmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        ExtentTestListener.logStep("Smart Bot Chat Completed Successfully");
    }
}