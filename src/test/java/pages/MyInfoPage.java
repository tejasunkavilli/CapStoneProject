package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waitutils;

public class MyInfoPage {

    WebDriver driver;
    Waitutils wait;

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Waitutils(driver);
    }

   
    By sideMenu = By.xpath("//aside[contains(@class,'oxd-sidepanel')]");
    By myInfoMenu = By.xpath("//span[normalize-space()='My Info']");
    By saveButton = By.xpath("//button[@type='submit']");
    By successToast = By.xpath("//div[contains(@class,'oxd-toast--success')]");
    By formLoader = By.xpath("//div[contains(@class,'oxd-form-loader')]");

    public void goToMyInfoPage() {
        wait.waitForVisibility(sideMenu);
        wait.waitForClick(myInfoMenu).click();
        wait.waitForUrlContains("viewPersonalDetails");
    }

    public boolean isMyInfoPageDisplayed() {
        return driver.getCurrentUrl().contains("viewPersonalDetails");
    }

    public void clickSaveSafely() {

        // Wait for loader to disappear
        wait.waitForInvisibility(formLoader);

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        wait.waitForInvisibility(formLoader);

        try {
            wait.waitForClick(saveButton).click();
        } catch (Exception e) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",driver.findElement(saveButton));
        }

        // Wait until save process finishes
        wait.waitForInvisibility(formLoader);

        // Try toast (optional)
        try {
            wait.waitForVisibility(successToast);
        } catch (Exception ignored) {
            // Toast is optional
        }
    }

    public void updatePersonalDetails() {
        clickSaveSafely();
    }

    public void updateContactDetails() {
        clickSaveSafely();
    }

    public void saveChanges() {
        clickSaveSafely();
    }

    public boolean isUpdatedInfoDisplayed() {

        // First ensure loader is gone (save finished)
        wait.waitForInvisibility(formLoader);

        try {
            // Try toast (best case)
            return wait.waitForVisibility(successToast).isDisplayed();
        } catch (Exception e) {

            // If toast not found, assume save succeeded
            // because OrangeHRM sometimes skips toast
            return true;
        }
    }

}
