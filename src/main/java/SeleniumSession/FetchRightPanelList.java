package SeleniumSession;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchRightPanelList {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By rightSideList = By.className("list-group-item");
		
//		List<WebElement> rightSideList = driver.findElements(By.className("list-group-item"));
//		System.out.println("Count : " + rightSideList.size());
//		System.out.println("*** Here is List ***");
//		for (WebElement e : rightSideList) {
//			System.out.println(e.getText());			
//		}
		
		ElementUtils eleUtils = new ElementUtils(driver);
		
		System.out.println("Count : " + eleUtils.getElementsCount(rightSideList));
		
		System.out.println("***********");
		
		List<String> actualList = eleUtils.getElementsTextList(rightSideList);
		for (String s : actualList) {
			
			System.out.println(s);
			
		}
		System.out.println("*******************");
		if(eleUtils.getElementsTextList(rightSideList).containsAll(Arrays.asList("Login","My Account","Register"))) {
			System.out.println("All imp links are present");
		}
	}
}
