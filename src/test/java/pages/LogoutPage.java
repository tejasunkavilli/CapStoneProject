package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));

    }

    By profileDropdown = By.cssSelector(".oxd-userdropdown-name");
    By logoutbtn = By.linkText("Logout");

    public void logout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutbtn)).click();
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.urlContains("login"));
    }
}
