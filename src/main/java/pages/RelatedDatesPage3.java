package pages;

import java.time.LocalDateTime;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.CourseUtilities;



public class RelatedDatesPage3 {

    private WebDriver driver;
    private WebDriverWait wait;
    private CourseUtilities dateTimeUtils;

    private By registrationStartDate = By.xpath("//label[text()='Registration Starting Dates:']/following-sibling::div");
    private By registrationEndDate = By.xpath("//label[text()='Registration Ending Dates:']/following-sibling::div");
    private By courseStartDate = By.xpath("//label[text()='Course Starting Date:']/following-sibling::div");
    private By courseEndDate = By.xpath("//label[text()='Course Ending Date:']/following-sibling::div");
    private By createButton = By.id("btn_submit");
    private By successMsg = By.xpath(
            "//div[contains(@class,'message') and contains(text(),'successfully created')]");
    
    public RelatedDatesPage3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.dateTimeUtils = new CourseUtilities(driver);
    }

    public void setCourseDates(LocalDateTime start, LocalDateTime end) {
        selectDateTime(courseStartDate, start);
        selectDateTime(courseEndDate, end);
    }

    public void setRegistrationDates(LocalDateTime start, LocalDateTime end) {
        selectDateTime(registrationStartDate, start);
        selectDateTime(registrationEndDate, end);
    }

    public void clickCreate() {
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(createButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }
    
    public void verifyCourseCreatedSuccessfully() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
    }
    
    /**
     * Uses the utility class to select date and time
     */
    private void selectDateTime(By fieldLocator, LocalDateTime dateTime) {
        dateTimeUtils.selectDateTime(fieldLocator, dateTime);
    }
}