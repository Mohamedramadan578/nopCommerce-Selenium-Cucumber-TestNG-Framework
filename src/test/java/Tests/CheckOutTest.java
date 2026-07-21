package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckOutTest extends testBase{

    HomePage HomePage;
    HeaderSection HeaderSection;
    loginPage loginPage;
    productDetails productDetails;
    ShoppingCart ShoppingCart;
    CheckOutPage CheckOutPage;
@Test
    public void testCheckOut() throws InterruptedException {
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new ShoppingCart(driver);
        ShoppingCart.clickCheckBox();
        ShoppingCart.clickCheckOut();
        CheckOutPage =new CheckOutPage(driver);
        CheckOutPage.updateFirstName("ahmed");
        CheckOutPage.updateLastName("mostafa");
        CheckOutPage.updateEmail("ahmedmostafa@gmail.com");
        CheckOutPage.updateCompany("magic");
        CheckOutPage.selectCountryJS("Egypt");
        CheckOutPage.selectState("Cairo");
        CheckOutPage.updatecity("october");
        CheckOutPage.AddAddress("october");
        CheckOutPage.AddZip("12563");
        CheckOutPage.AddPhone("01029855455");
        CheckOutPage.clickContinue();
        CheckOutPage.clickShippingMethodCont();
        CheckOutPage.clickPaymentMethodCont();
        CheckOutPage.clickPaymentInfoCont();
        CheckOutPage.clickConfirm();
        Assert.assertTrue(CheckOutPage.IsSuccessMessageDisplayed(), "Success message should be displayed");
        Assert.assertEquals(CheckOutPage.GetSuccessMessageText(), "Your order has been successfully processed!");
        CheckOutPage.clickLastContinueBtn();




    }

}
