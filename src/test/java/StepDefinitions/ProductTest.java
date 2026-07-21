package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.productDetails;

public class ProductTest {

    productDetails productDetails;


    @When("click on product details and add product to cart")
    public void click_on_product_details_and_add_product_to_cart() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.AddProductToCart();
    }

    @Then("product should add to cart successfully")
    public void product_should_add_to_cart_successfully() {
        System.out.println("product added to cart successfully");
    }
    @When("click on product details and add product to wishlist")
    public void click_on_product_details_and_add_product_to_wishlist() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.wishListPage();
    }

    @Then("product should add to wishlist successfully")
    public void product_should_add_to_wishlist_successfully() {
        System.out.println("product added to wishlist successfully");
    }

}
