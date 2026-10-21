package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.CCollectorProfileFlow.*;
import org.testng.annotations.Test;

public class CCollectorProfileFlowTest extends BaseClassMobile {

    @Test(priority = 9)
    public void verifyProfilePage() throws Exception {

        //Click Profile:
        Thread.sleep(5000);
        AProfilePage profilePage = new AProfilePage(driver);
        profilePage.clickProfile();
        Thread.sleep(3000);

        //Photo upload:
        BProfileImageUploadPage uploadPage = new BProfileImageUploadPage();
        uploadPage.uploadProfileImage();
        Thread.sleep(3000);

        //Language:
        CLanguagePage languagePage = new CLanguagePage();
        languagePage.changeLanguage();
        Thread.sleep(3000);

        //check-update:
        DCheckUpdatePage checkUpdatePage = new DCheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        Thread.sleep(3000);

        //Business Hours:
        EBusinessHoursPage businessHoursPage = new EBusinessHoursPage();
        businessHoursPage.clickBusinessHours();


        ExtentTestListener.logStep("✅ Profile Flow Completed Successfully");
    }
}