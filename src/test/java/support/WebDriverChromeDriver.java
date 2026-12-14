package support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverChromeDriver {

    public WebDriver chromeDriver() {
        WebDriver driver;
        String chromeDriver = "chromedriver";
        System.setProperty("webdriver.chrome.driver", chromeDriver);
        driver = new ChromeDriver();
        return driver;
    }

}
