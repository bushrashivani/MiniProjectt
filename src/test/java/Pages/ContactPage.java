package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ContactPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By moreDropdown = By.xpath("//li[@id='menu-item-24516']/a[contains(text(),'More')]");
    private By contactUsLink = By.xpath("//li[@id='menu-item-24517']/a[contains(text(),'Contact Us')]");
    private By mailElement = By.cssSelector("a[href^='mailto:']");
    private By inquiriesSection = By.cssSelector("div.elementor-element-62c17e57");

    // Constructor
    public ContactPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Hover over "More" dropdown
    public void hoverOverMoreDropdown() {
        WebElement more = wait.until(ExpectedConditions.elementToBeClickable(moreDropdown));
        Actions actions = new Actions(driver);
        actions.moveToElement(more).perform();
    }

    // Click Contact Us (with JS fallback)
    public void clickContactUs() {
        WebElement contactUs = wait.until(ExpectedConditions.visibilityOfElementLocated(contactUsLink));
        try {
            contactUs.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", contactUs);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
    }

    // Retrieve email
    public String getContactEmail() {
        WebElement mail = wait.until(ExpectedConditions.visibilityOfElementLocated(mailElement));
        return mail.getAttribute("href").replace("mailto:", "").trim();
    }

    // Scroll inquiries section into view
    public void scrollToInquiriesSection() {
        WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(inquiriesSection));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", section);
    }
}
