package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.LCollectorSupervisorProfileFlow.*;
import org.testng.annotations.Test;

public class LCollectorSupervisorProfileFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorSupervisorProfileFlow() throws Exception {

        //Operations Supervisor  : 0558248664
        //Abishek Supervisor     : 0512345600

        //Login
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0512345600",
                        "Admin@194");

        //Profile Click
        BProfilePage profile = new BProfilePage();
        profile.openProfile();

        // Upload Profile Photo
        CPhotoUploadPage photoPage = new CPhotoUploadPage();
        photoPage.uploadProfilePhoto();

        // Change Language
        DLanguagePage languagePage = new DLanguagePage();
        languagePage.changeLanguage();

        //Check Update
        ECheckUpdatePage checkUpdatePage = new ECheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        //Logout
        FLogoutPage logoutPage = new FLogoutPage();
        logoutPage.logoutFromDevice();

        System.out.println("✅ Collector Supervisor Login Flow Completed Successfully");
    }
}