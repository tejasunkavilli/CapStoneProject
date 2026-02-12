package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;

import java.time.Duration;

public class BaseClass {

    // ✅ ThreadLocal driver (supports parallel testing)
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver openBrowser(String browser) {

        if (browser.equalsIgnoreCase("chrome") || browser.equalsIgnoreCase("chrome-headless")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();

            if (browser.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
            }

            driver.set(new ChromeDriver(options));
        }

        else if (browser.equalsIgnoreCase("edge") || browser.equalsIgnoreCase("edge-headless")) {
            WebDriverManager.edgedriver().setup();
            EdgeOptions options = new EdgeOptions();

            if (browser.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
            }

            driver.set(new EdgeDriver(options));
        }

        // ✅ Basic setup
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        if (!browser.toLowerCase().contains("headless")) {
            getDriver().manage().window().maximize();
        }

        return getDriver();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void closeBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    // ✅ Reusable login
    public static void loginToOrangeHRM(String browser) {
        openBrowser(browser);
        getDriver().get("https://opensource-demo.orangehrmlive.com/");
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("Admin", "admin123");
    }
}
