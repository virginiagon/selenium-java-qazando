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
        if(driver == null) {
            return getDriver(Browser.CHROME);
        } else {
            return driver;
        }
    }

    public static WebDriver getDriver(Browser browser) {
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
        return driver;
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
