package Reusablefile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

import java.io.IOException;


public class Driverfactory
{
    public static WebDriver driver;

    public static void initializeBrowser(String browserName) throws IOException
    {
        if (browserName.equalsIgnoreCase("chrome"))
        {
            driver=new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox"))
        {
            driver=new FirefoxDriver();
        }
        else if(browserName.equalsIgnoreCase("edge"))
        {
            driver=new SafariDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
}