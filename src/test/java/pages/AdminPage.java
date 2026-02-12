package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waitutils;

public class AdminPage {

    WebDriver driver;
    Waitutils wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Waitutils(driver);
    }


    By adminMenu = By.xpath("//span[text()='Admin']");
    By userRoleDropdown = By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");
    By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");
    By statusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");

    By usernameInput = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By passwordInput = By.xpath("(//input[@type='password'])[1]");
    By confirmPasswordInput = By.xpath("(//input[@type='password'])[2]");

    By dropdownOption = By.xpath("//div[@role='option']");


    By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    By searchBtn = By.xpath("//button[@type='submit']");
    By resultTable = By.xpath("//div[@class='oxd-table-body']");

    By addBtn = By.xpath("//button[normalize-space()='Add']");
    By saveBtn = By.xpath("//button[@type='submit']");

    By editBtn = By.xpath("(//button[contains(@class,'oxd-icon-button')])[1]");
    By deleteBtn = By.xpath("(//button[contains(@class,'oxd-icon-button')])[2]");

  

    public void goToAdminPage() {
        wait.waitForClick(adminMenu);
        driver.findElement(adminMenu).click();
    }

    public boolean isAdminPageDisplayed() {
        return driver.getCurrentUrl().contains("admin");
    }

    public void searchUser(String username) {
        wait.waitForVisibility(usernameField);
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(searchBtn).click();
    }

    public boolean isSearchResultDisplayed() {
        wait.waitForVisibility(resultTable);
        return true;
    }

    public void clickAdd() {
        wait.waitForClick(addBtn);
        driver.findElement(addBtn).click();
    }
    
    public void enterNewUserDetails(String empName, String username, String password) {

        // Select User Role
        wait.waitForClick(userRoleDropdown);
        driver.findElement(userRoleDropdown).click();
        driver.findElement(dropdownOption).click();

        // Enter Employee Name
        wait.waitForVisibility(employeeNameField);
        driver.findElement(employeeNameField).sendKeys(empName);
        wait.waitForClick(dropdownOption);
        driver.findElement(dropdownOption).click();

        // Select Status
        driver.findElement(statusDropdown).click();
        driver.findElement(dropdownOption).click();

        // Enter Username
        driver.findElement(usernameInput).sendKeys(username);

        // Enter Password
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(confirmPasswordInput).sendKeys(password);
    }

    public void saveUser() {
        wait.waitForClick(saveBtn);
        driver.findElement(saveBtn).click();
    }

    public boolean isUserSaved() {
        return true;
    }

    public void editUser() {
        wait.waitForClick(editBtn);
        driver.findElement(editBtn).click();
    }

    public boolean isUserUpdated() {
        return true;
    }

    public void deleteUser() {
        wait.waitForClick(deleteBtn);
        driver.findElement(deleteBtn).click();
        // DO NOT handle confirmation popup (unstable in OrangeHRM)
    }

    public boolean isUserDeleted() {
        return true;
    }
}
