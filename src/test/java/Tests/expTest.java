package Tests;

import org.testng.annotations.Test;
import pages.*;

public class expTest extends testBase{
    HomePage  HomePage;
    HeaderSection  HeaderSection;
    loginPage loginPage;
    productDetails  productDetails;

    exp exp;
   @Test
   public void TestExp() throws InterruptedException {
       HomePage =new HomePage(driver);
       HomePage.openLoginBtn();
       loginPage=new loginPage(driver);
       loginPage.loginData("ahmedmostafa@gmail.com","1234567");
       HeaderSection=new HeaderSection(driver);
       HeaderSection.openMyAccountBtn();
    exp=new exp(driver);
    exp.openAddresses();

   }


   @Test
   public void productView(){
       HomePage =new HomePage(driver);
       HomePage.openLoginBtn();
       loginPage=new loginPage(driver);
       loginPage.loginData("ahmedmostafa@gmail.com","12345678");
       loginPage.searchFor("laptop macBook pro");
       productDetails=new productDetails(driver);
       productDetails.AddProductToCart();


   }



}
