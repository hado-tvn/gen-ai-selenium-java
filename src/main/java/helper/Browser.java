package helper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {
    private static WebDriver driver;
    public static void launchBrowser(String name){
        if (name.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }
    }
    public static WebDriver getDriver(){
        return driver;
    }
    public static String getPageSource(){
        return driver.getPageSource();
    }
    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
    public static void visit(String url){
        driver.get(url);
    }
    public static void quit(){
        driver.quit();
    }
    public static String getText(By locator){
        return getElement(locator).getText();
    }
}
