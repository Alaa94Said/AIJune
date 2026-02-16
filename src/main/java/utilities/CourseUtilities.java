package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class CourseUtilities {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final int TIMEOUT = 10;
    
    public CourseUtilities(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Simple safe click with scroll and wait
     */
    public static void safeClick(WebDriver driver, WebElement element) {
        try {
            // Scroll to element
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
            );
            
            // Wait and click
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            
        } catch (Exception e) {
            // Fallback to JavaScript click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
    
    /**
     * Just scroll to element
     */
    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});", element
        );
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Selects date and time from a date-time picker field
     * @param fieldLocator The locator for the date-time picker field
     * @param dateTime The date and time to select
     */
    public void selectDateTime(By fieldLocator, LocalDateTime dateTime) {
        WebElement container = wait.until(ExpectedConditions.elementToBeClickable(fieldLocator));
        container.click();
        sleep(300);

        openMonthView(container);
        sleep(300);

        selectDay(container, String.valueOf(dateTime.getDayOfMonth()));
        sleep(300);

        String hour = String.format("%02d:00", dateTime.getHour());
        selectHour(container, hour);
        sleep(200);

        int roundedMinute = roundMinute(dateTime.getMinute());
        String minute = String.format("%02d:%02d", dateTime.getHour(), roundedMinute);
        selectMinute(container, minute);
        sleep(200);
    }

    /**
     * Overloaded method that accepts WebElement directly
     * @param container The date-time picker container element
     * @param dateTime The date and time to select
     */
    public void selectDateTime(WebElement container, LocalDateTime dateTime) {
        container.click();
        sleep(300);

        openMonthView(container);
        sleep(300);

        selectDay(container, String.valueOf(dateTime.getDayOfMonth()));
        sleep(300);

        String hour = String.format("%02d:00", dateTime.getHour());
        selectHour(container, hour);
        sleep(200);

        int roundedMinute = roundMinute(dateTime.getMinute());
        String minute = String.format("%02d:%02d", dateTime.getHour(), roundedMinute);
        selectMinute(container, minute);
        sleep(200);
    }

    private void openMonthView(WebElement container) {
        try {
            container.findElement(By.xpath(".//th[@class='switch ng-binding']")).click();
        } catch (Exception ignored) {
            // Element might not exist or already in month view
        }
    }

    private void selectDay(WebElement container, String day) {
        List<WebElement> days = container.findElements(
                By.xpath(".//span[@ng-click='selectDate(day)' and normalize-space()='" + day + "']")
        );

        if (!days.isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(days.get(0))).click();
        }
    }

    private void selectHour(WebElement container, String hour) {
        WebElement element = container.findElement(
                By.xpath(".//span[normalize-space()='" + hour + "']")
        );
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void selectMinute(WebElement container, String time) {
        WebElement element = container.findElement(
                By.xpath(".//span[normalize-space()='" + time + "']")
        );
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private int roundMinute(int minute) {
        int remainder = minute % 5;
        return (remainder < 3) ? minute - remainder : minute + (5 - remainder);
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Static utility method for rounding minutes (can be used without instance)
     */
    public static int roundMinuteStatic(int minute) {
        int remainder = minute % 5;
        return (remainder < 3) ? minute - remainder : minute + (5 - remainder);
    }
}