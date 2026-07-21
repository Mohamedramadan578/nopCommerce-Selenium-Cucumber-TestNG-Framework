package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HeaderSection;
import pages.HomePage;
import pages.loginPage;

public class logOutTest extends testBase{
    HomePage HomePage;
    loginPage loginPage;
    HeaderSection  HeaderSection;
@Test
    public void logOutFunctionality(){
        HomePage=new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage =new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        HeaderSection =new HeaderSection(driver);
        HeaderSection.openLogOutBtn();
        Assert.assertTrue(HomePage.isLoginVisible(), "Login link should be visible after logout");


    }


}
