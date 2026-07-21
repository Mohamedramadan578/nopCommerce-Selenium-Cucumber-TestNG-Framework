package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class PasswordTest extends testBase{


    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;
    MyAccountPage MyAccountPage;

@Test

    public void testPassword() {
        HomePage = new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage = new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com", "123456");
        HeaderSection = new HeaderSection(driver);
        HeaderSection.openMyAccountBtn();
        MyAccountPage = new MyAccountPage(driver);
        MyAccountPage.openChangePassword();
        MyAccountPage.OldPassword("123456");
        MyAccountPage.ChangePassword("12345678");
        MyAccountPage.ConfirmPassword("12345678");
        MyAccountPage.clickChangePassword();
    Assert.assertTrue(MyAccountPage.IsSuccessMessageDisplayed(), "Success message should be displayed");
    Assert.assertEquals(MyAccountPage.GetSuccessMessageText(), "Password was changed");
    }


}
