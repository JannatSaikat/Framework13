import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Base {

   static WebDriver driver;

    void openBrowser(String url){
        driver = new ChromeDriver();
        driver.get(url);
    }

    void moveMouseOver(WebElement element){
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }


    void waitForLink(WebElement element){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    void closeBrowser(){
        driver.quit();
    }
}
