import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.util.Set;

public class TabHandling{

    @Test
    public void tabHandlingTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        WebElement helpLink = driver.findElement(By.linkText("Help & Contact"));
        new Actions(driver).keyDown(Keys.CONTROL).click(helpLink).keyUp(Keys.CONTROL).perform();

        Set<String> handles = driver.getWindowHandles();
        String originalWindow = driver.getWindowHandle();

        for (String handle : handles) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        driver.close();
        driver.switchTo().window(originalWindow);

    }
}