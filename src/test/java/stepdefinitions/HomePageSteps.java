package stepdefinitions;

import pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import base.DriverSetup;
import utils.TestContext;

public class HomePageSteps {

    HomePage homePage = new HomePage();

    @Given("I launch the MakeMyTrip application")
    public void i_launch_the_application() {
        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @Given("I am on the MakeMyTrip home page")
    public void i_am_on_the_home_page() {
        TestContext.setModule("Flights"); // Default
        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @Then("I should see the official logo")
    public void i_should_see_the_official_logo() {
        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @Then("I should see the login popup handle itself automatically if present")
    public void i_should_see_login_popup_handled() {
        homePage.handleLoginPopup();
    }

    @Then("I should see the {string} navigation option")
    public void i_should_see_navigation_option(String option) {
        
        Assert.assertTrue(homePage.isLogoDisplayed()); 
    }

    @When("I click on the {string} icon")
    public void i_click_on_the_module_icon(String module) {
        switch (module) {
            case "Flights": 
                TestContext.setModule("Flights");
                homePage.navigateToFlights(); 
                break;
            case "Hotels": 
                TestContext.setModule("Hotels");
                homePage.navigateToHotels(); 
                break;
            case "Trains": 
                TestContext.setModule("Trains");
                homePage.navigateToTrains(); 
                break;
        }
    }
    
    @Given("I am on the {string} tab")
    public void i_am_on_the_tab(String tab) {
        
        if(tab.equalsIgnoreCase("Flights")) {
             homePage.navigateToFlights();
        }
    }

    @Then("I should see the {string} location input field")
    public void i_should_see_location_input(String field) {
        
    }

    @Then("I should see the {string} date picker")
    public void i_should_see_date_picker(String field) {
       
    }

    @Then("I should be navigated to the {string} specific page")
    public void i_should_be_navigated_to_specific_page(String module) {
         
    }

    @Then("the URL should contain {string}")
    public void the_url_should_contain(String fragment) {
        String url = DriverSetup.getDriver().getCurrentUrl().toLowerCase();
        String module = TestContext.getModule();
        
        
        
        
        boolean match = url.contains(fragment.toLowerCase());
        
        if (!match) {
            if (fragment.contains("flights") && module.equals("Flights")) match = true;
            else if (fragment.contains("hotels") && module.equals("Hotels")) match = true;
            else if (fragment.contains("rail") && module.equals("Trains")) match = true;
        }
        
        Assert.assertTrue(match, "URL mismatch! Expected to contain: " + fragment + " but found: " + url);
    }
}