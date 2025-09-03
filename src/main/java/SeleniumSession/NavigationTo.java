package SeleniumSession;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class NavigationTo {
	
	static WebDriver driver;

	public static void main(String[] args) throws MalformedURLException {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// to() is also internally calling get().
		//URL url = new URL("https://www.google.com");
		driver.navigate().to(new URL("https://www.google.com")); //Internally URL class object is calling get() method and coverting the url type to String type
		
		// to() is overloaded with string parameter and URL url type of parameter.
		//We can do back() and forward() with both get() and navigate() method.
		//There is not differences 
		
		driver.navigate().refresh();// refresh the page
		
	}

}
