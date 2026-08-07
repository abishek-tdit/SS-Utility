package com.AndroidTest.DCollectorNotificationValidationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CCollectorBoardValidationPage extends BaseClassMobile {

    public void collectorBoard() {

        try {

            ExtentTestListener.logStep("========== Collector Board ==========");

            // Scroll to Collector Board
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().descriptionContains(\"Collector Board\"))"));


            // Click Collector Board
            WebElement collectorBoard = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Collector Board\")")));
            collectorBoard.click();

            ExtentTestListener.logStep("Collector Board clicked successfully.");

            Thread.sleep(3000);


            // Click Calendar
            WebElement calendar = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(1)")));

            calendar.click();

            ExtentTestListener.logStep("Calendar opened.");

            Thread.sleep(2000);

            // Today's date
            String today = String.valueOf(java.time.LocalDate.now().getDayOfMonth());

            // Find all date cells
            List<WebElement> dates = driver.findElements(
                    AppiumBy.xpath("//android.view.View[@content-desc]"));

            boolean clicked = false;

            for (WebElement d : dates) {

                String desc = d.getAttribute("content-desc");

                if (desc != null) {

                    String firstValue = desc.trim().split("\\s+")[0];

                    if (firstValue.equals(today)) {

                        d.click();

                        ExtentTestListener.logStep("Clicked Today's Date : " + today);

                        clicked = true;
                        break;
                    }
                }
            }

            if (!clicked) {
                throw new RuntimeException("Today's date not found.");
            }
            Thread.sleep(2000);

            validateOrders();
            driver.navigate().back();

            ExtentTestListener.logStep("Navigated back successfully.");
            Thread.sleep(2000);

        }
        catch (Exception e)
        {

            ExtentTestListener.logStep("Collector Board validation failed.");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    // Validate all orders while scrolling
    private void validateOrders() {

        try {

            ExtentTestListener.logStep("\n========== ORDER LIST ==========\n");

            Set<String> orders = new LinkedHashSet<>();

            int sameScreen = 0;

            while (sameScreen < 3) {

                List<WebElement> elements = driver.findElements(
                        AppiumBy.xpath("//android.view.View[@content-desc]"));

                int before = orders.size();

                for (WebElement element : elements) {

                    String text = element.getAttribute("content-desc");

                    if (text == null || text.trim().isEmpty()) {
                        continue;
                    }

                    text = text.trim();

                    // Keep ONLY actual orders
                    if (text.contains("AB-RO-")) {
                        orders.add(text);
                    }
                }

                if (orders.size() == before) {
                    sameScreen++;
                }
                else {
                    sameScreen = 0;
                }

                scrollDown1();

                Thread.sleep(1500);
            }

            ExtentTestListener.logStep("========== VALIDATED ORDERS ==========\n");

            int i = 1;

            for (String order : orders) {

                ExtentTestListener.logStep(i + ". " + order);
                i++;
            }

            ExtentTestListener.logStep("\nTotal Orders : " + orders.size());

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }


    // Scroll Down
    private void scrollDown1() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;

        int startY = (int) (size.height * 0.80);

        int endY = (int) (size.height * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX,
                        startY ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(new Pause(finger, Duration.ofMillis(300)));

        swipe.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(900),
                        PointerInput.Origin.viewport(),
                        startX,
                        endY ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));


    }
}