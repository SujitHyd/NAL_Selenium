package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtils {

	WebDriver driver;
	
	public WebDriver driverInitialization(String browserName) {
		
		System.out.println("Entered Browser Name is : " + browserName);
		
		switch (browserName.trim().toLowerCase() ) {
		case "chrome":
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
			
		case "safari":
			driver = new SafariDriver();
			break;

		default:			
			System.out.println("please enter the valid browser name : " + browserName);
			throw new BrowserException("Invalid Browser Name");
			
		}
		return driver;
		
	}
	
	public void launchURL(String URL)
	{
		System.out.println("Entered URL :  " + URL);
		
		if (URL == null)
		{
			throw new BrowserException("Invalid Browser URL, URL can't be NULL...Please check");
		}
		if (URL.indexOf("http")!=0)
		{
			throw new BrowserException("Invalid App URL ... http(s) is missing");
		}
		driver.get(URL);
	}
	
	public String getPageTitle()
	{
		return driver.getTitle();
	}
	public String getPageURL()
	{
		return driver.getCurrentUrl();
	}
	public String getPageSource()
	{
		return driver.getPageSource();
	}
	public void closeBrowser()
	{
		driver.close();
	}
	public void quitBrowser()
	{
		driver.quit();
	}
	
}
