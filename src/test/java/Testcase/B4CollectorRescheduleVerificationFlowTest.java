package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.B4CollectorRescheduleVerificationFlow.ALoginPage;
import com.AndroidTest.B4CollectorRescheduleVerificationFlow.BRescheduleOrder;
import org.testng.annotations.Test;

public class B4CollectorRescheduleVerificationFlowTest extends BaseClassMobile {

    @Test(priority = 8)
    public void collectorRescheduleVerificationFlow() throws Exception {

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500055447", "Admin@194");

        // =========================================================
        // VERIFY RESCHEDULED ORDER
        // =========================================================
         BRescheduleOrder requestOrderRO = new BRescheduleOrder();
         requestOrderRO.verifyRescheduledOrder();

         ExtentTestListener.logStep("Collector Reschedule Verification Flow Completed");

    }
}