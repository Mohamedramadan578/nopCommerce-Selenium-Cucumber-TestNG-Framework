package Tests;

import org.testng.annotations.Test;
import pages.*;

public class WishListTest extends testBase{

    HomePage HomePage;
    HeaderSection HeaderSection;
    loginPage loginPage;
    productDetails productDetails;
    WishList WishList;
    @Test
    public void testWishListRemove(){

        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.openWishList();
        WishList=new WishList(driver);
        WishList.RemoveItem();
    }
    @Test
    public void testWishListAddToCart(){

        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        productDetails=new productDetails(driver);
        productDetails.openWishList();
        WishList=new WishList(driver);
        WishList.clickCheckBox();
        WishList.addToCart();
    }



}
