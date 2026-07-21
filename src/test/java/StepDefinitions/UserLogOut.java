package StepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HeaderSection;
import pages.HomePage;
import pages.loginPage;

public class UserLogOut {
    HomePage HomePage;
    loginPage loginPage;
    HeaderSection HeaderSection;


    @When("click on logout button")
    public void click_on_logout_button() {
        HeaderSection =new HeaderSection(Hooks.driver);
        HeaderSection.openLogOutBtn();
    }
    @Then("login button should be visible")
    public void login_button_should_be_visible() {
        HomePage=new HomePage(Hooks.driver);
        Assert.assertTrue(HomePage.isLoginVisible(), "Login link should be visible after logout");
    }


}
