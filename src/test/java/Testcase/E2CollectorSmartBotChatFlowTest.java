package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.E2CollectorSmartBotChatFlow.ASmartBotChatPage;
import org.testng.annotations.Test;

public class E2CollectorSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 12)
    public void ASmartBotChatPage() throws Exception {

        //Smart Bot Chat:
        ASmartBotChatPage smartBotPage = new ASmartBotChatPage();
        smartBotPage.openSmartBotChat();

        ExtentTestListener.logStep("Smart Bot Chat Completed Successfully");
    }
}