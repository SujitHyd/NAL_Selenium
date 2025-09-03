package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextFieldValue {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		ElementUtils eleUtil = new ElementUtils(driver);
		
//		driver.findElement(By.id("input-email")).sendKeys("Sujit@123");
//		String text = driver.findElement(By.id("input-email")).getDomProperty("value");
//		System.out.println(text);
	
		By emailId = By.id("input-email");
		eleUtil.getElement(emailId).sendKeys("Sujit@123");
		String text = eleUtil.getElementDOMPropertyValue(emailId, "value");
		System.out.println(text);
		
		String placeholderVal = eleUtil.getElementDOMAttributeValue(emailId, "placeholder");
		System.out.println(placeholderVal);

	}
}
