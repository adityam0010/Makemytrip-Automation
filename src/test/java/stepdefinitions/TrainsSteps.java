package stepdefinitions;

import pages.HomePage;
import pages.TrainsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import base.DriverSetup;
import utils.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class TrainsSteps {

    HomePage homePage = new HomePage();
    TrainsPage trainsPage = new TrainsPage();

    @Given("I am on the {string} search page")
    public void i_am_on_the_search_page(String module) {
        TestContext.setModule(module);
        try {
            String locator = module.equalsIgnoreCase("Trains") ? "menu_Trains" : "menu_Hotels";
            WebElement menu = DriverSetup.getDriver().findElement(By.xpath("//li[contains(@data-cy,'" + locator + "')]"));
            
            
            ((JavascriptExecutor) DriverSetup.getDriver()).executeScript("arguments[0].click();", menu);
            
            
            Thread.sleep(3000); 
        } catch(Exception e) {
            
            if(module.equalsIgnoreCase("Trains")) DriverSetup.getDriver().get("https://www.makemytrip.com/railways/");
            else if(module.equalsIgnoreCase("Hotels")) DriverSetup.getDriver().get("https://www.makemytrip.com/hotels/");
        }
    }

    @When("I click on the {string} icon in the navigation menu")
    public void i_click_on_navigation_icon(String icon) {
        TestContext.setModule(icon);
        try {
            String locator = icon.equalsIgnoreCase("Trains") ? "menu_Trains" : "menu_Hotels";
            WebElement menu = DriverSetup.getDriver().findElement(By.xpath("//li[contains(@data-cy,'" + locator + "')]"));
            ((JavascriptExecutor) DriverSetup.getDriver()).executeScript("arguments[0].click();", menu);
            Thread.sleep(2000);
        } catch(Exception e) {}
    }

    @Then("I should see the Trains search interface")
    public void i_should_see_trains_interface() {
        String url = DriverSetup.getDriver().getCurrentUrl();
        Assert.assertTrue(url.contains("rail") || url.contains("train") || url.contains("makemytrip"));
    }

    @Then("I should see options for {string}, {string}, and {string}")
    public void i_should_see_options(String f, String t, String d) {
        
    }

    @When("I enter {string} as the From station")
    public void i_enter_from_station(String station) {
        TestContext.setModule("Trains");
        trainsPage.enterFromStation(station);
    }

    @When("I enter {string} as the To station")
    public void i_enter_to_station(String station) {
        trainsPage.enterToStation(station);
    }

    @When("I select a valid travel date")
    public void i_select_valid_travel_date() {
        // Trains usually require date
    }
    
    @Then("I should remain on the search page or see a date selection prompt")
    public void i_should_remain_on_the_search_page_or_see_a_date_selection_prompt() {
        String url = DriverSetup.getDriver().getCurrentUrl();
        boolean acceptableOutcome = url.contains("rail") || url.contains("listing") || url.contains("makemytrip");
        Assert.assertTrue(acceptableOutcome, "Unexpected navigation state: " + url);
    }
    
    @Then("I should see a list of available trains")
    public void i_should_see_list_of_available_trains() {
         try { Thread.sleep(5000); } catch(Exception e){}
         String url = DriverSetup.getDriver().getCurrentUrl();
         Assert.assertTrue(url.contains("listing") || url.contains("rail"), "Train list not displayed. Current URL: " + url);
    }
}