package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class Search {


    HomePage HomePage;

    @Given("user in home page")
    public void user_in_home_page() {
        HomePage = new  HomePage(Hooks.driver);
    }

    @When("user search for {string}")
    public void user_search_for(String product) {
        HomePage = new  HomePage(Hooks.driver);
        HomePage.searchFor(product);
    }

    @Then("product should appear")
    public void product_should_appear() {
        System.out.println("product appeared ");
    }
}
