package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HeaderSection;
import pages.HomePage;
import pages.MyAccountPage;
import pages.loginPage;

public class customerInfoTest extends testBase{
    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;
    MyAccountPage MyAccountPage;

@Test
    public void testCustomerInfo(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        HeaderSection=new HeaderSection(driver);
        HeaderSection.openMyAccountBtn();
        MyAccountPage=new MyAccountPage(driver);

        Assert.assertTrue(MyAccountPage.isMaleSelected(), "Male gender should be selected");
        Assert.assertEquals(MyAccountPage.getFirstName(), "ahmed");
        Assert.assertEquals(MyAccountPage.getLastName(), "mostafa");
        Assert.assertEquals(MyAccountPage.getEmail(), "ahmedmostafa@gmail.com");
    }
    @Test
    public void updateCustomerInfo() throws InterruptedException {
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        HeaderSection=new HeaderSection(driver);
        HeaderSection.openMyAccountBtn();
        MyAccountPage=new MyAccountPage(driver);
        MyAccountPage.openCustomerInfo();
       MyAccountPage.updateFirstName("Mohamed");
       MyAccountPage.updateLastName("Ali");
        MyAccountPage.updateCompany( "magic");
        MyAccountPage.toggleNewsletter(true);
        MyAccountPage.clickSave();
      Assert.assertEquals(MyAccountPage.getFirstName(), "Mohamed");
        Assert.assertEquals(MyAccountPage.getLastName(), "Ali");
        Assert.assertEquals(MyAccountPage.companyName.getAttribute("value"), "magic");
        Assert.assertTrue(MyAccountPage.subscribeNewsLetter.isSelected(), "Newsletter should be checked");
        Assert.assertTrue(MyAccountPage.isSuccessMessageDisplayed(), "Success message should be displayed");
        Assert.assertEquals(MyAccountPage.getSuccessMessageText(), "The customer info has been updated successfully.");


    }




}
