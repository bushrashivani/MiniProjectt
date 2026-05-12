package Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    SoftAssert softAssert;

    public WebDriver getDriver() {
        return driver.get();
    }

    @Parameters("browser")
    @BeforeClass
    public void setUp(String browser) {
        WebDriver localDriver;
        if (browser.equalsIgnoreCase("chrome")) {
            localDriver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            localDriver = new EdgeDriver();
        } else {
            throw new RuntimeException("Browser not supported");
        }
        localDriver.manage().window().maximize();
        localDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        localDriver.get("https://ishahomes.com");
        driver.set(localDriver);
        softAssert = new SoftAssert();

    }
    @AfterClass
    public void tearDown() {
        getDriver().quit();
    }
}