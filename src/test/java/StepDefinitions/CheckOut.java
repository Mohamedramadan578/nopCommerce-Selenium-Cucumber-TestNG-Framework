package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CheckOutPage;
import pages.ShoppingCart;
import pages.productDetails;

public class CheckOut {
    productDetails productDetails;
    ShoppingCart ShoppingCart;
    CheckOutPage CheckOutPage;




    @When("opened shopping cart and click on checkout")
    public void opened_shopping_cart_and_click_on_checkout() {
        productDetails=new productDetails(Hooks.driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new ShoppingCart(Hooks.driver);
        ShoppingCart.clickCheckBox();
        ShoppingCart.clickCheckOut();
        CheckOutPage =new CheckOutPage(Hooks.driver);
    }

    @When("entered data {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
    public void entered_data(String fname, String lname, String mail, String company, String countary, String state, String city, String address, String zip, String phone) throws InterruptedException {
        CheckOutPage.updateFirstName(fname);
        CheckOutPage.updateLastName(lname);
        CheckOutPage.updateEmail(mail);
        CheckOutPage.updateCompany(company);
        CheckOutPage.selectCountryJS(countary);
        CheckOutPage.selectState(state);
        CheckOutPage.updatecity(city);
        CheckOutPage.AddAddress(address);
        CheckOutPage.AddZip(zip);
        CheckOutPage.AddPhone(phone);
    }

    @When("complete process continue and confirm")
    public void complete_process_continue_and_confirm() {
        CheckOutPage.clickContinue();
        CheckOutPage.clickShippingMethodCont();
        CheckOutPage.clickPaymentMethodCont();
        CheckOutPage.clickPaymentInfoCont();
        CheckOutPage.clickConfirm();
    }

    @Then("twe sucess messages should be displayed and last continue button appear")
    public void twe_sucess_messages_should_be_displayed_and_last_continue_button_appear() {
        Assert.assertTrue(CheckOutPage.IsSuccessMessageDisplayed(), "Success message should be displayed");
        Assert.assertEquals(CheckOutPage.GetSuccessMessageText(), "Your order has been successfully processed!");
        CheckOutPage.clickLastContinueBtn();
    }

}
