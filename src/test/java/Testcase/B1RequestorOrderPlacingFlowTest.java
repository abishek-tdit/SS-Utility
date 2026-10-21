package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.B1RequestorOrderPlacingFlow.*;
import org.testng.annotations.Test;

public class B1RequestorOrderPlacingFlowTest extends BaseClassMobile {

    @Test(priority = 5)
    public void smartSortOrderFlow() throws Exception {

        //=========================================================
        // Launch SmartSort App
        //=========================================================
        driver.activateApp("com.abqaiq.smartsort");
        ExtentTestListener.logStep("Smart Sort App Launched Successfully");
        Thread.sleep(5000);

        // Location
        ALocationPage locationPage = new ALocationPage(driver);
        locationPage.selectLocation();

        // DOORSTEP PICKUP
        BDoorPickupPage pickupPage = new BDoorPickupPage(driver);
        pickupPage.selectDoorstepPickupFlow();

        // ADDRESS
//        CAddressPage addressPage = new CAddressPage(driver);
//        addressPage.updateAddressFromSavedAddress();

        // SLOT + PICKUP INSTRUCTIONS + CONFIRM ORDER + OK
        DSlotPage slotPage = new DSlotPage();
        slotPage.selectMaterialCategory();
        slotPage.clickFirstAvailableSlot();
        slotPage.clickConfirmOrder();
        slotPage.clickOKPopup();

        // Save Order Number
        Thread.sleep(5000);
        ESaveOrderNumberForReschedule saveOrder = new ESaveOrderNumberForReschedule(driver);
        saveOrder.saveRecentlyPlacedOrderNumber();

        ExtentTestListener.logStep("Smart Sort Flow Completed");
    }
}