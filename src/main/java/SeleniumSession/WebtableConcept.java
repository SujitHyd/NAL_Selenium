package SeleniumSession;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebtableConcept {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(4000);
		//driver.findElement(By.id("ohrmList_chkSelectRecord_21")).click();
		//driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		selectUser("Kevin.Mathews");
		selectUser("Joe.Root");
//		
//		List<WebElement> userInfo = driver.findElements(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"));
//		System.out.println(userInfo.size());
//		for (WebElement e : userInfo) {
//			
//			String userInfoList = e.getText();
//			System.out.println(userInfoList);
		
		List<String> KevinInfo = getUserInfoList("Kevin.Mathews");
			System.out.println(KevinInfo);
		}
        	

	
	public static void selectUser(String user)
	 {
		driver
			.findElement(By.xpath("//a[text()='"+user+"']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
				.click();
		
	 }
	
	public static List<String> getUserInfoList(String user)
	{
		List<WebElement> userInfo= driver.findElements(By.xpath("//a[text()='"+user+"']/parent::td/following-sibling::td"));
		System.out.println(userInfo.size());
		
		List<String> userInfoList = new ArrayList<String>();
		for (WebElement e : userInfo) {
			
			String text = e.getText();
			System.out.println(text);
			userInfoList.add(text);		
			
		}
		return userInfoList;
	}

}

 
