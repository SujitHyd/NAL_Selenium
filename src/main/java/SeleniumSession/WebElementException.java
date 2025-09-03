package SeleniumSession;



import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementException {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver(); //Browser Open
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		try {
			//Create Webelement+Perform Action
			driver.findElement(By.id("input-email123")).sendKeys("Selenium321"); //NoSuchElement
			
		} catch (NoSuchElementException e) {
			System.out.println("Element not exsit");
			e.printStackTrace();
					
		}
		System.out.println(driver.getTitle());
			
	}

}
//If selenium is not able to find the element on the webpage then which exception is thrown = NoSuchElementException will be thrown.
