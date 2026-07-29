package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.RCollectorSmartBotChatFlow.ALoginPage;
import com.AndroidTest.RCollectorSmartBotChatFlow.BSmartBotChatPage;
import org.testng.annotations.Test;

public class RCollectorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //Abi  : 0578907890
        //TDIT : 0500000654

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500000654",
                         "Admin@194");
        Thread.sleep(5000);

        //Smart Bot Chat:
        BSmartBotChatPage smartBotPage = new BSmartBotChatPage();
        smartBotPage.openSmartBotChat();

        ExtentTestListener.logStep("Smart Bot Chat Completed Successfully");
    }
}