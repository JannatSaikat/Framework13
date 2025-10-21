import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Dropdown {

    @Test
    public void dropdownTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        Select categorySelect = new Select(driver.findElement(By.id("gh-cat")));
        categorySelect.selectByVisibleText("Computers/Tablets & Networking");

        driver.findElement(By.id("gh-ac")).sendKeys("laptop");
        driver.findElement(By.id("gh-btn")).click();

    }
}