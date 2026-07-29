package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.JArabicCollectionCenterDirectRequestorRegistrationFlow.AArabicLoginPage;
import com.AndroidTest.JArabicCollectionCenterDirectRequestorRegistrationFlow.BArabicDirectRequestorRegistrationPage;
import com.AndroidTest.JArabicCollectionCenterDirectRequestorRegistrationFlow.CArabicDirectRequestorStatusPage;
import org.testng.annotations.Test;

public class JArabicCollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void ALoginPage() throws Exception {

        //TTFVaasan : 0500123001

        //Login:
        AArabicLoginPage loginPage = new AArabicLoginPage();
        loginPage.login(
                "0500123001",
                "Admin@194");

        //Arabic Direct Requestor Registration:
        BArabicDirectRequestorRegistrationPage registrationPage =
                new BArabicDirectRequestorRegistrationPage();
        registrationPage.clickDirectRequestorRegistration();

        //Arabic Direct Requestor Registration Status:
        CArabicDirectRequestorStatusPage statusPage =
                new CArabicDirectRequestorStatusPage();
          statusPage.validateDirectRequestStatusPage();

        ExtentTestListener.logStep("Arabic Direct Requestor Registration Status Verified Successfully");
    }
}