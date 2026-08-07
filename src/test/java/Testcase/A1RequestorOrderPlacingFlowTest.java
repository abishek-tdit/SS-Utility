package Testcase;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import com.AndroidTest.A1RequestorOrderPlacingFlow.*;
import org.testng.annotations.Test;

public class A1RequestorOrderPlacingFlowTest extends BaseClassMobile {

    @Test(priority = 1)
    public void smartSortOrderFlow() throws Exception {

        //=========================================================
        // Launch SmartSort App
        //=========================================================
        driver.activateApp("com.abqaiq.smartsort");
        ExtentTestListener.logStep("Smart Sort App Launched Successfully");
        Thread.sleep(5000);

        // Login
        ALoginPage loginPage = new ALoginPage(driver);
        loginPage.login(
                "0500000055",
                "Admin@194"
        );

        // Location
        BLocationPage locationPage = new BLocationPage(driver);
        locationPage.selectLocation();

        // Door Pickup
        CDoorPickupPage pickupPage = new CDoorPickupPage(driver);
        pickupPage.selectPickup();

        // Slot
        DSlotPage slotPage = new DSlotPage(driver);
        slotPage.selectSlot();

        // Save Order Number
        ESaveOrderNumberForCancel saveOrder = new ESaveOrderNumberForCancel(driver);
        saveOrder.saveRecentlyPlacedOrderNumber();

        ExtentTestListener.logStep("Smart Sort Flow Completed");
    }
}