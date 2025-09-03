package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverBasic {

	public static void main(String[] args) throws InterruptedException {
		
		//Open Browser : Chrome
		WebDriver driver = new  FirefoxDriver();
		
		// Enter the URL
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=product/product&product_id=45&search=Macbook");
		
		// Get the Page Title
		String title = driver.getTitle();
		System.out.println(" Page Ttile : " + title);
		
		// Check point for the title act vs exp
		if (title.equals("MacBook Pro"))
		{
			System.out.println("Title is correct --- PASS");
		}
		else
		{
			System.out.println("Title is incorrect --- FAIL");
		}
		
		driver.findElement(By.cssSelector("#input-quantity")).clear();
		
		driver.findElement(By.cssSelector("#input-quantity")).sendKeys("3");
		
		driver.findElement(By.xpath("//button[@id='button-cart']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.linkText("shopping cart")).click();
		
		System.out.println(driver.findElement(By.tagName("h1")).getText());
		
		//driver.quit(); // close browser

	}

}
