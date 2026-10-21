package com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;

import utilities.AEnglishDirectRequestorData;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class DDirectRequestorStatusPage extends BaseClassMobile {

    public void verifyDirectRequestorStatusTabs() {

        try {

            // ============================================================
            // GET GENERATED MOBILE NUMBER
            // ============================================================

            String generatedMobileNumber =
                    AEnglishDirectRequestorData.getGeneratedMobileNumber();

            if (generatedMobileNumber == null ||
                    generatedMobileNumber.trim().isEmpty()) {

                throw new RuntimeException(
                        "Generated mobile number is NULL or EMPTY. " +
                                "Make sure it is saved during registration."
                );
            }

            System.out.println("==========================================");
            System.out.println(
                    "Mobile Number For Verification : "
                            + generatedMobileNumber
            );
            System.out.println("==========================================");

            ExtentTestListener.logStep(
                    "Mobile number used for verification: "
                            + generatedMobileNumber
            );


            // ============================================================
            // SCROLL TO DIRECT REQUESTOR STATUS
            // ============================================================

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(" +
                                    "new UiSelector().description(\"Direct Requestor Status\")" +
                                    ")"
                    )
            );

            ExtentTestListener.logStep(
                    "Scrolled to Direct Requestor Status"
            );


            // ============================================================
            // CLICK DIRECT REQUESTOR STATUS
            // ============================================================

            WebElement directRequestorStatus = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId(
                                    "Direct Requestor Status"
                            )
                    )
            );

            directRequestorStatus.click();

            ExtentTestListener.logStep(
                    "Direct Requestor Status clicked"
            );


            // ============================================================
            // CLICK APPROVED TAB
            // ============================================================

            WebElement approvedTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector()" +
                                            ".descriptionContains(\"Approved\")"
                            )
                    )
            );

            approvedTab.click();

            ExtentTestListener.logStep(
                    "Approved Tab clicked");


            // ============================================================
            // WAIT FOR APPROVED USER LIST
            // ============================================================

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector()" +
                                            ".descriptionContains(\"User ID:\")"
                            )
                    )
            );


            // ============================================================
            // FIND APPROVED USER USING GENERATED MOBILE NUMBER
            // ============================================================

            WebElement approvedUser = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector()" +
                                            ".descriptionContains(\""
                                            + generatedMobileNumber +
                                            "\")"
                            )
                    )
            );


            // ============================================================
            // VERIFY APPROVED USER CARD
            // ============================================================

            Assert.assertTrue(
                    approvedUser.isDisplayed(),
                    "Approved user with mobile number "
                            + generatedMobileNumber
                            + " is not displayed"
            );

            ExtentTestListener.logStep(
                    "Approved user found using generated mobile number: "
                            + generatedMobileNumber
            );


            // ============================================================
            // GET COMPLETE CONTENT DESCRIPTION
            // ============================================================

            String approvedUserContentDesc =
                    approvedUser.getAttribute("contentDescription");

            System.out.println("==========================================");
            System.out.println("APPROVED USER DETAILS");
            System.out.println("==========================================");
            System.out.println(approvedUserContentDesc);
            System.out.println("==========================================");


            // ============================================================
            // VERIFY NAME
            // ============================================================

            Assert.assertNotNull(
                    approvedUserContentDesc,
                    "Approved user content description is NULL"
            );

            Assert.assertFalse(
                    approvedUserContentDesc.trim().isEmpty(),
                    "Approved user content description is EMPTY"
            );

            String[] userDetails =
                    approvedUserContentDesc.split("\\r?\\n");


            // ============================================================
            // VERIFY NAME
            // ============================================================

            Assert.assertTrue(
                    userDetails.length >= 1,
                    "User name is not available in approved user card"
            );

            String approvedUserName =
                    userDetails[0].trim();

            Assert.assertFalse(
                    approvedUserName.isEmpty(),
                    "Approved user name is empty"
            );

            System.out.println(
                    "Approved User Name : "
                            + approvedUserName
            );

            ExtentTestListener.logStep(
                    "Approved user name verified: "
                            + approvedUserName
            );


            // ============================================================
            // VERIFY USER ID
            // ============================================================

            Assert.assertTrue(
                    approvedUserContentDesc.contains("User ID:"),
                    "User ID is not displayed for approved user"
            );

            String approvedUserId = "";

            for (String detail : userDetails) {

                if (detail.trim().startsWith("User ID:")) {

                    approvedUserId =
                            detail.replace("User ID:", "")
                                    .trim();

                    break;
                }
            }

            Assert.assertFalse(
                    approvedUserId.isEmpty(),
                    "Approved user ID is empty"
            );

            System.out.println(
                    "Approved User ID : "
                            + approvedUserId
            );

            ExtentTestListener.logStep(
                    "Approved user ID verified: "
                            + approvedUserId
            );


            // ============================================================
            // VERIFY GENERATED MOBILE NUMBER
            // ============================================================

            Assert.assertTrue(
                    approvedUserContentDesc.contains(
                            generatedMobileNumber
                    ),
                    "Generated mobile number "
                            + generatedMobileNumber
                            + " is not displayed"
            );

            ExtentTestListener.logStep(
                    "Approved user mobile number verified: "
                            + generatedMobileNumber
            );


            // ============================================================
            // FINAL VERIFICATION
            // ============================================================

            System.out.println("==========================================");
            System.out.println("APPROVED USER VERIFICATION SUCCESSFUL");
            System.out.println("==========================================");
            System.out.println(
                    "Name       : " + approvedUserName
            );
            System.out.println(
                    "User ID    : " + approvedUserId
            );
            System.out.println(
                    "Mobile No  : " + generatedMobileNumber
            );
            System.out.println("==========================================");

            ExtentTestListener.logStep(
                    "Approved user verified successfully: "
                            + approvedUserName
                            + " | User ID: "
                            + approvedUserId
                            + " | Mobile: "
                            + generatedMobileNumber
            );


            // ============================================================
            // NAVIGATE BACK
            // ============================================================

            Thread.sleep(2000);
            driver.navigate().back();

            ExtentTestListener.logStep(
                    "Navigated back successfully"
            );

        }
        catch (Exception e) {

            ExtentTestListener.logStep(
                    "Failed to verify Direct Requestor Status tabs: "
                            + e.getMessage()
            );

            e.printStackTrace();

            Assert.fail(
                    "Direct Requestor Status verification failed: "
                            + e.getMessage()
            );
        }
    }
}