package testBase;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utilities.TestUtill;

public class Base {

    public static WebDriver driver;
    public static Properties prop;

    public Base() {
        try { 
        	
        	 prop = new Properties();
             String path = System.getProperty("user.dir") + "/src/main/java/config/Config.properties";
             FileInputStream p = new FileInputStream(path);
            prop.load(p);
                } catch (FileNotFoundException e) {
            System.err.println("Config file not found at given path.");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void initializaion() {
        String browserName = prop.getProperty("browser");

        if (browserName == null) {
            throw new RuntimeException("Browser name not specified in config.properties");
        }

        if (browserName.equals("firefox")) {
            driver = new FirefoxDriver();
        } else if (browserName.equals("chrome")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(TestUtill.PAGE_LOAD_TIMEOUT, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(TestUtill.IMPLICIT_WAIT, TimeUnit.SECONDS);

        driver.get(prop.getProperty("url"));
    }

}
