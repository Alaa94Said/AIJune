package pages;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CourseDescriptionPage extends BasePage {
	
    private static final Logger logger = LogManager.getLogger(CourseDescriptionPage.class);
    private WebDriver driver;
    private WebDriverWait wait; 

    @FindBy(xpath = "//textarea[@placeholder='Course Short Description']")
    private WebElement shortDescriptionInput;

    @FindBy(css = "div[class='controls hide-in-vertical-tabs'] button[class='next btn pink-btn pull-right ng-binding ng-scope']")
    private WebElement nextStepButton;

    public CourseDescriptionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        logger.debug("CourseDescriptionPage initialized");
    }

    public void enterShortDescription(String description) {
        logger.info("Entering short description: {}", description);
        wait.until(ExpectedConditions.visibilityOf(shortDescriptionInput)).sendKeys(description);
        logger.debug("Short description entered");
    }

    public void clickNext() {
        logger.info("Clicking Next button on Course Description page");
        
        try {
            // Scroll into view first
            logger.debug("Scrolling to Next button");
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", nextStepButton);

            // Wait until clickable
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(nextStepButton));

            // Click normally
            nextStepButton.click();
            logger.info("Next clicked successfully");

        } catch (ElementClickInterceptedException e) {
            // If click is blocked by overlay, fallback to JS click
            logger.warn("Normal click intercepted, using JavaScript click instead");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextStepButton);
            logger.info("Next clicked using JavaScript");
        }
    }
}