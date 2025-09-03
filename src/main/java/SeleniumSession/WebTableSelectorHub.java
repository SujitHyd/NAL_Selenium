package SeleniumSession;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableSelectorHub {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();

		driver.findElement(By.xpath("//a[text()='Garry.White']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
		//driver.findElement(By.xpath("//a[text()='Jhon.Smith']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		//driver.findElement(By.xpath("//a[text()='John.Smith']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
		selectUser("John.Smith");
		List<String> details = userInfoDetails("John.Smith");
		System.out.println(details);
			
		}

	public static List<String> userInfoDetails(String username) {
		List<WebElement> userInfo = driver.findElements(By.xpath("//a[text()='"+username+"']/parent::td/following-sibling::td"));
		System.out.println(userInfo.size());
		List<String> userInfoList = new ArrayList<String>();
		for (WebElement e : userInfo) {
			System.out.println(e.getText());
			userInfoList.add(e.getText());
		}
		return userInfoList;
	}
	
	
	public static void selectUser(String username) {
		driver.findElement(By.xpath("//a[text()='"+username+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
	}
}
