package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import Base.BaseClass;
import pages.PIMPage;

public class PIMsteps {
	
	    PIMPage pimPage;

	    @Given("user is on PIM page")
	    public void user_is_on_pim_page() {
	        pimPage = new PIMPage(BaseClass.getDriver());
	        pimPage.goToPIMPage();

	        Assert.assertTrue(
	                BaseClass.getDriver().getCurrentUrl().toLowerCase().contains("pim"),
	                "User is not on PIM page"
	        );
	    }

	    // 16. Add employee
	    @When("user adds a new employee")
	    public void user_adds_a_new_employee() {
	        pimPage.addEmployee();
	    }

	    @Then("employee should be added successfully")
	    public void employee_should_be_added_successfully() {
	        Assert.assertTrue(
	                pimPage.isEmployeeAdded(),
	                "Employee was not added"
	        );
	    }

	    // 17. Search employee
	    @When("user searches employee by ID {string}")
	    public void user_searches_employee_by_id(String empId) {
	        pimPage.searchEmployeeById(empId);
	    }

	    @Then("employee search results should be displayed")
	    public void employee_search_results_should_be_displayed() {
	        Assert.assertTrue(
	                pimPage.isSearchResultDisplayed(),
	                "Employee search results not displayed"
	        );
	    }

	    // 18. Edit employee
	    @When("user edits employee details")
	    public void user_edits_employee_details() {
	        pimPage.openFirstEmployee();
	        pimPage.editEmployee();
	    }

	    @Then("employee details should be updated")
	    public void employee_details_should_be_updated() {
	        Assert.assertTrue(
	                pimPage.isEmployeeUpdated(),
	                "Employee details were not updated"
	        );
	    }

	   

	    // 20. Delete employee
	    @When("user deletes employee record")
	    public void user_deletes_employee_record() {
	        pimPage.deleteEmployee();
	    }

	    @Then("employee record should be deleted successfully")
	    public void employee_record_should_be_deleted_successfully() {
	        Assert.assertTrue(
	                pimPage.isEmployeeDeleted(),
	                "Employee record was not deleted"
	        );
	    }
}
