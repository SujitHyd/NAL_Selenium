package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickUsingFindELements {

	static WebDriver driver;
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		List<WebElement> eleList = driver.findElements(By.xpath("//footer//a"));
//		System.out.println("Footer Element Count : " + eleList.size());
//		for (WebElement e : eleList) {
//			String text = e.getText();
//			System.out.println(text);
//			if (text.equals("Contact Us")) {
//				e.click();
//				break;				
//			}		
//		}
		
		By eleList = By.xpath("//footer//a");
		By rightPanelList = By.className("list-group-item");
		
		//elementClick(eleList,"Contact Us");
		elementClick(rightPanelList,"Forgotten Password");
		
	}
	
	public static void elementClick(By Locator, String eleText) {
		
		List<WebElement> eleList = driver.findElements(Locator);
		System.out.println("Footer Element Count : " + eleList.size());
		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(eleText)) {
				e.click();
				break;				
			}		
		}
		
	}
}
