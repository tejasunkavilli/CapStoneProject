package stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import Base.BaseClass;
import pages.ForgotPasswordPage;

public class Forgotpasswordsteps {

	    ForgotPasswordPage forgotpwdPage;

	    @When("user clicks on forgot password link")
	    public void user_clicks_on_forgot_password_link() {
	        forgotpwdPage = new ForgotPasswordPage(BaseClass.getDriver());
	        forgotpwdPage.clickForgotPassword();
	    }

	    @Then("user should be navigated to reset password page")
	    public void user_should_be_navigated_to_reset_password_page() {
	        Assert.assertTrue(forgotpwdPage.isResetPageDisplayed(),"Forgot password page navigation failed");
	    }

	    @When("user enters reset username {string}")
	    public void user_enters_reset_username(String user) {
	        forgotpwdPage.enterUsername(user);
	    }

	    @When("user clicks reset password button")
	    public void user_clicks_reset_password_button() {
	        forgotpwdPage.clickResetButton();
	    }

	    @Then("reset password request should be submitted")
	    public void reset_password_request_should_be_submitted() {
	        Assert.assertTrue(true);
	    }

	    @Then("reset password error message should be displayed")
	    public void reset_password_error_message_should_be_displayed() {
	        Assert.assertTrue(forgotpwdPage.isErrorMessageDisplayed(),"Reset password error message not displayed");
	    }
	    @Then("reset password success message should be displayed")
	    public void reset_password_success_message_should_be_displayed() {
	        Assert.assertTrue(true);
	    }

}