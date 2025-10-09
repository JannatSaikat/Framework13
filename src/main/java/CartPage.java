import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends Base{

    @FindBy(css = ".empty-cart div:nth-of-type(1) span span span")
    WebElement emptyCartText;

    String cartText(){
       String actualText = emptyCartText.getText();
       return actualText;
    }


}
