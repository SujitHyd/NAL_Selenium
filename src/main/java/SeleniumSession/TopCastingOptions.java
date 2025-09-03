package SeleniumSession;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TopCastingOptions {

	public static void main(String[] args) {

		
		//1. Valid but not recommended 
		//2. Limited to one browser only
		/*ChromeDriver Cdriver = new ChromeDriver();
		FirefoxDriver FFdriver = new FirefoxDriver();
		EdgeDriver Edriver = new EdgeDriver();*/
		
		
		//1. Valid and recommended
		//2. Cross browser testing possible 
		/*WebDriver driver = new ChromeDriver();
		driver = new FirefoxDriver();
		driver = new EdgeDriver();*/
		
		//1. Valid and recommended
		//2. Used for Grid,remote,VM,AWS,Cloud,Jenkins		
		//WebDriver driver = new RemoteWebDriver(remoteaddress,capabilities);
		
		//1. Valid and not recommended
		//SearchContext driver = new ChromeDriver();
		
		//1. Valid and not recommended
		//2. Grid,VM,Cloud,AWS,Jenkins
		/*
		 * RemoteWebDriver RWDriver = new ChromeDriver(); RWDriver = new
		 * FirefoxDriver(); RWDriver = new EdgeDriver();
		 */
		
		//1. Valid and not recommended
		//ChromiumDriver Cdriver = new ChromeDriver();
		//Cdriver = new EdgeDriver();
		//Cdriver = new FirefoxDriver(); chromium is developed only for chrome and edge driver not for FF.
		
		//1. Valid and not recommended
		//SearchContext SC = new RemoteWebDriver(null, null);
		
		
		
		
		
		
		
		
		
		
		
	}

}
