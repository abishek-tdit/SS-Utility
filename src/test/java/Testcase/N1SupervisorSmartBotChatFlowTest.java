package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.N1SupervisorSmartBotChatFlow.ASmartBotChatPage;
import org.testng.annotations.Test;

public class N1SupervisorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 24)
    public void supervisorSmartBotChatFlowTest() throws Exception {

        //Smart Bot Chat:
        ASmartBotChatPage smartBotChatPage = new ASmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        ExtentTestListener.logStep("Supervisor SmartBot Chat Flow Login Test Completed Successfully.");
    }
}