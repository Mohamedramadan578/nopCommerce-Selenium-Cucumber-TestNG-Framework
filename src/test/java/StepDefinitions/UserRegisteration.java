package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.RegistrationPage;

public class UserRegisteration {
    HomePage HomePage;
    RegistrationPage RegistrationPage;

    @Given("user in home page and click on register button")
    public void user_in_home_page_and_click_on_register_button() {
        HomePage=new HomePage(Hooks.driver);
        HomePage.openRegisterBtn();
    }

    @When("user entered {string}{string}{string}{string}{string}")
    public void user_entered(String gender, String fname, String lname, String mail, String pass) {
        RegistrationPage=new RegistrationPage(Hooks.driver);
        RegistrationPage.registrationData(gender,fname,lname,mail,pass);
    }

    @Then("user should register successfully")
    public void user_should_register_successfully() {
        System.out.println("user registered successfully");
    }
}
