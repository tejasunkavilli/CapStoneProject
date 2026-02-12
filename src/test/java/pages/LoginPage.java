package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waitutils;

public class LoginPage {

    WebDriver driver;
    Waitutils wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new Waitutils(driver);
    }

    By username = By.name("username");
    By pwd = By.name("password");
    By loginbtn = By.xpath("//button[@type='submit']");
    By logo = By.xpath("//img[@alt='company-branding']");
    By forgotPwd = By.xpath("//p[text()='Forgot your password?']");
    By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
    By requiredField = By.xpath("//span[text()='Required']");

   
    public void login(String user, String pass) {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait.waitForVisibility(By.xpath("//input[@name='username']")).sendKeys(user);
        wait.waitForVisibility(By.xpath("//input[@name='password']")).sendKeys(pass);

        wait.waitForClick(By.xpath("//button[@type='submit']")).click();
    }

    
    public String getErrorMessage() {
        wait.waitForVisibility(errorMsg);
        return driver.findElement(errorMsg).getText();
    }

    public boolean isRequiredMessageDisplayed() {
        return driver.findElements(requiredField).size() > 0;
    }

    public boolean isLogoDisplayed() {
        wait.waitForVisibility(logo);
        return driver.findElement(logo).isDisplayed();
    }

    public boolean isUsernameDisplayed() {
        wait.waitForVisibility(username);
        return driver.findElement(username).isDisplayed();
    }

    public boolean isPasswordDisplayed() {
        wait.waitForVisibility(pwd);
        return driver.findElement(pwd).isDisplayed();
    }

    public boolean isLoginBtnDisplayed() {
        wait.waitForVisibility(loginbtn);
        return driver.findElement(loginbtn).isDisplayed();
    }


    public boolean isForgotPasswordDisplayed() {
        try {
            wait.waitForVisibility(forgotPwd);
            return driver.findElement(forgotPwd).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean areAllLoginElementsDisplayed() {
        wait.waitForVisibility(username);
        wait.waitForVisibility(pwd);
        wait.waitForVisibility(loginbtn);

        return driver.findElement(username).isDisplayed()
            && driver.findElement(pwd).isDisplayed()
            && driver.findElement(loginbtn).isDisplayed();
    }




}
