package heroku;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Model for the Login Page of The Internet Herokuapp.
 * This class encapsulates the elements and actions on the login page.
 */
public class LoginPage {

    private WebDriver driver;

    // WebElements for the login page
    // Using @FindBy annotations to locate elements by their attributes
    @FindBy(id = "username")
    private WebElement usernameInput; // Represents the username input field

    @FindBy(id = "password")
    private WebElement passwordInput; // Represents the password input field

    @FindBy(css = "button.radius")
    private WebElement loginButton;   // Represents the login button

    /**
     * Constructor for the LoginPage.
     * Initializes the WebDriver and the WebElements using PageFactory.
     * @param driver The WebDriver instance to be used for interacting with the browser.
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // This initializes all WebElements declared with @FindBy annotations.
        // It's a core part of the Page Object Model design pattern in Selenium.
        PageFactory.initElements(driver, this);
    }

    /**
     * Enters the specified username into the username input field.
     * @param username The username string to be entered.
     */
    public void enterUsername(String username) {
        usernameInput.sendKeys(username);
    }

    /**
     * Enters the specified password into the password input field.
     * @param password The password string to be entered.
     */
    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    /**
     * Clicks the login button.
     * This method would typically lead to a new page (e.g., SecureAreaPage)
     * or display an error message on the same page.
     */
    public void clickLogin() {
        loginButton.click();
    }

    /**
     * Performs a complete login action by entering username and password,
     * then clicking the login button.
     * @param username The username to use for login.
     * @param password The password to use for login.
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
