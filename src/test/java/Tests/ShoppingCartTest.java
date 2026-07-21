package Tests;

import org.testng.annotations.Test;
import pages.*;

public class ShoppingCartTest extends testBase{
    HomePage HomePage;
    HeaderSection HeaderSection;
    loginPage loginPage;
    productDetails productDetails;
    ShoppingCart ShoppingCart;
@Test
    public void testContinueShopping(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new ShoppingCart(driver);
        ShoppingCart.continueShopping();
    }
    @Test
    public void testCheckOut(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new ShoppingCart(driver);
        ShoppingCart.clickCheckBox();
        ShoppingCart.clickCheckOut();
    }
    @Test
    public void testRemove(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.GoToShoppingCartPage();
        ShoppingCart=new ShoppingCart(driver);
        ShoppingCart.ClickRemove();
    }








}
