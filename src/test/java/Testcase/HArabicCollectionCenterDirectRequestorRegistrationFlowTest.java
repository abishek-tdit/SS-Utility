package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.HArabicCollectionCenterDirectRequestorRegistrationFlow.AArabicLoginPage;
import com.AndroidTest.HArabicCollectionCenterDirectRequestorRegistrationFlow.BArabicDirectRequestorRegistrationPage;
import com.AndroidTest.HArabicCollectionCenterDirectRequestorRegistrationFlow.CArabicDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class HArabicCollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        AArabicLoginPage loginPage = new AArabicLoginPage();
        loginPage.login(
                "0500123001",
                "Admin@194");


        //Arabic Direct Requestor Registration
        BArabicDirectRequestorRegistrationPage registrationPage =
                new BArabicDirectRequestorRegistrationPage();
        registrationPage.clickDirectRequestorRegistration();

        //Arabic Direct Requestor Registration Status
        CArabicDirectRequestorStatusPage statusPage =
                new CArabicDirectRequestorStatusPage();
          statusPage.validateDirectRequestStatusPage();

        System.out.println("Arabic Direct Requestor Registration Status Verified Successfully");
    }
}