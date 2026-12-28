package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import DriverFactory.DriverFactory;
import Pages.DashboardPage;
import Pages.HubSelectionPage;
import Pages.Loginpage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class LoginSteps {
	
	//Get pages using the current browser
	private Loginpage loginPage() {
		return new Loginpage(DriverFactory.getDriver());
	}
	
	private HubSelectionPage hubPage() {
		return new HubSelectionPage(DriverFactory.getDriver());
	}

	//Background

	@Given("user is on the RouteIQ login page")
	public void user_is_on_the_route_iq_login_page() {
		Assert.assertTrue(loginPage().isLoginPageDisplayed(), "Login Page is not displayed");
		
	}
	
	//separate methods login
	@When("user enters organization code {string}")
	public void user_enters_organization_code(String orgCode) {
		loginPage().enterOrgCode(orgCode);

	}
	
	@And("user enters work email {string}")
	public void user_enters_work_email(String email) {
		loginPage().enterWorkEmail(email);

	}
	
	@And("user enters password {string}")
	public void user_enters_password(String password) {
		loginPage().enterPassword(password);

	}
	
	//Positive values from Config.properties
	@When("user enters valid organization code, work email and password")
	public void user_enters_valid_organizationcode_workemail_and_password() {
		loginPage().enterOrgCode(ConfigReader.get("APP_ORGANIZATION_CODE"));    //MAH-LOGIX
		loginPage().enterWorkEmail(ConfigReader.get("APP_WORK_EMAIL"));          //testingteamkiaq@gmail.com
		loginPage().enterPassword(ConfigReader.get("APP_PASSWORD"));	           //Testing@123456
	}
	
	//Negative values from feature file
	@When("user enters organization code {string}, work email {string} and password {string}")
		public void user_enters_login_details(String orgCode,String email, String password) {
			loginPage().enterOrgCode(orgCode);
			loginPage().enterWorkEmail(email);
			loginPage().enterPassword(password);
		}
	
	@And("user clicks the Sign-in button")
	public void user_clicks_on_sign_in_button() {
		loginPage().clickSignIn();
	}
	
	@When("user clicks outside the field")
	public void user_clicks_outside_the_field() {
		loginPage().clickOutside();
	}
	
	//Validation check codes
	//Chrome Popup "Please fill out this field."
	@Then("{string} message should be shown")
	public void message_should_be_shown(String expected) {
		Assert.assertEquals(loginPage().getBrowserMessage(),expected, "Browser message mismatch");
		}
		
	//Error text
	@Then("{string} error should be shown")
	public void error_should_be_shown(String expected) {
		Assert.assertTrue(loginPage().isErrorMessageDisplayed(expected), "error not shown: " + expected);
		}
	
	// Browser popup, Invalid-> red text or toast
	@Then("login form should show error {string}")
	public void login_form_should_show_error(String expected) {
		String browserMsg=loginPage().getBrowserMessage();
		boolean shown=(!browserMsg.isEmpty() && browserMsg.contains("/auth/login"))
				      || loginPage().isErrorMessageDisplayed(expected);
		
		Assert.assertTrue(shown, "Error not shown: " +expected + " | Browser message: " + browserMsg);	

	}
	
	// login page did not open
	public void user_should_remain_on_the_login_page() {
		Assert.assertTrue(loginPage().getCurrentUrl().contains("/auth/login"),
				"User left the login page: " + loginPage().getCurrentUrl());

	}
	
	
	//HubselectionPage 	
	@Then("hub selection page should be displayed")
	public void hub_selection_page_should_be_displayed() {
		Assert.assertTrue(hubPage().isHubPageDisplayed(),"Hub selection page is not displayed");
	}
	
	@When("user selects the hub {string}")
	public void user_selects_the_hub(String hubName) {
		hubPage().selectHub(hubName);
	}
	
	@And("user clicks on Launch Operations Dashboard button")
	public void user_clicks_on_launch_operations_dashboard_button() {
		hubPage().clickLaunchDashboard();
	}
	
	@And("no hubs available message should be shown")
	public void no_hubs_available_message_should_be_shown() {
		Assert.assertTrue(hubPage().isNoHubsMessageDisplayed(),
				"No hubs available message is not shown");
	}
	

    @When("user clicks on Back to Login button")
	public void user_clicks_on_back_to_login_button(){
		hubPage().clickBackToLogin();	
	}
	
    @Then("user should be back on the login page")
	public void user_should_be_back_on_the_login_page() {
		Assert.assertTrue(loginPage().isLoginPageDisplayed(),
				"User is not back on the login page");

	}
    
    @And("PRIMARY badge should be displayed")
    public void primary_badge_should_be_displayed() {
		Assert.assertTrue(hubPage().isPrimaryBadgeDisplayed(), "PRIMARY badge is not displayed");

	}
    
    @And("primary hub radio button should be selected by default")
    public  void primary_hub_radio_button_should_be_selected_by_default() {
		Assert.assertTrue(hubPage().isPrimaryHubSelected(), "Primary hub is not selected by default");

	}
    
    @When("user clicks on Signed out link")
    public void user_clicks_on_signed_out_link() {
		hubPage().clickSignedOut();

	}
    
    
    @And("user clicks the browser back button")
    public void user_clicks_the_browser_back_button() {
    	hubPage().clickBrowserBack();
	

	}
    
    @When("user refreshes the page")
    public void user_refreshes_the_page() {
		hubPage().refreshPage();

	}
    
    
    @And("only one hub should be selected by default")
    public void only_one_hub_should_be_selected_by_default() {
		Assert.assertEquals(hubPage().getSelectedHubCount(),1,"Selected hub count mismatch");

	}
    
    
	

	
}
	
	

