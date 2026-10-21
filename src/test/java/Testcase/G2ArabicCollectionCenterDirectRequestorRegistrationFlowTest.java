package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow.*;
import org.testng.annotations.Test;

public class G2ArabicCollectionCenterDirectRequestorRegistrationFlowTest extends BaseClassMobile {

    @Test(priority = 16)
    public void ArabicDirectRequestorRegistration() throws Exception {

        // =====================================================
        // Arabic Language Change
        // =====================================================

        ExtentTestListener.logStep("Arabic Language Change Flow Started");

        AArabicLanguage.clickAccount();
        AArabicLanguage.clickShowMenu();
        AArabicLanguage.clickArabicLanguage();
        AArabicLanguage.navigateBack();

        ExtentTestListener.logStep("Arabic Language Change Flow Completed Successfully");


        // =====================================================
        // Arabic Direct Requestor Registration
        // =====================================================

        BArabicDirectRequestorRegistrationPage registrationPage =
                new BArabicDirectRequestorRegistrationPage();

        registrationPage.clickDirectRequestorRegistration();

        // Launch Chrome
        CLoginWebExecutivePageForArabicApproval executiveLogin =
                new CLoginWebExecutivePageForArabicApproval();
        executiveLogin.loginExecutive(
                "BqaiqExecutive",
                "BqaiqExecutive@123");


        //Arabic Direct Requestor Registration Status:
        DArabicDirectRequestorStatusPage statusPage =
                new DArabicDirectRequestorStatusPage();
        statusPage.verifyArabicDirectRequestorStatusTabs();

        //Arabic To English
        EChangeToEnglish changeToEnglish = new EChangeToEnglish();
        changeToEnglish.changeToEnglish();

        ExtentTestListener.logStep("Arabic Direct Requestor Registration Status Verified Successfully");
    }
}