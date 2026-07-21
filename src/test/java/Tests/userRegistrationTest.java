package Tests;

import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;

public class userRegistrationTest extends testBase{

HomePage HomePage;
RegistrationPage RegistrationPage;
@Test
public void validRegistration(){
    HomePage=new HomePage(driver);
    HomePage.openRegisterBtn();
    RegistrationPage=new RegistrationPage(driver);
    RegistrationPage.registrationData("male","mohamed" ,"mohamed", "mohamedahmed@gmail.com","123456");

}
}
