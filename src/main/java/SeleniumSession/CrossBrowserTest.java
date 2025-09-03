package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTest {
	
	static WebDriver driver;

	public static void main(String[] args) {

		String browser = "CHROME    ";
		
		switch (browser.toLowerCase().trim()) {
		
		case "chrome":			
			driver = new ChromeDriver();			
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "Edge":
			driver = new EdgeDriver();
			break;			

		default:
			System.out.println("Please enter the valid browser == " + browser);
			throw new BrowserException("=== Invalid Browser Name ===");
			
		}
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String title = driver.getTitle();
		if(title.equals("Account Login"))
		{
			System.out.println("Test is pass and title is = " + title);
		}
		else
		{
			System.out.println("Test is falied and title is" + title);
		}
		
		if(driver.getCurrentUrl().contains("route=account/login"))
		{
			System.out.println("Test is pass and URL is = " + driver.getCurrentUrl());
		}
		else
		{
			System.out.println("Test is falied and title is" + driver.getCurrentUrl());
		}
		
		driver.quit();
	}
	
	
	

}
