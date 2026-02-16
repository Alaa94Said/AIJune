package pages;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.CourseUtilities;

public class CourseCreationPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(CourseCreationPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    

    @FindBy(css = "button[class='btn btn-small btn-default ng-binding']" )
    private WebElement courseTypeGeneral;
    
    @FindBy(css = "button[class='btn btn-small btn-default ng-binding']" )
    private WebElement courseLive;

    @FindBy(id = "level")
    private WebElement categoryDropdown;
    
    @FindBy(id = "level19336")
    private WebElement mainCategory;
    
    @FindBy(id = "1934067")
    private WebElement trainerBCheckbox;

    @FindBy(id = "title")
    private WebElement titleInput;

    @FindBy(id = "rules_checkbox")
    private WebElement hideEnrollmentCheckbox;

    @FindBy(css = "div[class='controls hide-in-vertical-tabs'] button[class='next btn pink-btn pull-right ng-binding ng-scope']")
    private WebElement nextStepButton;

    public CourseCreationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void selectGeneralLiveCourse() {
        logger.info("Selecting General Live Course");
        
        // Wait for elements to be present before interacting
        wait.until(ExpectedConditions.presenceOfElementLocated(
            org.openqa.selenium.By.cssSelector("button[class='btn btn-small btn-default ng-binding']")
        ));
        
        CourseUtilities.safeClick(driver, courseTypeGeneral);
        CourseUtilities.safeClick(driver, courseLive);
        logger.info("General Live Course selected");
    }

    public void enterTitle(String title) {
        wait.until(ExpectedConditions.visibilityOf(titleInput));
        titleInput.sendKeys(title);
        logger.info("Title entered: {}", title);
    }
    
    public void selectCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(categoryDropdown));
        CourseUtilities.safeClick(driver, categoryDropdown);
        
        wait.until(ExpectedConditions.elementToBeClickable(mainCategory));
        CourseUtilities.safeClick(driver, mainCategory);
        logger.info("Category selected");
    }

    public void selectTrainer() {
        wait.until(ExpectedConditions.elementToBeClickable(trainerBCheckbox));
        CourseUtilities.scrollToElement(driver, trainerBCheckbox);
        CourseUtilities.safeClick(driver, trainerBCheckbox);
        logger.info("Trainer selected");
    }

    public void hideEnrollmentButton() {
        wait.until(ExpectedConditions.elementToBeClickable(hideEnrollmentCheckbox));
        CourseUtilities.scrollToElement(driver, hideEnrollmentCheckbox);
        CourseUtilities.safeClick(driver, hideEnrollmentCheckbox);
        logger.info("Enrollment button hidden");
    }

    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextStepButton));
        CourseUtilities.safeClick(driver, nextStepButton);
        logger.info("Next button clicked");
    }
}