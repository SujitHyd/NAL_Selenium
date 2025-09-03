package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FooterElements {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		//List<WebElement> list = driver.findElements(By.xpath("//footer//a"));
		List<WebElement> list = driver.findElements(By.xpath("//footer//div[@class='col-sm-3']"));
		for (WebElement e : list) {
			
			System.out.println(e.getText());
			
		}
	}  
}
