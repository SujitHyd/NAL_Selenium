package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysOnDisableElement {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		           
		driver.findElement(By.id("pass")).sendKeys("test@123"); // Will throw org.openqa.selenium.ElementNotInteractableException

		driver.findElement(By.id("pass")).click();
		//If element is disable --- click () -- no exception will be displayed
		
	}

}
