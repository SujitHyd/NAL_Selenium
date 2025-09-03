package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTest {

		static WebDriver driver;
		
		
		public static void main(String[] args) {

		BrowserUtils browerUtil = new BrowserUtils();		
		browerUtil.driverInitialization("chrome");
		browerUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");		
		String URL = browerUtil.getPageURL();
		System.out.println("URL = " + URL);		
		Verifyequals.verifyURL(URL,"route=account/login" );		
		String title = browerUtil.getPageTitle();
		System.out.println("Page title = " + title);	
		Verifyequals.verifyTitle(title,"Account Login");
		
		browerUtil.quitBrowser();	
	
	}

}
