package com.AndroidTest.ICollectionCenterDirectDeliveryOrderFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class BDirectQuantityOrdersPage extends BaseClassMobile {

    // Direct Quantity Orders Menu
    By directQuantityOrders = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionContains(\"Direct Quantity Orders\")"
    );

    // All Orders
    By allOrders = By.xpath(
            "//android.view.View[contains(@content-desc,'Delivery:')]"
    );

    // Proceed To Complete
    By proceedToComplete = AppiumBy.accessibilityId("Proceed to complete");

    // Proceed Order
    By proceedOrder = AppiumBy.accessibilityId("Proceed Order");

    // Aluminium KG
    By aluminiumKg = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(2)"
    );

    // Click Direct Quantity Orders
    public void clickDirectQuantityOrders() {

        try {

            System.out.println("Clicking Direct Quantity Orders...");

            WebElement orderMenu = wait.until(
                    ExpectedConditions.elementToBeClickable(directQuantityOrders)
            );

            orderMenu.click();

            System.out.println("Direct Quantity Orders Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed to Click Direct Quantity Orders : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Click First (Most Recent) Order
    public void clickRecentOrder() {

        try {

            System.out.println("Finding Recent Order...");

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(allOrders));

            List<WebElement> orders = driver.findElements(allOrders);

            if (orders.isEmpty()) {
                throw new RuntimeException("No Orders Found");
            }

            // First order = Most Recent
            WebElement recentOrder = orders.get(0);

            String orderName = recentOrder.getAttribute("content-desc");

            System.out.println("Recent Order Selected : " + orderName);

            recentOrder.click();

            System.out.println("Recent Order Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed to Click Recent Order : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Click Proceed To Complete
    public void clickProceedToComplete() {

        try {

            System.out.println("Clicking Proceed To Complete...");

            WebElement proceedBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(proceedToComplete)
            );

            proceedBtn.click();

            System.out.println("Proceed To Complete Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed To Click Proceed To Complete : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Click Proceed Order
    public void clickProceedOrder() {

        try {

            System.out.println("Clicking Proceed Order...");

            WebElement proceedOrderBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(proceedOrder)
            );

            proceedOrderBtn.click();

            System.out.println("Proceed Order Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed To Click Proceed Order : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Enter Aluminium KG
    public void enterAluminiumKg(String kgValue) {

        try {

            System.out.println("Entering Aluminium KG : " + kgValue);

            WebElement aluminiumField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(aluminiumKg)
            );

            aluminiumField.click();
            aluminiumField.clear();
            aluminiumField.sendKeys(kgValue);

            System.out.println("Aluminium KG Entered Successfully");

            // Hide Keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                System.out.println("Keyboard not visible");
            }

        } catch (Exception e) {

            System.out.println("Failed To Enter Aluminium KG : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}