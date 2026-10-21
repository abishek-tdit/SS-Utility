package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.J1CollectionCenterSmartBotChatFlow.ASmartBotChatPage;
import org.testng.annotations.Test;

public class J1CollectionCenterSmartBotChatFlowTest extends BaseClassMobile {

    @Test(priority = 19)
    public void ASmartBotChatPage() throws Exception {

        Thread.sleep(5000);

        //Smart Bot Chat:
        ASmartBotChatPage smartBotChatPage = new ASmartBotChatPage();
        smartBotChatPage.openSmartBotChat();

        ExtentTestListener.logStep("Smart Bot Chat Completed Successfully");
    }
}