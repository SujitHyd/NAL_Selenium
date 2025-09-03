package SeleniumSession;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartExample {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("macbook pro");
		Thread.sleep(3000);
		//List<WebElement> elelist = driver.findElements(By.xpath("//div[@class='YGcVZO _2VHNef']/span"));
		//List<WebElement> elelist = driver.findElements(By.xpath("//div[@class='YGcVZO _2VHNef']/span[@class='_1CzsRN']"));
		List<WebElement> elelist = driver.findElements(By.xpath("//div[@class='YGcVZO _2VHNef']"));
		//Thread.sleep(3000);
		int count = elelist.size();//getting 0 instead of 8 , need to discuss
		System.out.println(count);
		
	}

}
