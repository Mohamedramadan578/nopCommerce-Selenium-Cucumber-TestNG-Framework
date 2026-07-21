package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HeaderSection;
import pages.HomePage;
import pages.loginPage;

public class LoginTest extends testBase{

    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;
@Test
    public void validLogin(){
        HomePage=new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage =new loginPage(driver);
        loginPage.loginData("mohamedahmed@gmail.com","123456");
    HeaderSection=new HeaderSection(driver);
   // HeaderSection header = new HeaderSection(driver);
    Assert.assertTrue(HeaderSection.isLogoutVisible(), "Logout should be visible after successful login");
    }
    @Test
    public void invalidlogin(){
        HomePage=new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage =new loginPage(driver);
        loginPage.loginData("mohamedahmed12@gmail.com","123456");


    }
}
