package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		// Create a webelement + Perform Action ( click, sendKeys, GetText, Isdisplayed

		// 1. Simple entry
//		driver.findElement(By.id("input-email")).sendKeys("Sujit Patra");
//		driver.findElement(By.id("input-password")).sendKeys("Sujit@123");

//		//2.We are diving the two section as Webelement and Action
//		WebElement Email = driver.findElement(By.id("input-email"));
//		WebElement Password = driver.findElement(By.id("input-password"));
//		Email.sendKeys("Sujit Patra");
//		Password.sendKeys("Sujit@123");

		// 3. By Locator == Object Repositories , Less Server Hit
//		By Email = By.id("input-email");
//		By Password = By.id("input-password");
//		
//		WebElement EmailElement = driver.findElement(Email);
//		WebElement PasswordElement = driver.findElement(Password);
//		
//		EmailElement.sendKeys("Sujit Patra");
//		PasswordElement.sendKeys("Sujit@123");

		// 4. By Locator + Generic Util method
//		
//		By Email = By.id("input-email");
//		By Password = By.id("input-password");
//		
//		getElement(Email).sendKeys("Sujit Patra");
//		getElement(Password).sendKeys("Sujit@123");

		// 5. By Locator + Generic Util Method ( To find elements) + Genric Util method (to send Keys)

//		By Email = By.id("input-email"); By Password = By.id("input-password"); 
//		doSendKeys(Email, "Sujit Patra");
//		doSendKeys(Password, "Sujit@123");


		// 6. By Locator + Generic Util Method ( To find elements), Genric Util method (
		// to send Keys) in different Utiltiy Class (Element Util class)
		
		
		By Email = By.id("input-email");
		By Password = By.id("input-password");
		By Button = By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input");
		
		
		ElementUtils eleUtil = new ElementUtils(driver);
		eleUtil.doSendKeys(Email, "Sujit Patra");
		eleUtil.doSendKeys(Password, "Sujit@123");
		eleUtil.doClick(Button);
		
	
		

	}

}
