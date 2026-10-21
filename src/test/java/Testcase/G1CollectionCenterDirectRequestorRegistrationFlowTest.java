package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.ALoginPage;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.BDirectRequestorRegistrationPage;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.CLoginWebExecutivePageForApproval;
import com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow.DDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class G1CollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 15)
    public void DirectRequestorRegistration() throws Exception {

        //TTFVaasan : 0500123001
        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Direct Requestor Registration:
        BDirectRequestorRegistrationPage directRequestorRegistrationPage =
                new BDirectRequestorRegistrationPage();
        directRequestorRegistrationPage.clickDirectRequestorRegistration();

        // Launch Chrome
        CLoginWebExecutivePageForApproval executiveLogin =
                new CLoginWebExecutivePageForApproval();
        executiveLogin.loginExecutive(
                "BqaiqExecutive",
                "BqaiqExecutive@123");

        //Direct Requestor Registration Status:
        DDirectRequestorStatusPage directRequestorStatusPage =
                new DDirectRequestorStatusPage();
        directRequestorStatusPage.verifyDirectRequestorStatusTabs();

        ExtentTestListener.logStep("Direct Requestor Registration Status Verified Successfully");
    }
}