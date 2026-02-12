package stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base.BaseClass;
import pages.LogoutPage;

public class Logoutsteps {

	    WebDriver driver = BaseClass.getDriver();
	    LogoutPage logoutPage = new LogoutPage(driver);

	    @When("user logs out from the application")
	    public void user_logs_out_from_the_application() {
	        logoutPage.logout();
	    }

	    @When("user navigates back using browser")
	    public void user_navigates_back_using_browser() {
	        driver.navigate().back();
	    }

	    @Then("user should be redirected to login page")
	    public void user_should_be_redirected_to_login_page() {
	        Assert.assertTrue(logoutPage.isLoginPageDisplayed());
	    }

	    @Then("user should remain on login page")
	    public void user_should_remain_on_login_page() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        boolean redirectedToLogin = wait.until(d ->
	                d.getCurrentUrl().contains("login"));

	        Assert.assertTrue(redirectedToLogin);
	    }

	}
