package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.productDetails;

public class WishList {
    productDetails productDetails;
    pages.WishList WishList;


    @When("opened wishilst and removed product")
    public void opened_wishilst_and_removed_product() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.openWishList();
        WishList=new pages.WishList(Hooks.driver);
        WishList.RemoveItem();
    }

    @Then("product should removed in wishlist successfully")
    public void product_should_removed_in_wishlist_successfully() {
      System.out.println("product removed successfully");
    }

    @When("opened wishilst and added product to cart")
    public void opened_wishilst_and_added_product_to_cart() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.openWishList();
        WishList=new pages.WishList(Hooks.driver);
        WishList.clickCheckBox();
        WishList.addToCart();
    }

    @Then("product should added to cart  successfully")
    public void product_should_added_to_cart_successfully() {
        System.out.println("product added to cart successfully");
    }



}
