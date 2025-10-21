import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class WebElements {

    @Test
    public void webElementsTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        WebElement searchBox = driver.findElement(By.id("gh-ac"));
        searchBox.sendKeys("phone");

        driver.findElement(By.id("gh-btn")).click();

        List<WebElement> productTitles = driver.findElements(By.cssSelector(".s-item__title"));
        System.out.println("Number of products: " + productTitles.size());
        for (WebElement title : productTitles) {
            System.out.println("Title: " + title.getText());
        }
    }
}