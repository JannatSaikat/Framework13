import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Base{

    @FindBy(css = "[title='Search']")
    WebElement search;

    @FindBy(css = "#gh-search-btn")
    WebElement searchButton;

    @FindBy(css = "[data-currenttabindex='3']")
    WebElement electronics;

//    @FindBy(xpath = "//a[text()='Headphones']")
//    WebElement headphones;

    @FindBy(linkText = "Headphones")
    WebElement headphones;

//    @FindBy(xpath = "//xpath")
//    List<WebElement> links;

    void searchEbay( String term){
        search.sendKeys(term);
        searchButton.click();
    }

    void goToHeadphones(){
        moveMouseOver(electronics);
        waitForLink(headphones);
        headphones.click();
    }



}
