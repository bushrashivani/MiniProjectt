package Tests;

import Base.BaseTest;
import Pages.EnquirePage;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class EnquirePageTest extends BaseTest {

    @Test(priority=2)
    public void verifyEnquireSectionPass() {
        SoftAssert softAssert = new SoftAssert();
        try {
            EnquirePage enquirePage = new EnquirePage(getDriver());
            enquirePage.goToHomePage();
            enquirePage.scrollToEnquireSection();

            boolean isDisplayed = enquirePage.isEnquireSectionDisplayed();
            System.out.println("Enquire section displayed: " + isDisplayed);

            // PASS assertion
            softAssert.assertTrue(isDisplayed, "Enquire section should be visible!");

            ScreenShotUtils.captureScreenshot(getDriver(), "EnquirePage_Pass");
            ExcelUtils.writeResult("EnquirePageTest", "PASS",
                    "Enquire section should be displayed successfully",
                    "Enquire section displayed: " + isDisplayed);

        } catch (Exception e) {
            softAssert.fail("Unexpected exception: " + e.getMessage());
        }
        softAssert.assertAll(); // finalize assertions
    }

    @Test(priority=3, dependsOnMethods = "verifyEnquireSectionPass")
    public void verifyEnquireSectionFail() {
        SoftAssert softAssert = new SoftAssert();
        EnquirePage enquirePage = new EnquirePage(getDriver());
        enquirePage.goToHomePage();
        enquirePage.scrollToEnquireSection();

        boolean isDisplayed = enquirePage.isEnquireSectionDisplayed();
        System.out.println("Forced failure - Enquire section displayed: " + isDisplayed);

        // Force FAIL deliberately (wrong expected result)
        softAssert.assertEquals(isDisplayed, false, "Deliberate failure: section should NOT be visible!");

        ScreenShotUtils.captureScreenshot(getDriver(), "EnquirePage_Fail");
        ExcelUtils.writeResult("EnquirePageTest", "FAIL",
                "Deliberate failure case",
                "Enquire section displayed: " + isDisplayed);

        softAssert.assertAll(); // this will fail the test
    }

    @Test(priority=4, dependsOnMethods = "verifyEnquireSectionFail")
    public void verifyEnquireSectionSkipped() {
        SoftAssert softAssert = new SoftAssert();
        System.out.println("Skipping test deliberately...");

        // Add assertion but do NOT finalize
        softAssert.assertTrue(false, "This assertion will never be finalized");

        ScreenShotUtils.captureScreenshot(getDriver(), "EnquirePage_Skipped");
        ExcelUtils.writeResult("EnquirePageTest", "SKIP",
                "Deliberate skip case",
                "Skipped execution for demo");

        // Throw SkipException to mark as skipped
        throw new SkipException("Skipping Enquire section test deliberately");
    }
}
