package SeleniumSession;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationConcept {
	
	static WebDriver driver;

	public static void main(String[] args) throws MalformedURLException, InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle()); // Google
		Thread.sleep(2000);
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println(driver.getTitle()); // Account Login
		Thread.sleep(2000);
		driver.navigate().back();
		System.out.println(driver.getTitle());// Google
		URL url = new URL("https://www.google.com");
		Thread.sleep(2000);
		driver.navigate().to(url);
		System.out.println(driver.getTitle());// Google
	}

}

// Here we want to clear our concept that what is the difference b/w driver.navigate().to() and driver.get()
// Basically There is not differences
//Internally driver.navigate().to() also calls get()
// to() is overloaded with String and URL typr of url paramater
