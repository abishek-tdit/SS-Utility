package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.B3CollectorRescheduleVerificationFlow.BRequestOrderRO;
import org.testng.annotations.Test;

public class B3CollectorRescheduleVerificationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorRescheduleVerificationFlow() throws Exception {


        //Rahul  : 0500055447
        //TDIT   : 0500000654

//        //Login:
//        ALoginPage loginPage = new ALoginPage();
//        loginPage.login("0500055447",
//                "Admin@194");

        // Verify Rescheduled Order
        BRequestOrderRO requestOrderRO = new BRequestOrderRO();
        requestOrderRO.verifyRescheduledOrder();

    }
}