package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.DataTable;
import org.testng.Assert;
import pages.HeaderSection;
import pages.HomePage;
import pages.loginPage;

public class UserLogin  {
    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;

    @Given("user in home page and click on login button")
    public void user_in_home_page_and_click_on_login_button() {
        HomePage=new HomePage(Hooks.driver);
        HomePage.openLoginBtn();
    }

    @When("user enterd valid {string} and {string}")
    public void user_enterd_valid_username_and_password(String mail,String pass) {
        loginPage =new loginPage(Hooks.driver);
        loginPage.loginData(mail,pass);
    }

@Then("user should login successfully and logout appear in homepage")
    public void user_should_login_successfully_and_logout_appear_in_homepage(){
    HeaderSection=new HeaderSection(Hooks.driver);
    Assert.assertTrue(HeaderSection.isLogoutVisible(), "Logout should be visible after successful login");
}


    @When("user enterd invalid {string} and {string}")
    public void userEnterdInvalidAnd(String mail, String pass ) {
        loginPage =new loginPage(Hooks.driver);
        loginPage.loginData(mail,pass);
    }

    @Then("error message appear")
    public void errorMessageAppear() {
        System.out.println("enter valid cred");
    }
}
