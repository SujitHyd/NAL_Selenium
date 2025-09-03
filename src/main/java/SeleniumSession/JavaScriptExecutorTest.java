package SeleniumSession;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		JavaScriptUtil jsu = new JavaScriptUtil(driver);
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		JavascriptExecutor js =(JavascriptExecutor)driver;
		String title = js.executeScript("return document.title").toString();
		System.out.println(title);
		
		jsu.drawBorder(driver.findElement(By.id("input-email")));
		
		
		//driver.quit();
	}

}
