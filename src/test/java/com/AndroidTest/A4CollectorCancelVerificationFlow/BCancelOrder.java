package com.AndroidTest.A4CollectorCancelVerificationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.COrderDataDoorPickup;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BCancelOrder extends BaseClassMobile {

    // CONSTANTS
    private static final int PAGE_WAIT_SECONDS = 30;
    private static final int ELEMENT_WAIT_SECONDS = 10;
    private static final int SCROLL_ATTEMPTS = 6;

    // MAIN METHOD
    public void verifyCancelOrder() throws Exception {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(PAGE_WAIT_SECONDS));
        try {
            // STEP 1: CLICK CANCEL REQUEST
            WebElement cancelRequest = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Cancel Request\")"
                            )));

            cancelRequest.click();

            System.out.println("Cancel Request clicked successfully");

            ExtentTestListener.logStep("Cancel Request clicked successfully");

            // STEP 2: CLICK APPROVED TAB
            WebElement approvedButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Approved")));

            approvedButton.click();

            System.out.println("Approved clicked successfully");

            ExtentTestListener.logStep("Approved clicked successfully");

            // STEP 3: GET SAVED ORDER NUMBER
            String orderNumber =

                    COrderDataDoorPickup.orderNumberDoorPickup;
            if (orderNumber == null ||
                    orderNumber.trim().isEmpty()) {

                throw new Exception(
                        "Saved Door Pickup Order Number is empty or null");
            }
            orderNumber = orderNumber.trim();
            System.out.println();
            System.out.println("==============================================");
            System.out.println("SAVED CANCEL ORDER DATA");
            System.out.println("==============================================");
            System.out.println(
                    "Order Number : " + orderNumber);
            System.out.println("==============================================");

            // STEP 4: FIND ORDER CARD
            WebElement orderCard = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\""
                                            + orderNumber
                                            + "\")")));

            System.out.println("Order card found : " + orderNumber);

            // STEP 5: GET ORDER CARD BOUNDS
            Rectangle cardRect = orderCard.getRect();
            int cardX = cardRect.getX();
            int cardY = cardRect.getY();
            int cardWidth = cardRect.getWidth();
            int cardHeight = cardRect.getHeight();

            System.out.println("Order Card X      : " + cardX);
            System.out.println("Order Card Y      : " + cardY);
            System.out.println("Order Card Width  : " + cardWidth);
            System.out.println("Order Card Height : " + cardHeight);

            // STEP 6: TRY TO CLICK GREEN ARROW
            boolean arrowClicked = false;
            try {
                List<WebElement> children =
                        orderCard.findElements(
                                AppiumBy.xpath(".//*"));

                System.out.println("Elements inside order card : " + children.size());

                for (WebElement element : children) {
                    try {
                        if (!element.isDisplayed()) {
                            continue;
                        }
                        Rectangle rect = element.getRect();
                        int centerX = rect.getX() + (rect.getWidth() / 2);
                        int centerY = rect.getY() + (rect.getHeight() / 2);
                        boolean isRightSide =
                                centerX > cardX + (cardWidth * 0.75);
                        boolean isTopArea =
                                centerY < cardY + 150;
                        boolean reasonableSize =
                                rect.getWidth() >= 30
                                        && rect.getWidth() <= 130
                                        && rect.getHeight() >= 30
                                        && rect.getHeight() <= 130;
                        if (isRightSide
                                && isTopArea
                                && reasonableSize) {
                            try {
                                element.click();
                                System.out.println("Green arrow clicked successfully");
                                ExtentTestListener.logStep("Green arrow clicked for order : "
                                                + orderNumber);
                                arrowClicked = true;
                                break;
                            }
                            catch (Exception e)
                            {
                                System.out.println("Normal arrow click failed");
                            }
                        }
                    }
                    catch (Exception ignored) {
                    }
                }
            }
            catch (Exception e)
            {
                System.out.println("Could not locate arrow as child element");
            }

            // STEP 7: COORDINATE FALLBACK
            if (!arrowClicked) {
                int arrowX = cardX + cardWidth - 98;
                int arrowY = cardY + 73;
                System.out.println("Using coordinate fallback");
                System.out.println("Calculated Arrow X : " + arrowX);
                System.out.println("Calculated Arrow Y : " + arrowY);
                PointerInput finger =
                        new PointerInput(
                                PointerInput.Kind.TOUCH,
                                "finger");
                Sequence clickSequence = new Sequence(finger, 1);
                clickSequence.addAction(finger.createPointerMove(
                                Duration.ZERO,
                                PointerInput.Origin.viewport(),
                                arrowX,
                                arrowY));
                clickSequence.addAction(finger.createPointerDown(
                                PointerInput.MouseButton.LEFT.asArg()));
                clickSequence.addAction(finger.createPointerUp(
                                PointerInput.MouseButton.LEFT.asArg()));
                driver.perform(Collections.singletonList(clickSequence));

                System.out.println("Green arrow coordinate tap performed at : "
                                + arrowX + ", " + arrowY );

                ExtentTestListener.logStep("Green arrow coordinate tap performed for order : "
                                + orderNumber);
            }

            // STEP 8: WAIT FOR ORDER DETAILS PAGE
            System.out.println();
            System.out.println(
                    "Waiting for Order Details page...");
            wait.until(
                    ExpectedConditions.or(
                            ExpectedConditions.presenceOfElementLocated(
                                    AppiumBy.accessibilityId("Order Details")),

                            ExpectedConditions.presenceOfElementLocated(
                                    AppiumBy.accessibilityId("Request Information")),

                            ExpectedConditions.presenceOfElementLocated(
                                    By.xpath("//*[contains(@content-desc,'Request Information') " +
                                                    "or contains(@text,'Request Information')]"))));

            System.out.println("Order Details page opened successfully");

            ExtentTestListener.logStep("Order Details page opened successfully");

            // STEP 9: VERIFY REQUEST INFORMATION
            System.out.println();
            System.out.println("Verifying Request Information...");

            verifyElement(
                    AppiumBy.xpath(
                            "//*[contains(@content-desc,'Request Information') " +
                                    "or contains(@text,'Request Information')]"),
                    "Request Information");

            // STEP 10: VERIFY SCHEDULED DATE
            String expectedScheduledDate =
                    LocalDate.now().format(
                            DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            System.out.println();
            System.out.println("Verifying Scheduled Date...");

            System.out.println("Expected Scheduled Date : "
                            + expectedScheduledDate);

            verifyScheduledDate(
                    expectedScheduledDate);

            // STEP 11: FINAL VERIFICATION RESULT
            System.out.println();
            System.out.println("==============================================");
            System.out.println("CANCEL ORDER VERIFICATION COMPLETED");
            System.out.println("==============================================");
            System.out.println("Order Number       : " + orderNumber);
            System.out.println("Request Information: VERIFIED");
            System.out.println("Scheduled Date     : " + expectedScheduledDate);
            System.out.println("==============================================");

            ExtentTestListener.logStep("Cancel Order Verification Completed Successfully");

            // STEP 12: NAVIGATE BACK
            wait.until(ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.xpath(
                                    "//*[contains(@content-desc,'Request Information') " +
                                            "or contains(@text,'Request Information')]")));
            // First back
            driver.navigate().back();
            ExtentTestListener.logStep("Navigated back from Order Details");

            // Second back
            driver.navigate().back();
            ExtentTestListener.logStep("Navigated back again successfully");

            ExtentTestListener.logStep(
                    "Navigated back from Order Details");
        }
        catch (Exception e)
        {
            e.printStackTrace();

            System.out.println();
            System.out.println("==============================================");
            System.out.println("CANCEL ORDER VERIFICATION FAILED");
            System.out.println("==============================================");

            System.out.println("Error : " + e.getMessage());

            ExtentTestListener.logStep("Cancel Order Verification Failed : " + e.getMessage());

            Assert.fail(
                    "Cancel Order Verification Failed : "
                            + e.getMessage());
        }
    }

    // METHOD: VERIFY NORMAL ELEMENT
    private void verifyElement(
            By locator,
            String description) {

        WebDriverWait elementWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(ELEMENT_WAIT_SECONDS));
        try {
            WebElement element =
                    elementWait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    locator));
            Assert.assertTrue(
                    element.isDisplayed(),
                    description + " is not displayed");

            System.out.println("Verified : " + description);

            ExtentTestListener.logStep("Verified : " + description);
        }
        catch (Exception e)
        {
            System.out.println("FAILED : " + description);

            throw new AssertionError(
                    "Verification failed : " + description, e);
        }
    }

    // METHOD: VERIFY SCHEDULED DATE
    private void verifyScheduledDate(
            String expectedDate) {
        // DYNAMIC DATE FORMATS
        LocalDate today = LocalDate.now();

        String dateFormat1 = today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String dateFormat2 = today.format(DateTimeFormatter.ofPattern("d, EEEE, MMMM d, yyyy"));
        String dateFormat3 = today.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"));
        String dateFormat4 = today.format(DateTimeFormatter.ofPattern("MMMM d, yyyy"));
        String dateFormat5 = today.format(DateTimeFormatter.ofPattern("d MMMM yyyy"));
        String dateFormat6 = today.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
        String dateFormat7 = today.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));



        // EXACT DATE SEARCH
        String dateXpath = "//*[normalize-space(@content-desc)='" + expectedDate
                        + "' " + "or normalize-space(@text)='" + expectedDate + "']";

        By dateLocator = By.xpath(dateXpath);

        System.out.println("Scheduled Date XPath : " + dateXpath);
        System.out.println("Dynamic Date Formats:");
        System.out.println("Format 1 : " + dateFormat1);
        System.out.println("Format 2 : " + dateFormat2);
        System.out.println("Format 3 : " + dateFormat3);
        System.out.println("Format 4 : " + dateFormat4);
        System.out.println("Format 5 : " + dateFormat5);
        System.out.println("Format 6 : " + dateFormat6);
        System.out.println("Format 7 : " + dateFormat7);

        WebDriverWait dateWait = new WebDriverWait(
                        driver,
                        Duration.ofSeconds(3));

        // FIRST ATTEMPT - CURRENT SCREEN
        try {
            WebElement dateElement = dateWait.until(
                            ExpectedConditions.visibilityOfElementLocated(dateLocator));

            if (dateElement.isDisplayed()) {
                System.out.println("Verified : Scheduled Date : " + expectedDate);

                ExtentTestListener.logStep("Verified : Scheduled Date : " + expectedDate);
                return;
            }
        }
        catch (Exception e)
        {
            System.out.println("Scheduled Date not visible on current screen.");
            System.out.println("Starting scroll search...");
        }

        // SECOND ATTEMPT - SCROLL DOWN
        for (int attempt = 1;
             attempt <= SCROLL_ATTEMPTS;
             attempt++) {
            try {
                System.out.println("Searching Scheduled Date - Scroll Attempt : " + attempt);

                // CHECK BEFORE SCROLL
                List<WebElement> elements = driver.findElements(dateLocator);

                for (WebElement element : elements) {
                    try {
                        if (element.isDisplayed()) {
                            System.out.println("Scheduled Date found after scroll attempt : "
                                            + attempt);
                            System.out.println("Verified : Scheduled Date : "
                                            + expectedDate);

                            ExtentTestListener.logStep("Verified : Scheduled Date : "
                                            + expectedDate);
                            return;
                        }
                    }
                    catch (Exception ignored) {
                    }
                }

                // SCROLL DOWN
                Map<String, Object> scrollParams = new HashMap<>();

                scrollParams.put("left", 50);
                scrollParams.put("top", 250);
                scrollParams.put("width", 620);
                scrollParams.put("height", 1200);
                scrollParams.put("direction", "down");
                scrollParams.put("percent", 0.70);

                driver.executeScript("mobile: scrollGesture", scrollParams);

                System.out.println("Scrolled down successfully.");
            }
            catch (Exception e)
            {
                System.out.println("Scroll attempt failed : " + attempt);
            }
        }

        // THIRD ATTEMPT - SEARCH DYNAMIC DATE FORMATS
        System.out.println("Exact date not found.");
        System.out.println("Checking alternate date formats...");

        //dynamic date
        String[] possibleDateFormats = {
                expectedDate,
                dateFormat1,
                dateFormat2,
                dateFormat3,
                dateFormat4,
                dateFormat5,
                dateFormat6,
                dateFormat7 };
        for (String possibleDate : possibleDateFormats) {
            try {
                By alternateLocator = By.xpath(
                                "//*[contains(@content-desc,'"
                                        + possibleDate + "') " + "or contains(@text,'"
                                        + possibleDate + "')]");
                List<WebElement> elements = driver.findElements(alternateLocator);

                for (WebElement element :
                        elements) {
                    try {
                        if (element.isDisplayed()) {
                            System.out.println("Scheduled Date found using alternate format : "
                                            + possibleDate);
                            System.out.println("Actual element content-desc : " + element.getAttribute(
                                            "content-desc"));
                            System.out.println("Actual element text : "
                                            + element.getText());
                            ExtentTestListener.logStep("Verified Scheduled Date : "
                                    + possibleDate);
                            return;
                        }
                    }
                    catch (Exception ignored) {
                    }
                }
            }
            catch (Exception ignored) {
            }
        }

        // DATE VERIFICATION FAILED
        System.out.println();
        System.out.println(
                "FAILED : Scheduled Date : "
                        + expectedDate);
        try {
            System.out.println("Printing visible date-related elements...");

            List<WebElement> allElements =
                    driver.findElements(
                            By.xpath("//*[@content-desc or @text]"));
            for (WebElement element :
                    allElements) {
                try {
                    if (!element.isDisplayed()) {
                        continue;
                    }
                    String contentDesc = element.getAttribute("content-desc");
                    String text = element.getText();

                    if ((contentDesc != null
                            && !contentDesc.trim().isEmpty()) || (text != null
                                    && !text.trim().isEmpty())) {

                        System.out.println("content-desc = " + contentDesc + " | text = " + text);
                    }
                }
                catch (Exception ignored) {
                }
            }
        }
        catch (Exception ignored) {
        }
        throw new AssertionError(
                "Verification failed : Scheduled Date : " + expectedDate);
    }
}