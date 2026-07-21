package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WishList extends pagebase{


    public WishList(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//*[@id=\"wishlist-form\"]/div[1]/table/tbody/tr/td[8]/button")
    WebElement removeBox;
    @FindBy(xpath = "//*[@id=\"wishlist-form\"]/div[2]/button[2]")
    WebElement addToCartBtn;
    @FindBy(xpath = "//*[@id=\"addtocart-1011\"]")
    WebElement checkBox;

    public void RemoveItem() {
        ClickButn(removeBox);
    }
    public void addToCart(){
        ClickButn(addToCartBtn);
    }
    public void clickCheckBox(){
        ClickButn(checkBox);
    }


}
