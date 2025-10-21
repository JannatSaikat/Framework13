import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class iFrame {

    @Test
    public void iFrameTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        WebElement iframe = driver.findElement(By.cssSelector("iframe.gh-reco-iframe"));
        driver.switchTo().frame(iframe);

        String textInside = driver.findElement(By.tagName("body")).getText();
        System.out.println("Text inside iframe: " + textInside);

        driver.switchTo().defaultContent();

    }
}