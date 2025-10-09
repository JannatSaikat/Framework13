import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends Base{

    CartPage cart;

    @BeforeMethod
    void setup(){
        openBrowser("https://cart.ebay.com/");
        cart = PageFactory.initElements(driver, CartPage.class);
    }

    @AfterMethod
    void cleanup(){
        closeBrowser();
    }


    @Test(priority = 0)
    void validateCartText(){
        String expected = "You don't have any items in your cart.";
        Assert.assertEquals(cart.cartText() , expected);
    }

    @Test(priority = 3)
    void test1(){
        Assert.assertTrue(true);
    }

    @Test(priority = 1)
    void test2(){
        if(true) {
            throw new SkipException("skipping this because of this"); }
    }

    @Test(priority = 4, groups = {"ss", "cart"})
    void test3(){


    }

    @Test(priority = 2, enabled = false)
    void test4(){
        Assert.assertTrue(true);
    }

}
