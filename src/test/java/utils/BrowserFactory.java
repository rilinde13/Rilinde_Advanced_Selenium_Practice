//package utils;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//
//public class BrowserFactory {
//
//    public static WebDriver driver;
//
//    public static WebDriver startBrowser(String browserType, String url) {
//
//        if (browserType.equalsIgnoreCase("chrome")) {
//            ChromeOptions options = new ChromeOptions();
//            options.addArguments("--incognito");
//            driver = new ChromeDriver(options);
//
//        } else if (browserType.equalsIgnoreCase("firefox")) {
//            driver = new FirefoxDriver();
//
//        } else {
//            driver = new EdgeDriver();
//        }
//
//        driver.get(url);
//        driver.manage().window().maximize();
//        return driver;
//    }
//}

package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserFactory {

    public WebDriver startBrowser(String browserName, String url) {

        WebDriver driver = null;

        if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);

        return driver;
    }
}