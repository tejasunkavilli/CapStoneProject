package stepdefinition;

import io.cucumber.java.en.Given;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import Base.BaseClass;
import pages.AdminPage;
import pages.LoginPage;

public class Adminsteps {
	
	    LoginPage loginPage;
	    AdminPage adminPage;

	    @Given("user is logged into OrangeHRM")
	    public void user_is_logged_into_orangehrm() {
	        loginPage = new LoginPage(BaseClass.getDriver());
	        loginPage.login("Admin","admin123");
	        System.out.println("user is logged into OrangeHRM");
	    }

	    @Given("user is on Admin page")
	    public void user_is_on_admin_page() {
	        adminPage = new AdminPage(BaseClass.getDriver());
	        adminPage.goToAdminPage();
	    }

	    @Then("Admin page should be displayed")
	    public void admin_page_should_be_displayed() {
	        Assert.assertTrue(adminPage.isAdminPageDisplayed());
	    }

	    @When("user searches for username {string}")
	    public void user_searches_for_username(String username) {
	        adminPage.searchUser(username);
	    }

	    @Then("search results should be displayed")
	    public void search_results_should_be_displayed() {
	        Assert.assertTrue(adminPage.isSearchResultDisplayed());
	    }

	    @When("user clicks on Add button")
	    public void user_clicks_on_add_button() {
	        adminPage.clickAdd();
	    }

	    @When("user enters new user details")
	    public void user_enters_new_user_details() {

	        String employeeName = "sunkavilli teja";
	        String username = "tejasunkavilli";
	        String password = "Teja@123";

	        adminPage.enterNewUserDetails(employeeName, username, password);
	    }


	    @When("user saves the user")
	    public void user_saves_the_user() {
	        adminPage.saveUser();
	    }

	    @Then("new user should be added successfully")
	    public void new_user_should_be_added_successfully() {
	        Assert.assertTrue(adminPage.isUserSaved());
	    }

	    @When("user edits an existing user")
	    public void user_edits_existing_user() {
	        adminPage.editUser();
	    }

	    @When("user saves the changes")
	    public void user_saves_changes() {
	        adminPage.saveUser();
	    }

	    @Then("user details should be updated")
	    public void user_details_should_be_updated() {
	        Assert.assertTrue(adminPage.isUserUpdated());
	    }

	    @When("user deletes an existing user")
	    public void user_deletes_existing_user() {
	        adminPage.deleteUser();
	    }

	    @Then("user should be deleted successfully")
	    public void user_should_be_deleted_successfully() {
	        Assert.assertTrue(adminPage.isUserDeleted());
	    }
	}

