package stepdefinition;

import Base.BaseClass;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks {

    @Before
    public void setUp() {
        // 🟢 Use headless if desired (change to "chrome" for normal)
        BaseClass.openBrowser("chrome-headless");
        BaseClass.getDriver().get("https://opensource-demo.orangehrmlive.com/");
        System.out.println("Browser opened successfully: " + BaseClass.getDriver());
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = BaseClass.getDriver();

        try {
            if (scenario.isFailed()) {
                // 📸 Capture screenshot
                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

                // Attach screenshot to Cucumber Report
                scenario.attach(screenshot, "image/png", scenario.getName());

                // Save physical screenshot file
                saveScreenshotFile(driver, scenario.getName());
            }
        } catch (Exception e) {
            System.err.println("⚠️ Screenshot capture failed: " + e.getMessage());
        } finally {
            BaseClass.closeBrowser();
        }
    }

    // ✅ Helper to store screenshot in /screenshots folder
    private void saveScreenshotFile(WebDriver driver, String scenarioName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
            Path screenshotsDir = Path.of(System.getProperty("user.dir"), "screenshots");
            Files.createDirectories(screenshotsDir);
            Path destFile = screenshotsDir.resolve(fileName);
            Files.copy(srcFile.toPath(), destFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📂 Screenshot saved: " + destFile);
        } catch (IOException e) {
            System.err.println("⚠️ Failed to save screenshot file: " + e.getMessage());
        }
    }
}
