package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWebElements {

	static WebDriver driver;
	public static void main(String[] args) {
		
		driver = new ChromeDriver(); //Launching the browser

		driver.get("https://www.amazon.in/"); // Launching the Amazon site
		//Capturing all the hyperlinks from the current page
		
		List<WebElement> Links=driver.findElements(By.tagName("a"));
		System.out.println("Total Links: " + Links.size());
		
		// Displaying the links text name by using for-index loop
		for (int i = 0; i <Links.size(); i++) {
			
			String LinksText = Links.get(i).getText();
			if(LinksText.length()!=0) {
			System.out.println(LinksText);
			}
			
		}
		
		System.out.println("************************");
		
		// Displaying the links text name by using for-each loop
		
		for (WebElement e : Links) {
			
			String LinkText = e.getText();
			
			if(LinkText.length()!=0) {
			System.out.println(LinkText);
			}
			
			
		}
	}

}
