import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/alerts");

        driver.findElement(By.id("alertButton")).click();

        org.openqa.selenium.Alert simpleAlert = driver.switchTo().alert();
        System.out.println("Alert Text: " + simpleAlert.getText());
        simpleAlert.accept();

    }
}