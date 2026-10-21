package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.HCollectionCenterProfileFlow.*;
import org.testng.annotations.Test;

public class HCollectionCenterProfileFlowTest extends BaseClassMobile {

    @Test(priority = 17)
    public void collectionCenterProfileFlow() throws Exception {


        //Photo upload:
        BProfileImageUploadPage uploadPage = new BProfileImageUploadPage();
        uploadPage.uploadProfileImage();

//        //Language:
//        CLanguagePage languagePage = new CLanguagePage();
//        languagePage.changeLanguage();

        //Screen Mode Change (Dark -> Wait 2 sec -> Light):
        DScreenModePage screenModePage = new DScreenModePage();
        screenModePage.changeScreenMode();

        //Check Update:
        ECheckUpdatePage checkUpdatePage = new ECheckUpdatePage();
        checkUpdatePage.checkForUpdate();

        //Business Hours:
        FBusinessHoursPage businessHours = new FBusinessHoursPage();
        businessHours.businessHours();

        ExtentTestListener.logStep("Collection Center Profile Flow Completed Successfully");
    }
}