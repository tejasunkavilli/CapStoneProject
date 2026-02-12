package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waitutils;

public class ForgotPasswordPage {
	
	
	    WebDriver driver;
	    Waitutils wait;

	    public ForgotPasswordPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new Waitutils(driver);
	    }

	    // Locators (OrangeHRM correct)
	    By forgotPwdLink = By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']");
	    By usernameField = By.name("username");
	    By resetBtn = By.xpath("//button[@type='submit']");
	    By successMsg = By.xpath("//h6[contains(text(),'Reset Password link sent')]");
	    By errorMsg = By.xpath("//p[contains(@class,'oxd-text--p')]");

	    // Actions
	    public void clickForgotPassword() {
	        wait.waitForClick(forgotPwdLink);
	        driver.findElement(forgotPwdLink).click();
	    }

	    public void enterUsername(String user) {
	        wait.waitForVisibility(usernameField);
	        driver.findElement(usernameField).sendKeys(user);
	    }

	    public void clickResetButton() {
	        driver.findElement(resetBtn).click();
	    }

	    // Validations
	    public boolean isResetPageDisplayed() {
	        return driver.getCurrentUrl().contains("requestPasswordResetCode");
	    }

	    public boolean isErrorMessageDisplayed() {
	        wait.waitForVisibility(errorMsg);
	        return driver.findElement(errorMsg).isDisplayed();
	    }
	    

	    public boolean isSuccessMessageDisplayed() {
	        wait.waitForVisibility(successMsg);
	        return driver.findElement(successMsg).isDisplayed();
	    }
	    public boolean isUsernameCleared() {
	        return driver.findElement(usernameField).getAttribute("value").isEmpty();
	    }
	    public boolean isResetButtonDisabled() {
	        return !driver.findElement(resetBtn).isEnabled();
	    }


}
