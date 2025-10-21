import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ArrayListValidation {
    private static ArrayList<String> ebayHeaderCategories = new ArrayList<>();

    private static void fetchEbayCategories() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.ebay.com");

        List<WebElement> categoryElements = driver.findElements(By.cssSelector("#gh-cat option"));

        for (WebElement element : categoryElements) {
            String category = element.getText().trim();
            if (!category.isEmpty() && !category.equals("All Categories")) {
                ebayHeaderCategories.add(category);
            }
        }
    }

    public static boolean isValidEbayCategory(String category) {
        if (category == null) {
            return false;
        }

        if (ebayHeaderCategories.isEmpty()) {
            fetchEbayCategories();
        }
        return ebayHeaderCategories.stream()
                .anyMatch(validCategory -> validCategory.equalsIgnoreCase(category));
    }

    public static void main(String[] args) {
        String[] testCategories = {"Electronics", "Books", "Fashion", "Cars", "Deals"};
        for (String category : testCategories) {
            isValidEbayCategory(category);
        }
    }
}