package pages;

import java.time.Duration;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminDashboardPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(AdminDashboardPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//label[normalize-space()='Courses']")
    private WebElement coursesList;
    
    @FindBy(id = "courseType")
    private WebElement courseTypeDropdown;
    
    @FindBy(id = "categoryDropdown")
    private WebElement categoryDropdown;

    @FindBy(id = "trainerDropdown")
    private WebElement trainerDropdown;

    @FindBy(id = "titleInput")
    private WebElement titleInput;

    @FindBy(id = "hideEnrollmentCheckbox")
    private WebElement hideEnrollmentCheckbox;

    @FindBy(id = "nextStepBtn")
    private WebElement nextStepButton;
  
    public AdminDashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        logger.debug("AdminDashboardPage initialized");
    }
    
    public void openCourses() {
        logger.info("Opening Courses list");
        wait.until(ExpectedConditions.elementToBeClickable(coursesList)).click();
        logger.debug("Courses list opened successfully");
    }

    public void selectGeneralLiveCourse() {
        logger.info("Selecting General Live Course");
        new Select(courseTypeDropdown).selectByVisibleText("General - Live");
        logger.debug("General Live Course selected");
    }

    public void selectCategory(String category) {
        logger.info("Selecting category: {}", category);
        new Select(categoryDropdown).selectByVisibleText(category);
        logger.debug("Category '{}' selected", category);
    }

    public void selectTrainer(String trainer) {
        logger.info("Selecting trainer: {}", trainer);
        new Select(trainerDropdown).selectByVisibleText(trainer);
        logger.debug("Trainer '{}' selected", trainer);
    }

    public void enterTitle(String title) {
        logger.info("Entering course title: {}", title);
        titleInput.sendKeys(title);
        logger.debug("Course title entered");
    }

    public void hideEnrollmentButtonRandomly() {
        if (new Random().nextBoolean()) {
            logger.info("Randomly hiding enrollment button");
            hideEnrollmentCheckbox.click();
            logger.debug("Enrollment button hidden");
        } else {
            logger.info("Randomly keeping enrollment button visible");
        }
    }

    public void clickNext() {
        logger.info("Clicking Next button");
        nextStepButton.click();
        logger.debug("Next button clicked");
    }
}