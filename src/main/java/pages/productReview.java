package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class productReview extends pagebase{
    public productReview(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//*[@id=\"AddProductReview_Title\"]")
    WebElement reviewTitleBox;
    @FindBy(xpath= "//*[@id=\"AddProductReview_ReviewText\"]")
    WebElement reviewTextBox;
    @FindBy(xpath = "//*[@id=\"addproductrating_5\"]")
    WebElement ratingRadioBtn;
    @FindBy(xpath = "//*[@id=\"add-review\"]")
    WebElement submitReviewBtn;
    @FindBy(xpath= "//*[@id=\"bar-notification\"]/div/p")
    public WebElement successReviewMsg;

    public void AddProductReview(String review, String reviewsMsg) {
        SetText(reviewTitleBox, review);
        SetText(reviewTextBox, reviewsMsg);
        ClickButn(ratingRadioBtn);
        ClickButn(submitReviewBtn);
    }
    public boolean IsSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(successReviewMsg)).isDisplayed();
    }

    public String GetSuccessMessageText() {
        return successReviewMsg.getText().trim();
    }





}
