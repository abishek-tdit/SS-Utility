package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.LCollectionCenterProfileFlow.*;
import org.testng.annotations.Test;

public class LCollectionCenterProfileFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectionCenterProfileFlow() throws Exception {

        //TTFVaasan : 0500123001

//        //Login:
//        ASupervisorLoginPage loginPage = new ASupervisorLoginPage();
//        loginPage.login("0500123001",
//                        "Admin@194");

        //Click Account:
        BAccountPage profilePage = new BAccountPage();
        profilePage.clickAccount();

        //Photo upload:
        CProfileImageUploadPage uploadPage = new CProfileImageUploadPage();
        uploadPage.uploadProfileImage();

        //Language:
        DLanguagePage languagePage = new DLanguagePage();
        languagePage.changeLanguage();

        //Screen Mode Change (Dark -> Wait 2 sec -> Light):
        EScreenModePage screenModePage = new EScreenModePage();
        screenModePage.changeScreenMode();

        //Check Update:
        FCheckUpdatePage checkUpdatePage = new FCheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        //Business Hours:
        GBusinessHoursPage businessHours = new GBusinessHoursPage();
        businessHours.businessHours();

        //Logout:
        HLogoutPage logoutPage = new HLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collection Center Profile Flow Completed Successfully");
    }
}