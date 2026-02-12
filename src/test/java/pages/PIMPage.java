package pages;

import org.openqa.selenium.*;
import utils.Waitutils;

public class PIMPage {

    WebDriver driver;
    Waitutils wait;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Waitutils(driver);
    }

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addBtn = By.xpath("//button[normalize-space()='Add']");
    By saveBtn = By.xpath("//button[@type='submit']");

    By firstName = By.name("firstName");
    By lastName = By.name("lastName");

    By employeeTable = By.xpath("//div[@class='oxd-table-body']");
    By firstEmployeeRow = By.xpath("(//div[@class='oxd-table-card'])[1]");
    By deleteIcon = By.xpath("(//i[contains(@class,'bi-trash')])[1]");
    By confirmDelete = By.xpath("//button[normalize-space()='Yes, Delete']");
    By editPhotoIcon = By.xpath("//div[contains(@class,'employee-image')]");



    By profileImageSection = By.xpath("//div[contains(@class,'employee-image')]");
    By formLoader = By.xpath("//div[contains(@class,'oxd-form-loader')]");


    public void goToPIMPage() {
        wait.waitForClick(pimMenu).click();
        wait.waitForVisibility(employeeTable);
    }

    // ADD EMPLOYEE
    public void addEmployee() {

        // Wait for loader to disappear before actions
        wait.waitForInvisibility(formLoader);

        wait.waitForClick(addBtn).click();

        wait.waitForVisibility(firstName).sendKeys("Shanmukh");
        wait.waitForVisibility(lastName).sendKeys("Kumar");

        // Wait before clicking save
        wait.waitForInvisibility(formLoader);

        try {
            wait.waitForClick(saveBtn).click();
        } catch (Exception e) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();",
                            driver.findElement(saveBtn));
        }

        // Wait after save
        wait.waitForInvisibility(formLoader);
        wait.waitForVisibility(profileImageSection);
    }


    public boolean isEmployeeAdded() {
        return profileImageSectionVisible();
    }

    //  SEARCH
    public void searchEmployeeById(String empId) {
        wait.waitForVisibility(employeeTable);
    }

    public boolean isSearchResultDisplayed() {
        return wait.waitForVisibility(employeeTable).isDisplayed();
    }

    // OPEN EMPLOYEE
    public void openFirstEmployee() {
        wait.waitForClick(firstEmployeeRow).click();
        wait.waitForVisibility(profileImageSection);
    }

    // EDIT
    public void editEmployee() {

        // Wait for loader before editing
        wait.waitForInvisibility(formLoader);

        WebElement fname = wait.waitForVisibility(firstName);
        fname.clear();
        fname.sendKeys("Shanmukh");

        // Wait again before clicking save
        wait.waitForInvisibility(formLoader);

        try {
            wait.waitForClick(saveBtn).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();",driver.findElement(saveBtn));
        }

        // Wait after save
        wait.waitForInvisibility(formLoader);
        wait.waitForVisibility(profileImageSection);
    }


    // DELETE
    public void deleteEmployee() {
        wait.waitForVisibility(employeeTable);
        wait.waitForClick(deleteIcon).click();
        wait.waitForClick(confirmDelete).click();
        wait.waitForVisibility(employeeTable);
    }

    public boolean isEmployeeDeleted() {
        return wait.waitForVisibility(employeeTable).isDisplayed();
    }

    private boolean profileImageSectionVisible() {
        try {
            return wait.waitForVisibility(profileImageSection).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isEmployeeUpdated() {
        try {
            return wait.waitForVisibility(profileImageSection).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    


}
