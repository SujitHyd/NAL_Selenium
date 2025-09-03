package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLangListPrint {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
//		List<WebElement> langList = driver.findElements(By.xpath("//div[@id='SIvCob']/a"));
//		System.out.println("Lang Count : " + langList.size());
//		for (WebElement e : langList) {
//			
//			System.out.println(e.getText());
			
			By locator = By.xpath("//div[@id='SIvCob']/a");
			
			ElementUtils eleutil = new ElementUtils(driver);
			System.out.println(eleutil.getElementsCount(locator));//9
			System.out.println(eleutil.getElementsTextList(locator));//[हिन्दी, বাংলা, తెలుగు, मराठी, தமிழ், ગુજરાતી, ಕನ್ನಡ, മലയാളം, ਪੰਜਾਬੀ]
			
			
		}
		
	}

