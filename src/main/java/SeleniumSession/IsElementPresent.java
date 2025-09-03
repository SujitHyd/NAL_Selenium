package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsElementPresent {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By emailID = By.id("input-email");
		By passwordLink = By.linkText("Forgotten Password");
//		List<WebElement> eleList = driver.findElements(emailID);//size=1
//		System.out.println(eleList.size());
//		if (eleList.size()==1) {
//			System.out.println("Element is present on the page");
//			
//		} else {
//			System.out.println("Element is not present on the page");
//
//		}
		
		if(isElementExist(emailID)) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		if (isElementExist(passwordLink, 2)) {
			System.out.println("PASS");
			
		} else {
			System.out.println("FAIL");

		}
	}
	
	public static boolean isElementExist(By Locator)
	{
		if (driver.findElements(Locator).size() == 1) {
			System.out.println("the element : " + Locator + " is present on the page one time");
			return true;
		}
		else {
			System.out.println("the element : " + Locator + " is not present on the page");
			return false;
		}
		
	}
	
	public static boolean isElementExist(By Locator, int ExpectedCount)
	{
		if (driver.findElements(Locator).size() == ExpectedCount) {
			System.out.println("the element : " + Locator + " is present on the page " + ExpectedCount + " times");
			return true;
		}
		else {
			System.out.println("the element : " + Locator + " is not present on the page " + ExpectedCount + " times");
			return false;
		}
		
	}
}
