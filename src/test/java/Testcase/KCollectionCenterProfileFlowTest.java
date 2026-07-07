package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.KCollectionCenterProfileFlow.*;
import org.testng.annotations.Test;

public class KCollectionCenterProfileFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectionCenterProfileFlow() throws Exception {

        // Ajees     : 0500123011 Individual CC
        // TTFVaasan : 0500123001 Corporate  CC

        // Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500123001",
                        "Admin@194");

        // Click Account
        BAccountPage profilePage = new BAccountPage();
        profilePage.clickAccount();

        //Photo upload
        CProfileImageUploadPage uploadPage = new CProfileImageUploadPage();
        uploadPage.uploadProfileImage();

        //Language
        DLanguagePage languagePage = new DLanguagePage();
        languagePage.changeLanguage();

        // Screen Mode Change (Dark -> Wait 2 sec -> Light)
        EScreenModePage screenModePage = new EScreenModePage();
        screenModePage.changeScreenMode();

        //Check Update
        FCheckUpdatePage checkUpdatePage = new FCheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        // Business Hours
        GBusinessHoursPage businessHours = new GBusinessHoursPage();
        businessHours.businessHours();

        //Logout Page
        HLogoutPage logoutPage = new HLogoutPage(driver);
        logoutPage.clearStorage();

        System.out.println("Collection Center Profile Flow Completed Successfully");
    }
}