package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.ALoginPage;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.BDirectRequestorRegistrationPage;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.CDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class G1CollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Direct Requestor Registration:
        BDirectRequestorRegistrationPage directRequestorRegistrationPage =
                new BDirectRequestorRegistrationPage();
        directRequestorRegistrationPage.clickDirectRequestorRegistration();

        //Direct Requestor Registration Status:
        CDirectRequestorStatusPage directRequestorStatusPage =
                new CDirectRequestorStatusPage();
        directRequestorStatusPage.verifyDirectRequestorStatusTabs();

        ExtentTestListener.logStep("Direct Requestor Registration Status Verified Successfully");
    }
}