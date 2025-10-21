import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class POM {

    @Test
    public void pomTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        EbayHomePage homePage = new EbayHomePage(driver);
        homePage.searchFor("camera");

        System.out.println("Page Title: " + driver.getTitle());

    }
}