package SeleniumSession;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FinfElementsUtils {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		System.out.println(driver.findElements(By.tagName("a")).size());
//		System.out.println(driver.findElements(By.tagName("img")).size());
		
		By links = By.tagName("a");
		By img = By.tagName("img");
		
		
//		int linksCount = getElements(links).size();
//		System.out.println("Total Links : " + linksCount);
//		
//		int imgCount = getElements(img).size();
//		System.out.println("Total Image Count : " + imgCount);
		
		ElementUtils eleUtil = new ElementUtils(driver);
				
		int linksCount = eleUtil.getElementsCount(links);
		int imgCount = eleUtil.getElementsCount(img);
		
		System.out.println("Total Links : " + linksCount);
		System.out.println("Total Image Count : " + imgCount);
		
		List<String> actualLinksTextList = getElementsTextList(links);
		for (String s : actualLinksTextList) {
			System.out.println(s);
		}
		if(actualLinksTextList.contains("Login")) {
			System.out.println("Login text is present --- Pass");
		}
		if(actualLinksTextList.contains("Register")) {
			System.out.println("Register text is present --- Pass");
		}
		
		List<String> expList = Arrays.asList("Login","Register","Forgotten Password","Newsletter","Account");
		if(actualLinksTextList.containsAll(expList)) {
			System.out.println("All the Links are present on the page....");
		}
			
		}
		
	
	public static List<String> getElementsTextList(By locator)
	{
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();//PC=0,VC=10
		for (WebElement e : eleList) {
			String text = e.getText();
			if(text.length()!=0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}
	
	
	public static List<WebElement> getElements(By locator)
	// Method says give me locator , method will return list of elements
	{
		return driver.findElements(locator);
		
	}
	
	
}
