package Utils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import java.io.File;
public class ScreenShotUtils {
    public static void captureScreenshot(WebDriver driver, String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            // Define screenshot directory relative to project root
            String dirPath = System.getProperty("user.dir") + "/screenshots";
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs(); // create directory if missing
            }

            // Save screenshot file
            String shot = dirPath + File.separator + fileName + ".png";
            FileUtils.copyFile(src, new File(shot));
            System.out.println("Screenshot captured: " + fileName);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}
