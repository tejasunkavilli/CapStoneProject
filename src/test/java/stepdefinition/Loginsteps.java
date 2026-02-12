package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Base.BaseClass;
import org.testng.Assert;
import pages.LoginPage;

public class Loginsteps {

	    LoginPage login;

	    @Given("user is on OrangeHRM login page")
	    public void user_is_on_login_page() {
	    	 login = new LoginPage(BaseClass.getDriver());
	    }

	    @When("user enters username {string} and password {string}")
	    public void user_enters_username_and_password(String user, String pass) {
	        login.login(user, pass);
	    }



	    @Then("user should be logged in successfully")
	    public void user_should_be_logged_in_successfully() {

	        new utils.Waitutils(BaseClass.getDriver()).waitForUrlContains("dashboard");

	        Assert.assertTrue(BaseClass.getDriver().getCurrentUrl().contains("/dashboard"),"Login failed with valid credentials");
	    }


	    @Then("invalid login error message should be displayed")
	    public void invalid_login_error_message_should_be_displayed() {
	        String actualMsg = login.getErrorMessage();
	        Assert.assertEquals(actualMsg, "Invalid credentials");
	      
	    }

	    @Then("required field validation message should be displayed")
	    public void required_field_validation_message_should_be_displayed() {
	        Assert.assertTrue(login.isRequiredMessageDisplayed());
	      
	    }

	    @Then("all mandatory login page UI elements should be visible")
	    public void all_mandatory_login_page_ui_elements_should_be_visible() {
	        Assert.assertTrue(login.areAllLoginElementsDisplayed(),"Not all login page elements are visible");
	    }

}
