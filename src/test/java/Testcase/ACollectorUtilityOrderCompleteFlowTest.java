package Testcase;

import Base.BaseClassMobile;
import com.AndroidTest.ACollectorUtilityOrderCompleteFlow.*;
import org.testng.annotations.Test;

public class ACollectorUtilityOrderCompleteFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void collectorUtilityOrderCompleteFlow() throws Exception {

        //Charelsi Collector : 0578907890

        //Login:
        ALoginPage loginPage = new ALoginPage();
        loginPage.login("0578907890",
                        "Admin@194");

        //Open Request - Order
        BRequestOrderROPage1 requestOrderPage = new BRequestOrderROPage1();
        requestOrderPage.openLatestRequestOrder();

        //Navigation Flow
        CNavigationPage navigationPage = new CNavigationPage();
        navigationPage.completeNavigation();

        //Pickup Verification
        DPickupOTPVerificationPage pickupVerificationPage = new DPickupOTPVerificationPage();
        pickupVerificationPage.verifyPickup();

        //Order Completion
        ERequestOrderROPage2 orderCompletionPage = new ERequestOrderROPage2();
        orderCompletionPage.completeOrder();

        //Material Image
        FUploadPackedMaterialsImagePage imageUploadPage = new FUploadPackedMaterialsImagePage();
        imageUploadPage.uploadImage();

        //Assign - Order
        GDeliveryOrderAssignToCollectionCenterPage deliveryOrderPage = new GDeliveryOrderAssignToCollectionCenterPage(driver);
        deliveryOrderPage.openRequestOrdersAndRODO();

        //Logout
        HLogoutPage logoutPage = new HLogoutPage(driver);
        logoutPage.clearStorage();

        System.out.println("Collector Utility Order Complete Flow Completed Successfully");
    }
}