package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.productDetails;
import pages.productReview;

public class ProductReview {
    productDetails productDetails;
    productReview productReview;


    @When("opened product review and entered{string}{string}")
    public void opened_product_review_and_entered_laptop(String review,String reviewMsg) {
        productDetails=new productDetails(Hooks.driver);
        productDetails.ClickProductBtn();
        productDetails.openReviewPage();
        productReview=new productReview(Hooks.driver);
        productReview.AddProductReview(review,reviewMsg);
    }

    @Then("sucess message should be displayed and review is added successfully")
    public void sucess_message_should_be_displayed_and_review_is_added_successfully() {
        Assert.assertTrue(productReview.IsSuccessMessageDisplayed(), "Success message should be displayed");
        Assert.assertEquals(productReview.GetSuccessMessageText(), "Product review is successfully added.");
    }
}
