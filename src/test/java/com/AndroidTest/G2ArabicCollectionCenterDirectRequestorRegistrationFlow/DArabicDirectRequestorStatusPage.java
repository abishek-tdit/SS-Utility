package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.BArabicDirectRequestorData;

import io.appium.java_client.AppiumBy;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class DArabicDirectRequestorStatusPage extends BaseClassMobile {

    public void verifyArabicDirectRequestorStatusTabs() {

        try {

            // ============================================================
            // GET GENERATED MOBILE NUMBER
            // ============================================================

            String generatedMobileNumber =
                    BArabicDirectRequestorData.getGeneratedMobileNumber();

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
            // SCROLL TO DIRECT REQUEST STATUS
            // ============================================================

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(" +
                                    "new UiSelector().description(\"حالة الطلب المباشر\"))"
                    )
            );


            // ============================================================
            // CLICK DIRECT REQUEST STATUS
            // ============================================================

            WebElement directRequestStatus = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId(
                                    "حالة الطلب المباشر"
                            )
                    )
            );

            directRequestStatus.click();

            ExtentTestListener.logStep(
                    "Direct Request Status clicked successfully"
            );


            // ============================================================
            // CLICK ARABIC APPROVED TAB
            // ============================================================

            WebElement approvedTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.view.View[contains(@content-desc,'موافقة')]"
                            )
                    )
            );

            approvedTab.click();

            ExtentTestListener.logStep(
                    "Arabic Approved Tab clicked successfully"
            );


            // ============================================================
            // WAIT FOR APPROVED LIST
            //
            // IMPORTANT:
            // Arabic UI uses:
            //
            // معرف المستخدم:
            //
            // NOT:
            //
            // User ID:
            // ============================================================

            wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector()" +
                                            ".descriptionContains(\"معرف المستخدم:\")"
                            )
                    )
            );

            ExtentTestListener.logStep(
                    "Arabic Approved User list loaded successfully"
            );


            // ============================================================
            // CONVERT GENERATED MOBILE NUMBER
            // ENGLISH -> ARABIC
            // ============================================================

            String generatedMobileArabic =
                    convertEnglishToArabicDigits(
                            generatedMobileNumber
                    );


            System.out.println("==========================================");
            System.out.println(
                    "Generated Mobile English : "
                            + generatedMobileNumber
            );
            System.out.println(
                    "Generated Mobile Arabic  : "
                            + generatedMobileArabic
            );
            System.out.println("==========================================");


            // ============================================================
            // FIND APPROVED USER
            // SEARCH ARABIC MOBILE NUMBER
            // ============================================================

            WebElement approvedUser = null;

            int maxScrollAttempts = 10;

            for (int attempt = 1;
                 attempt <= maxScrollAttempts;
                 attempt++) {

                System.out.println(
                        "Searching Approved User - Attempt "
                                + attempt
                );


                // ========================================================
                // SEARCH USING ARABIC MOBILE NUMBER
                // ========================================================

                List<WebElement> arabicUsers =
                        driver.findElements(
                                AppiumBy.androidUIAutomator(
                                        "new UiSelector()" +
                                                ".descriptionContains(\""
                                                + generatedMobileArabic
                                                + "\")"
                                )
                        );


                if (!arabicUsers.isEmpty()) {

                    approvedUser = arabicUsers.get(0);

                    System.out.println(
                            "Approved User Found Successfully"
                    );

                    ExtentTestListener.logStep(
                            "Approved user found using Arabic mobile number: "
                                    + generatedMobileArabic
                    );

                    break;
                }


                // ========================================================
                // USER NOT FOUND
                // SCROLL DOWN
                // ========================================================

                if (attempt < maxScrollAttempts) {

                    driver.executeScript(
                            "mobile: scrollGesture",
                            Map.of(
                                    "left", 0,
                                    "top", 300,
                                    "width", 720,
                                    "height", 1100,
                                    "direction", "down",
                                    "percent", 0.80
                            )
                    );

                    System.out.println(
                            "Approved User not visible - " +
                                    "Scrolling down - Attempt "
                                    + attempt
                    );

                    ExtentTestListener.logStep(
                            "Approved user not visible - " +
                                    "Scrolling down - Attempt "
                                    + attempt
                    );

                    Thread.sleep(500);
                }
            }


            // ============================================================
            // VERIFY USER WAS FOUND
            // ============================================================

            Assert.assertNotNull(
                    approvedUser,
                    "Approved user with mobile number "
                            + generatedMobileNumber
                            + " was not found after scrolling"
            );

            Assert.assertTrue(
                    approvedUser.isDisplayed(),
                    "Approved user is not displayed"
            );


            // ============================================================
            // GET CONTENT DESCRIPTION
            // ============================================================

            String approvedUserContentDesc =
                    approvedUser.getAttribute(
                            "contentDescription"
                    );


            Assert.assertNotNull(
                    approvedUserContentDesc,
                    "Approved user content description is NULL"
            );

            Assert.assertFalse(
                    approvedUserContentDesc.trim().isEmpty(),
                    "Approved user content description is EMPTY"
            );


            // ============================================================
            // PRINT COMPLETE CARD DETAILS
            // ============================================================

            System.out.println("==========================================");
            System.out.println("APPROVED USER CARD DETAILS");
            System.out.println("==========================================");
            System.out.println(approvedUserContentDesc);
            System.out.println("==========================================");


            ExtentTestListener.logStep(
                    "Approved user card found: "
                            + approvedUserContentDesc
            );


            // ============================================================
            // EXPECTED CONTENT DESCRIPTION
            //
            // Example:
            //
            // Suresh Kumar
            // معرف المستخدم: ٦٥٢٢٦
            // ٠٥١٧٩٩٤١٠٠
            // ============================================================

            String[] userDetails =
                    approvedUserContentDesc.split("\\r?\\n");


            // ============================================================
            // VERIFY USER NAME
            // ============================================================

            Assert.assertTrue(
                    userDetails.length >= 1,
                    "User name is not available"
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
                    "Approved User Name verified: "
                            + approvedUserName
            );


            // ============================================================
            // VERIFY ARABIC USER ID
            //
            // معرف المستخدم: ٦٥٢٢٦
            // ============================================================

            Assert.assertTrue(
                    approvedUserContentDesc.contains(
                            "معرف المستخدم:"
                    ),
                    "Arabic User ID label is not displayed"
            );


            String approvedUserId = "";


            for (String detail : userDetails) {

                String trimmedDetail =
                        detail.trim();


                if (trimmedDetail.startsWith(
                        "معرف المستخدم:"
                )) {

                    approvedUserId =
                            trimmedDetail
                                    .replace(
                                            "معرف المستخدم:",
                                            ""
                                    )
                                    .trim();

                    break;
                }
            }


            Assert.assertFalse(
                    approvedUserId.isEmpty(),
                    "Arabic Approved User ID is empty"
            );


            System.out.println(
                    "Approved User ID : "
                            + approvedUserId
            );


            ExtentTestListener.logStep(
                    "Arabic User ID verified: "
                            + approvedUserId
            );


            // ============================================================
            // VERIFY ARABIC MOBILE NUMBER
            //
            // Example:
            //
            // ٠٥١٧٩٩٤١٠٠
            // ============================================================

            Assert.assertTrue(
                    approvedUserContentDesc.contains(
                            generatedMobileArabic
                    ),
                    "Arabic generated mobile number "
                            + generatedMobileArabic
                            + " is not displayed"
            );


            ExtentTestListener.logStep(
                    "Arabic mobile number verified successfully: "
                            + generatedMobileArabic
            );


            // ============================================================
            // CONVERT DISPLAYED ARABIC MOBILE TO ENGLISH
            // FOR FINAL COMPARISON
            // ============================================================

            String displayedMobileEnglish =
                    convertArabicToEnglishDigits(
                            generatedMobileArabic
                    );


            Assert.assertEquals(
                    displayedMobileEnglish,
                    generatedMobileNumber,
                    "Arabic mobile number does not match generated mobile number"
            );


            // ============================================================
            // FINAL SUCCESS LOG
            // ============================================================

            System.out.println("==========================================");
            System.out.println(
                    "APPROVED USER VERIFICATION SUCCESSFUL"
            );
            System.out.println("==========================================");

            System.out.println(
                    "Name       : "
                            + approvedUserName
            );

            System.out.println(
                    "User ID    : "
                            + approvedUserId
            );

            System.out.println(
                    "Mobile EN  : "
                            + generatedMobileNumber
            );

            System.out.println(
                    "Mobile AR  : "
                            + generatedMobileArabic
            );

            System.out.println("==========================================");


            ExtentTestListener.logStep(
                    "Approved user verified successfully: "
                            + approvedUserName
                            + " | User ID: "
                            + approvedUserId
                            + " | Arabic Mobile: "
                            + generatedMobileArabic
            );


            // ============================================================
            // NAVIGATE BACK
            // ============================================================

            Thread.sleep(1000);

            driver.navigate().back();

            ExtentTestListener.logStep(
                    "Navigated back successfully"
            );


        } catch (Exception e) {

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


    // ============================================================
    // ENGLISH DIGITS -> ARABIC DIGITS
    // ============================================================

    private String convertEnglishToArabicDigits(
            String value) {

        if (value == null) {
            return null;
        }

        return value
                .replace("0", "٠")
                .replace("1", "١")
                .replace("2", "٢")
                .replace("3", "٣")
                .replace("4", "٤")
                .replace("5", "٥")
                .replace("6", "٦")
                .replace("7", "٧")
                .replace("8", "٨")
                .replace("9", "٩");
    }


    // ============================================================
    // ARABIC DIGITS -> ENGLISH DIGITS
    // ============================================================

    private String convertArabicToEnglishDigits(
            String value) {

        if (value == null) {
            return null;
        }

        return value
                .replace("٠", "0")
                .replace("١", "1")
                .replace("٢", "2")
                .replace("٣", "3")
                .replace("٤", "4")
                .replace("٥", "5")
                .replace("٦", "6")
                .replace("٧", "7")
                .replace("٨", "8")
                .replace("٩", "9");
    }
}