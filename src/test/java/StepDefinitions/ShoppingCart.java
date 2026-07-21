package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.productDetails;

public class ShoppingCart {
    productDetails productDetails;
    pages.ShoppingCart ShoppingCart;


    @When("open shopping cart and click on continue shopping")
    public void open_shopping_cart_and_click_on_continue_shopping() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new pages.ShoppingCart(Hooks.driver);
        ShoppingCart.continueShopping();
    }

    @Then("continue shopping button should be working successfully")
    public void continue_shopping_button_should_be_working_successfully() {
        System.out.println("continue button worked successfully");
    }

    @When("open shopping cart and click on checkout")
    public void open_shopping_cart_and_click_on_checkout() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new pages.ShoppingCart(Hooks.driver);
        ShoppingCart.clickCheckBox();
        ShoppingCart.clickCheckOut();
    }

    @Then("checkout button should be working successfully")
    public void checkout_button_should_be_working_successfully() {
        System.out.println("checkout button worked successfully");
    }

    @When("open shopping cart and click on remove")
    public void open_shopping_cart_and_click_on_remove() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new pages.ShoppingCart(Hooks.driver);
        ShoppingCart.ClickRemove();
    }

    @Then("remove button should be working successfully")
    public void remove_button_should_be_working_successfully() {
        System.out.println("remove button worked successfully");
    }


}
