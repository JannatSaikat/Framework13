import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.ArrayList;
import java.util.List;

public class ForLoop {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.ebay.com");

        driver.manage().window().maximize();

        List<String> footerDetails = new ArrayList<>();

        WebElement footer = driver.findElement(By.id("glbfooter"));

        List<WebElement> footerElements = footer.findElements(By.xpath(".//*"));

        for (WebElement element : footerElements) {
            String tagName = element.getTagName();
            String text = element.getText().trim();
            String href = element.getAttribute("href") != null ? element.getAttribute("href") : "No href attribute";

            if (!text.isEmpty()) {

                footerDetails.add("Tag: " + tagName + ", Text: " + text + ", Link: " + href);
            }
        }
    }
}