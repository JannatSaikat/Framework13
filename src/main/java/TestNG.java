import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");
    }

    @Test
    public void testSearch() {

        System.out.println("Test 1: Searching");
    }

    @Test
    public void testDropdown() {

        System.out.println("Test 2: Dropdown");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}