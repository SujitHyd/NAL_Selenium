package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchExample {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.findElement(By.name("q")).sendKeys("Selenium Automation Testing");
		Thread.sleep(4000);
		List<WebElement> googleList = driver.findElements(By.xpath("//ul[@class='G43f7e']//li//div[@class='lnnVSe']"));
		System.out.println("No of Item displayed : " + googleList.size());
		for (WebElement e : googleList) {			
			System.out.println(e.getDomAttribute("aria-label"));
			if(e.getDomAttribute("aria-label").contains("testing with java")) {
				e.click();
				break;
			}
		}
		

	}

}
