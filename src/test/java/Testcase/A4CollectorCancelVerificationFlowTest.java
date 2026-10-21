package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.A4CollectorCancelVerificationFlow.ALoginPage;
import com.AndroidTest.A4CollectorCancelVerificationFlow.BCancelOrder;
import org.testng.annotations.Test;

public class A4CollectorCancelVerificationFlowTest extends BaseClassMobile {

    @Test(priority = 4)
    public void verifyCollectorCancelOrder() throws Exception {

        //LOGIN
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500055447",
                            "Admin@194");

        //CANCEL ORDER VERIFICATION
        BCancelOrder cancelOrder = new BCancelOrder();
        cancelOrder.verifyCancelOrder();

        // TEST COMPLETED
        System.out.println();
        ExtentTestListener.logStep("==============================================");
        ExtentTestListener.logStep("COLLECTOR CANCEL ORDER VERIFICATION COMPLETED");
        ExtentTestListener.logStep("==============================================");
        Thread.sleep(5000);
    }

}
