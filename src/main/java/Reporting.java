import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Reporting {

    @Test
    public void reportingTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        Reporter.log("Opened eBay homepage");

        Reporter.log("Performed search");

        driver.quit();
    }
}