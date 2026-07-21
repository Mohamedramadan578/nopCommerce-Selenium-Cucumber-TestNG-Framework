package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class ProductReviewTest extends testBase{

    HomePage HomePage;
    HeaderSection HeaderSection;
    loginPage loginPage;
    productDetails productDetails;
    productReview productReview;

@Test
    public void testProductReview(){

        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        loginPage.searchFor("laptop macBook pro");
        productDetails=new productDetails(driver);
        productDetails.ClickProductBtn();
        productDetails.openReviewPage();
        productReview=new productReview(driver);
        productReview.AddProductReview("laptop","verygood");
        Assert.assertTrue(productReview.IsSuccessMessageDisplayed(), "Success message should be displayed");
        Assert.assertEquals(productReview.GetSuccessMessageText(), "Product review is successfully added.");
    }



}
