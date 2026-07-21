package Tests;

import org.testng.annotations.Test;
import pages.HeaderSection;
import pages.HomePage;
import pages.loginPage;
import pages.productDetails;

public class productTest extends testBase{

    HomePage HomePage;
    HeaderSection HeaderSection;
    loginPage loginPage;
    productDetails productDetails;

@Test
    public void testAddToCart(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        loginPage.searchFor("laptop macBook pro");
        productDetails=new productDetails(driver);
        productDetails.AddProductToCart();
    }
    @Test
    public void testAddToWhishList(){

        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        loginPage.searchFor("laptop macBook pro");
        productDetails=new productDetails(driver);
        productDetails.wishListPage();
    }


}
