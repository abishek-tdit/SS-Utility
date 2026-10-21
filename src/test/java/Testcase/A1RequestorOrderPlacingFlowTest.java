package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.A1RequestorOrderPlacingFlow.*;
import org.testng.annotations.Test;

public class A1RequestorOrderPlacingFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void smartSortOrderFlow() throws Exception {

        // =========================================================
        // LAUNCH SMART SORT APP
        // =========================================================
        driver.activateApp("com.abqaiq.smartsort");
        ExtentTestListener.logStep("Smart Sort App Launched Successfully");

//        //LOGIN
//        ALoginPage loginPage = new ALoginPage(driver);
//        loginPage.login("0500000555",
//                        "Admin@194");

        // SELECT LOCATION
        BLocationPage locationPage = new BLocationPage(driver);
        locationPage.selectLocation();

        // DOORSTEP PICKUP
        CDoorPickupPage pickupPage = new CDoorPickupPage(driver);
        pickupPage.selectDoorstepPickupFlow();

//        // ADDRESS
//        DAddressPage addressPage =new DAddressPage(driver);
//        addressPage.updateAddressFromSavedAddress();

        // SLOT + PICKUP INSTRUCTIONS + CONFIRM ORDER + OK
        ESlotPage slotPage = new ESlotPage();
        slotPage.selectMaterialCategory();
        slotPage.clickFirstAvailableSlot();
        slotPage.clickConfirmOrder();
        slotPage.clickOKPopup();

        // SAVE ORDER NUMBER
        FSaveOrderNumberForCancel saveOrder = new FSaveOrderNumberForCancel(driver);
        saveOrder.saveRecentlyPlacedOrderNumber();

        ExtentTestListener.logStep("Smart Sort Order Placing Flow Completed Successfully");
    }
}