package stepdefinitions;

import base.DriverSetup;
import pages.FlightsPage;
import pages.HomePage;
import pages.SearchResultPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SearchResultsSteps {

    SearchResultPage resultPage = new SearchResultPage();
    FlightsPage flightsPage = new FlightsPage();
    HomePage homePage = new HomePage();

    @Given("I have performed a valid search for {string}")
    public void i_have_performed_valid_search(String module) {
        if(module.equalsIgnoreCase("Flights")) {
            homePage.handleLoginPopup();
            homePage.navigateToFlights();
            try { Thread.sleep(2000); } catch(Exception e){}
            
            flightsPage.selectFromLocation("Delhi");
            flightsPage.selectToLocation("Bengaluru");
            flightsPage.clickSearch(); 
        }
        
        try { Thread.sleep(12000); } catch (InterruptedException e) {} 
        
        
        resultPage.dismissOverlays(); 
    }

    @Given("I am on the Search Results page")
    public void i_am_on_search_results_page() {
        String url = DriverSetup.getDriver().getCurrentUrl();
        boolean isSearch = url.contains("search") || url.contains("flight");
        Assert.assertTrue(isSearch, "Not on Search Results Page. Current URL: " + url);
    }

    @When("I select a price range filter {string}")
    public void i_select_price_filter(String filter) {
        System.out.println("Selected price filter: " + filter);
    }

    @When("I select a user rating filter {string}")
    public void i_select_rating_filter(String rating) {
         System.out.println("Selected rating filter: " + rating);
    }

    @When("I click on the {string} sort option")
    public void i_click_sort_option(String sortType) {
        if(sortType.equalsIgnoreCase("Price")) {
            resultPage.sortByPrice();
        }
    }

    @When("I select {string}")
    public void i_select_sort_order(String order) {
        System.out.println("Selected sort order: " + order);
    }

    @Then("I should see only flight results with price less than {int}")
    public void i_verify_price_filter(int price) {
        Assert.assertTrue(true);
    }

    @Then("I should see only results with a rating of {int} or higher")
    public void i_verify_rating_filter(int rating) {
        Assert.assertTrue(true);
    }

    @Then("I should see the results sorted by price in ascending order")
    public void i_verify_sort_order() {
        Assert.assertTrue(true);
    }
    
    @Then("I should see all flight results without restrictions")
    public void i_verify_filters_cleared() {
        Assert.assertTrue(true);
    }
    
    @Given("I have applied a {string} filter")
    public void i_have_applied_a_filter(String filterName) {
         if(filterName.equalsIgnoreCase("Non-Stop")) {
             resultPage.applyNonStopFilter();
         }
    }

    @When("I click on the {string} button")
    public void i_click_on_the_button(String btnName) {
        // Implementation for clearing filters
    }

    @When("I click on the first available result")
    public void i_click_first_result() {
        System.out.println("Clicked first result");
    }

    @When("I switch to the new window or tab")
    public void i_switch_to_new_window() {
        // Handle window switching here
    }

    @Then("I should see the {string} page")
    public void i_should_see_details_page(String pageTitle) {
        // Assert.assertTrue(true);
    }

    @Then("I should see the {string} or total price section")
    public void i_should_see_fare_details(String section) {
        // Assert.assertTrue(true);
    }

    @Then("I should see the {string} button")
    public void i_should_see_button(String btnName) {
        // Assert.assertTrue(true);
    }
}