import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest extends Base{


    HomePage home;

    @BeforeMethod
    void setup(){
        openBrowser("https://ebay.com");
        home = PageFactory.initElements(driver, HomePage.class);
    }

    @AfterMethod
    void cleanEnvironment(){
        closeBrowser();
    }

    @Test
    void validateSearch(){
        String searchTerm = "Skin Care";
        home.searchEbay(searchTerm);
        Assert.assertEquals(driver.getTitle(), searchTerm +  " for sale | eBay");
    }

    @Test
    void validateHeadphones(){
        home.goToHeadphones();
        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Headphones"));
    }


}
