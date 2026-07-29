package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.ACollectorUtilityOrderCompleteFlow.*;
import org.testng.annotations.Test;

public class ACollectorUtilityOrderCompleteFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorUtilityOrderCompleteFlow() throws Exception {

        //Rahul  : 0500055447
        //TDIT   : 0500000654

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0500055447",
                        "Admin@194");

        // Open Request Order
        BRequestOrderROPage1 requestOrderPage = new BRequestOrderROPage1();
        requestOrderPage.openLatestRequestOrder();

        //Navigation Flow:
        CNavigationPage navigationPage = new CNavigationPage();
        navigationPage.completeNavigation();

        // Pickup Verification
        DPickupOTPVerificationPage pickupVerificationPage =
                new DPickupOTPVerificationPage();

        pickupVerificationPage.verifyPickup();

        //Order Completion:
        ERequestOrderROPage2 orderCompletionPage = new ERequestOrderROPage2();
        orderCompletionPage.completeOrder();

        //Material Image:
        FUploadPackedMaterialsImagePage imageUploadPage = new FUploadPackedMaterialsImagePage();
        imageUploadPage.uploadImage();

        //Assign Order:
        GDeliveryOrderAssignToCollectionCenterPage deliveryOrderPage = new GDeliveryOrderAssignToCollectionCenterPage(driver);
        deliveryOrderPage.openRequestOrdersAndRODO();

        //Logout Page:
        HLogoutPage logoutPage = new HLogoutPage(driver);
        logoutPage.clearStorage();

        ExtentTestListener.logStep("Collector  Order 1st  Flow Completed Successfully");
    }
}