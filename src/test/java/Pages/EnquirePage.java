package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class EnquirePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locator
    private By enquireSection = By.id("enquire");

    // Constructor
    public EnquirePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Navigate back to home page
    public void goToHomePage() {
        driver.navigate().to("https://ishahomes.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    // Get Enquire section element (visible)
    public WebElement getEnquireSection() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enquireSection));
    }

    // Scroll Enquire section into view with smooth behavior
    public void scrollToEnquireSection() {
        WebElement section = getEnquireSection();
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);

        // Explicit wait until the section is actually in viewport
        wait.until(ExpectedConditions.visibilityOf(section));

        // Small pause to allow scroll animation/rendering
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Check if Enquire section is displayed after scroll
    public boolean isEnquireSectionDisplayed() {
        scrollToEnquireSection();
        return getEnquireSection().isDisplayed();
    }
}

