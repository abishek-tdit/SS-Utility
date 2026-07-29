package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.KCollectorProfileFlow.*;
import org.testng.annotations.Test;

public class KCollectorProfileFlowTest extends BaseClassMobile {

    @Test
    public void verifyProfilePage() throws Exception {

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0578907890",
                            "Admin@194");

        Thread.sleep(5000);

        //Click Profile:
        BProfilePage profilePage = new BProfilePage(driver);
        profilePage.clickProfile();

        Thread.sleep(3000);

        //Photo upload:
        CProfileImageUploadPage uploadPage = new CProfileImageUploadPage();
        uploadPage.uploadProfileImage();

        Thread.sleep(3000);

        //Language:
        DLanguagePage languagePage = new DLanguagePage();
        languagePage.changeLanguage();

        Thread.sleep(3000);

        //check-update:
        ECheckUpdatePage checkUpdatePage = new ECheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        Thread.sleep(3000);

        //Business Hours:
        FBusinessHoursPage businessHoursPage = new FBusinessHoursPage();
        businessHoursPage.clickBusinessHours();

        //Free Up Space:
        GFreeUpSpaceAndLogoutPage logoutPage = new GFreeUpSpaceAndLogoutPage();
        logoutPage.freeUpSpaceAndLogout();

        ExtentTestListener.logStep("✅ Profile Flow Completed Successfully");
    }
}