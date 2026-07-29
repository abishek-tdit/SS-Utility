package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.ICollectionCenterDirectRequestorRegistrationFlow.ALoginPage;
import com.AndroidTest.ICollectionCenterDirectRequestorRegistrationFlow.BDirectRequestorRegistrationPage;
import com.AndroidTest.ICollectionCenterDirectRequestorRegistrationFlow.CDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class ICollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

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