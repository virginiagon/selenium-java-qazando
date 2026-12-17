package runner;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RunBase {

    static WebDriver driver;

    public enum Browser {CHROME, FIREFOX}

    public static WebDriver getDriver() {
            return driver;
    }

    public static void getDriver(Browser browser) {
        if(driver != null) {
            driver.quit();
        }

        switch (browser) {
            case CHROME:
                setChromeDriver();
                ChromeOptions options = createOptions();
                driver = new ChromeDriver(options);
                break;
            case FIREFOX:
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid browser");
        }
    }

    private static void setChromeDriver() {
        String chromeDriver = "chromedriver";
        System.setProperty("webdriver.chrome.driver", chromeDriver);
    }

    private static @NonNull ChromeOptions createOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        return options;
    }

}
