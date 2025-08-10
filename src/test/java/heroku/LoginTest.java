package heroku;

import ai.AI;
import helper.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static helper.Browser.*;

public class LoginTest {

    /**
     * open chrome
     * navigate to https://the-internet.herokuapp.com/login
     * fill username and password
     * click submit button
     * verify login successfully
     */

    @Test
    void successfullyWithValidCredential() {
        launchBrowser("chrome");
        visit("https://the-internet.herokuapp.com/login");

        AI.fill("UserName Text Box", "tomsmith");
        AI.fill("Password Text Box", "SuperSecretPassword!");

        AI.click("Login Button");
        Assert.assertTrue(getText(By.id("flash")).contains("You logged into a secure area!"));

        quit();
    }

    @Test
    void successfullyWithValidCredentialWithPOM() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/login"); // Replace with actual URL

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("tomsmith", "SuperSecretPassword!");

        driver.quit();
    }
}
