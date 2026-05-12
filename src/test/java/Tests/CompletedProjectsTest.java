package Tests;

import Base.BaseTest;
import Pages.CompletedProjectsPage;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;

import java.util.Set;

public class CompletedProjectsTest extends BaseTest {
    @Test(priority = 0)
    public void verifyCompletedProjects() {
        SoftAssert softAssert = new SoftAssert();
        try {
            CompletedProjectsPage completedPage = new CompletedProjectsPage(getDriver());

            // Navigate and scroll
            completedPage.openCompletedProjects();
            completedPage.scrollToFirstProject();

            // Collect projects
            Set<String> uniqueProjects = completedPage.getAllProjects();
            int actualCount = uniqueProjects.size();

            // Read expected count from Excel
            int expectedCount = Integer.parseInt(
                    ExcelUtils.readData("TestData", "CompletedProjects", "ExpectedCount")
            );

            System.out.println("Expected Projects: " + expectedCount);
            System.out.println("Actual Projects: " + actualCount);
            System.out.println("First 5 Projects:");
            uniqueProjects.stream().limit(5).forEach(System.out::println);

            // Assertion
            softAssert.assertEquals(actualCount, expectedCount, "Completed projects count mismatch!");

            // Screenshot
            ScreenShotUtils.captureScreenshot(getDriver(), "CompletedProjects");

            // Excel logging
            ExcelUtils.writeResult(
                    "CompletedProjectsTest",
                    "PASS",
                    "Expected count: " + expectedCount,
                    "Actual count: " + actualCount
            );

        } catch (Exception e) {
            ScreenShotUtils.captureScreenshot(getDriver(), "CompletedProjects_Fail");
            ExcelUtils.writeResult(
                    "CompletedProjectsTest",
                    "FAIL",
                    "Expected count from Excel",
                    "Exception occurred: " + e.getMessage()
            );
            softAssert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
