package Tests;

import Base.BaseTest;
import Pages.ContactPage;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ContactPageTest extends BaseTest {
    @Test(priority=1)
    public void verifyContactPage() {
        SoftAssert softAssert = new SoftAssert();
        try {
            ContactPage contactPage = new ContactPage(getDriver());
            // Navigate to Contact Us
            contactPage.hoverOverMoreDropdown();
            contactPage.clickContactUs();
            System.out.println("Navigated to Contact Us page successfully");

            // Retrieve email
            String email = contactPage.getContactEmail();
            contactPage.scrollToInquiriesSection();
            System.out.println("Contact Email: " + email);

            // Assertion
            softAssert.assertTrue(email.contains("@"), "Invalid email found!");

            // Screenshot
            ScreenShotUtils.captureScreenshot(getDriver(), "ContactPage");

            // Excel logging
            ExcelUtils.writeResult(
                    "ContactPageTest",
                    "PASS",
                    "Mail should be retrieved successfully",
                    "Retrieved email: " + email
            );

        } catch (Exception e) {
            ScreenShotUtils.captureScreenshot(getDriver(), "ContactPage_Fail");
            ExcelUtils.writeResult(
                    "ContactPageTest",
                    "FAIL",
                    "Mail should be retrieved successfully",
                    "Exception occurred: " + e.getMessage()
            );
            softAssert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
