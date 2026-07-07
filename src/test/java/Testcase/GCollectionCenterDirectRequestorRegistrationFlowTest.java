package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.GCollectionCenterDirectRequestorRegistrationFlow.ALoginPage;
import com.AndroidTest.GCollectionCenterDirectRequestorRegistrationFlow.BDirectRequestorRegistrationPage;
import com.AndroidTest.GCollectionCenterDirectRequestorRegistrationFlow.CDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class GCollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        //Direct Requestor Registration
        BDirectRequestorRegistrationPage directRequestorRegistrationPage =
                new BDirectRequestorRegistrationPage();
        directRequestorRegistrationPage.clickDirectRequestorRegistration();

        //Direct Requestor Registration Status
        CDirectRequestorStatusPage directRequestorStatusPage =
                new CDirectRequestorStatusPage();
        directRequestorStatusPage.verifyDirectRequestorStatusTabs();

        System.out.println("Direct Requestor Registration Status Verified Successfully");
    }
}