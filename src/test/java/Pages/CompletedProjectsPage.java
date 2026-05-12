package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.*;

public class CompletedProjectsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By completedProjectsLink = By.cssSelector("a[href*='completed-projects']");
    private By projectTitles = By.xpath("//*[@id='module_properties']//h2[contains(@class,'item-title')]/a");

    // ConstructorV
    public CompletedProjectsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Navigate to Completed Projects page
    public void openCompletedProjects() {
        WebElement completedProjects = wait.until
                (ExpectedConditions.elementToBeClickable(completedProjectsLink));
        completedProjects.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
    }

    // Get first project element
    public WebElement getFirstProject() {
        return wait.until
                (ExpectedConditions.visibilityOfElementLocated(projectTitles));
    }

    // Scroll to first project
    public void scrollToFirstProject() {
        WebElement firstProject = getFirstProject();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProject);
    }

    // Get all project names
    public Set<String> getAllProjects() {
        List<WebElement> projects = driver.findElements(projectTitles);
        Set<String> uniqueProjects = new LinkedHashSet<>();
        for (WebElement project : projects) {
            String name = project.getText().trim();
            if (!name.isEmpty()) uniqueProjects.add(name);
        }
        return uniqueProjects;
    }
}
