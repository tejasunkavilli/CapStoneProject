package stepdefinition;

import io.cucumber.java.en.*;
import org.testng.Assert;
import Base.BaseClass;
import pages.MyInfoPage;

public class Myinfosteps {

    MyInfoPage myInfoPage;

    @When("user navigates to My Info page")
    public void user_navigates_to_my_info_page() {
        myInfoPage = new MyInfoPage(BaseClass.getDriver());
        myInfoPage.goToMyInfoPage();
    }

    @Given("user is on My Info page")
    public void user_is_on_my_info_page() {
        BaseClass.loginToOrangeHRM("chrome");
        myInfoPage = new MyInfoPage(BaseClass.getDriver());
        myInfoPage.goToMyInfoPage();
        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed(), "User is not on My Info page");
    }



    @Then("My Info page should be displayed")
    public void my_info_page_should_be_displayed() {
        Assert.assertTrue(
                myInfoPage.isMyInfoPageDisplayed(),
                "My Info page not displayed"
        );
    }

    @When("user updates personal details")
    public void user_updates_personal_details() {
        myInfoPage.updatePersonalDetails();
    }

    @Then("personal details should be updated successfully")
    public void personal_details_should_be_updated_successfully() {
        Assert.assertTrue(
                myInfoPage.isUpdatedInfoDisplayed(),
                "Personal details update failed"
        );
    }

    @When("user updates contact details")
    public void user_updates_contact_details() {
        myInfoPage.updateContactDetails();
    }

    @Then("contact details should be updated successfully")
    public void contact_details_should_be_updated_successfully() {
        Assert.assertTrue(
                myInfoPage.isUpdatedInfoDisplayed(),
                "Contact details update failed"
        );
    }

    @When("user saves My Info changes")
    public void user_saves_my_info_changes() {
        myInfoPage.saveChanges();
    }

    @Then("updated information should be displayed")
    public void updated_information_should_be_displayed() {
        Assert.assertTrue(
                myInfoPage.isUpdatedInfoDisplayed(),
                "Updated information not displayed"
        );
    }
}
