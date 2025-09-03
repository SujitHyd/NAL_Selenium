package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchExample2 {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		By searchlocator = By.name("q");
		By suggestLocator = By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span");
		
	}
	
		public static void doSearch(By searchLocator, String searchKey, By suggestionLocator, String suggestionValue) throws InterruptedException 
		{
			driver.findElement(searchLocator).sendKeys(searchKey);
			Thread.sleep(4000);
			List<WebElement> googleSuggestionList = driver.findElements(suggestionLocator);
			System.out.println("No of Item displayed : " + googleSuggestionList.size());
			for (WebElement e : googleSuggestionList) {			
				String text = e.getText();
				System.out.println(text);
				if(text.contains(suggestionValue)) {
					e.click();
					break;
				}
			}

			
		}
}
