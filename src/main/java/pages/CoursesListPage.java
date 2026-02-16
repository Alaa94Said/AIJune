package pages;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoursesListPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(CoursesListPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[normalize-space()='Create Course']")
    private WebElement createCourseBTN;
    
    @FindBy(xpath = "//input[@placeholder='Title']")
    private WebElement searchInput;
  
    @FindBy(id = "url-field")
    private WebElement urlField;
    
    public CoursesListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        logger.debug("CoursesListPage initialized");
    }
    
    public void clickCreateCourse() {
        logger.info("Clicking Create Course button");
        wait.until(ExpectedConditions.elementToBeClickable(createCourseBTN)).click();
        logger.debug("Create Course button clicked");
    }
    
    public void searchForCourse(String courseTitle) {
        logger.info("Searching for course: {}", courseTitle);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for search input and enter course title
        wait.until(ExpectedConditions.visibilityOf(searchInput)).clear();
        searchInput.sendKeys(courseTitle);
        logger.debug("Course title entered in search field");
    }

    public void clickOnCourseTitle(String courseTitle) {
        logger.info("Clicking on course title: {}", courseTitle);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Dynamic XPath to find the course title cell containing the specific text
        String courseTitleXPath = "//td[@class='center assignment-title ng-binding' and contains(text(), '" + courseTitle + "')]";
        
        WebElement courseTitleElement = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath(courseTitleXPath))
        );
       
        // Click to open lectures modal
        courseTitleElement.click();
        logger.info("Clicked on course title, waiting for modal to appear");
        
        // Wait for modal to appear with URL field
        wait.until(ExpectedConditions.visibilityOf(urlField));
        logger.debug("Course modal opened successfully");
    }
}