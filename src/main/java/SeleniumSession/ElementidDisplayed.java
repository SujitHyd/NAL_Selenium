package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementidDisplayed {

	static WebDriver driver;
	public static void main(String[] args) {
		
		driver = new ChromeDriver(); //Browser Open
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		boolean flag=driver.findElement(By.id("input-emailll")).isDisplayed();
//		System.out.println(flag);
		
		By email=By.id("input-email123");
		By password=By.name("password");
		ElementUtils elementUtil = new ElementUtils(driver);		
		boolean flag1 = elementUtil.isElementDisplayed(email);
		boolean flag2 = elementUtil.isElementDisplayed(password);
		System.out.println(flag1);
		System.out.println(flag2);
		System.out.println(driver.getTitle());
	}
	
}

// Lesson == isDisplayed() - Return true if the element is present in the webpage but it does'nt rerurn false if the element is not present it throws NoSuchElementException.

