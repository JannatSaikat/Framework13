import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsExample {

    @Test
    public void actionsTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");

        Actions actions = new Actions(driver);

        WebElement fashionLink = driver.findElement(By.linkText("Fashion"));
        actions.moveToElement(fashionLink).perform();

        WebElement logo = driver.findElement(By.id("gh-logo"));
        actions.contextClick(logo).perform();

        driver.findElement(By.id("gh-ac")).sendKeys("book");
        driver.findElement(By.id("gh-btn")).click();

        WebElement title = driver.findElement(By.cssSelector(".s-item__title"));
        actions.doubleClick(title).perform();

        WebElement source = driver.findElement(By.cssSelector(".s-item__image-img"));
        WebElement target = driver.findElement(By.id("gh-logo"));
        actions.dragAndDrop(source, target).perform();

    }
}