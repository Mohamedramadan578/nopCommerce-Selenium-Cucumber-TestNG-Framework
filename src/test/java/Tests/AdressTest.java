package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AdressTest extends testBase{
    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;
    MyAccountPage MyAccountPage;
    AddressPage AddressPage;

@Test
    public void testAddress(){
        HomePage =new HomePage(driver);
        HomePage.openLoginBtn();
        loginPage=new loginPage(driver);
        loginPage.loginData("ahmedmostafa@gmail.com","12345678");
        HeaderSection=new HeaderSection(driver);
        HeaderSection.openMyAccountBtn();
        MyAccountPage=new MyAccountPage(driver);
        MyAccountPage.openAddresses();
      Assert.assertEquals(MyAccountPage.getName(), "ahmed mostafa", "expected: name should be 'ahmed mostafa'");
       Assert.assertEquals(MyAccountPage.getaEmail(), "ahmedmostafa@gmail.com", "expected: email should match");
       Assert.assertEquals(MyAccountPage.getPhone(), "01029855455", "expected: phone number should match");
        Assert.assertEquals(MyAccountPage.getCompany(), "concentrix", "expected: company should be 'concentrix'");
        Assert.assertEquals(MyAccountPage.getCountry(), "Egypt", "expected: country should be 'Egypt'");
       Assert.assertEquals(MyAccountPage.getCity(), "6th of october city", "expected: city should be '6th of october city'");
        Assert.assertEquals(MyAccountPage.getZip(), "12563", "expected: zip should be '12563'");
    }
    @Test
public void EditAdress(){

    HomePage =new HomePage(driver);
    HomePage.openLoginBtn();
    loginPage=new loginPage(driver);
    loginPage.loginData("ahmedmostafa@gmail.com","12345678");
    HeaderSection=new HeaderSection(driver);
    HeaderSection.openMyAccountBtn();
    MyAccountPage=new MyAccountPage(driver);
    MyAccountPage.openAddresses();
    MyAccountPage.clickEdit();
    AddressPage=new AddressPage(driver);
    AddressPage.EditCompany("concentrix");
    AddressPage.clickSave();
    Assert.assertTrue(AddressPage.isSuccessMessageDisplayed(), "Success message should be displayed");
    Assert.assertEquals(AddressPage.getSuccessMessageText(), "The address has been updated successfully.");
}

@Test
public void testAddNew(){
    HomePage =new HomePage(driver);
    HomePage.openLoginBtn();
    loginPage=new loginPage(driver);
    loginPage.loginData("ahmedmostafa@gmail.com","12345678");
    HeaderSection=new HeaderSection(driver);
    HeaderSection.openMyAccountBtn();
    MyAccountPage=new MyAccountPage(driver);
    MyAccountPage.openAddresses();
    MyAccountPage.clickAddNew();
    AddressPage=new AddressPage(driver);
    AddressPage.AddName("Mohamed");
    AddressPage.AddLName("Ramadan");
    AddressPage.AddEmail("mohamedramadan@gmail.com");
    AddressPage.selectCountryJS("Egypt");
    AddressPage.AddCity("october");
    AddressPage.AddAddress("october");
    AddressPage.AddZip("12563");
    AddressPage.AddPhone("01022622314");
    AddressPage.AddSave();


}
@Test
public void testDelete(){
    HomePage =new HomePage(driver);
    HomePage.openLoginBtn();
    loginPage=new loginPage(driver);
    loginPage.loginData("ahmedmostafa@gmail.com","12345678");
    HeaderSection=new HeaderSection(driver);
    HeaderSection.openMyAccountBtn();
    MyAccountPage=new MyAccountPage(driver);
    MyAccountPage.openAddresses();
    AddressPage=new AddressPage(driver);
    AddressPage.clickDelete();
    AddressPage.ConfirmDelete();

}





}
