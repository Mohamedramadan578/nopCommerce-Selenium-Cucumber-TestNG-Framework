package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCart extends pagebase{
    public ShoppingCart(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//*[@id=\"shopping-cart-form\"]/div[1]/table/tbody/tr/td[7]/button")
    WebElement removeBox;
    @FindBy(xpath = "//*[@id=\"shopping-cart-form\"]/div[2]/div[1]/button[2]")
    WebElement contShoppingBtn;
    @FindBy(xpath = "//*[@id=\"termsofservice\"]")
    WebElement checkBoxBtn;
    @FindBy(xpath = "//*[@id=\"checkout\"]")
    WebElement checkOutBtn;


    public void ClickRemove(){
        ClickButn(removeBox);
    }
    public void continueShopping(){
        ClickButn(contShoppingBtn);
    }
    public void clickCheckBox (){
        ClickButn(checkBoxBtn);
    }
    public void clickCheckOut(){
        ClickButn(checkOutBtn);
    }






}
