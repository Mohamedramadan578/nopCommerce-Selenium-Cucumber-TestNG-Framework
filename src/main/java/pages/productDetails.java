package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class productDetails extends pagebase{
    public productDetails(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "strong.current-item")
     WebElement productNameBreadCrumb;
    @FindBy(xpath = "//input[@class='button-2 email-a-friend-button']")
     WebElement emailFriendBtn;
    @FindBy(xpath = "//*[@id=\"product-details-form\"]/article/div[1]/div[2]/div[3]/div[3]/a")
     WebElement addReviewLink;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/div[3]/div[2]/button[3]")
     WebElement addToWishListBtn;
    @FindBy(xpath = "/html/body/div[6]/header/div[1]/div[2]/div[1]/ul/li[3]/a")
     WebElement wishListLink;
    @FindBy(xpath = "//div[@class='compare-products']//input[@class='button-2 add-to-compare-list-button']")
    WebElement addToCompareBtn;
    @FindBy(xpath = "//a[contains(text(),'product comparison')]")
     WebElement addToCompareLink;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/div[3]/div[2]/button[1]")
    WebElement addToCartBtn;
    @FindBy(xpath = "//*[@id=\"topcartlink\"]/a")
     WebElement shoppingCartLink;
    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")
    WebElement ProductBtn;


    public void openSendEmail() {
        ClickButn(emailFriendBtn);
    }

    public void openReviewPage() {
        ClickButn(addReviewLink);
    }
public void openWishList(){
    ClickButn(wishListLink);


}
    public void wishListPage() {
       ClickButn(addToWishListBtn);
        ClickButn(wishListLink);

    }
    public void AddToCompare() {
       ClickButn(addToCompareBtn);
    }

    public void GoToComparePage() {
        ClickButn(addToCompareLink);
    }

    public void AddProductToCart() {
        ClickButn(addToCartBtn);

    }

    public void GoToShoppingCartPage() {
        ClickButn(shoppingCartLink);

    }

public void ClickProductBtn(){

        ClickButn(ProductBtn);

}















}
