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

public class LoginPage extends BasePage {
	
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    
    @FindBy(id = "UserUsername")
    private WebElement emailInput;

    @FindBy(id = "UserPassword")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        logger.debug("LoginPage initialized");
    }

    /**
     * Login by filling in their Email and password,
     * then clicking the "Login" button.
     *
     * @param email The Email of the user.
     * @param password  The Password of the user.
     */
    
    public void login(String email, String password) {
        logger.info("Attempting login with email: {}", email);
        
        logger.debug("Entering email");
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
        
        logger.debug("Entering password");
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
        
        logger.debug("Clicking login button");
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        
        logger.info("Login button clicked");
    }
}