package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethod {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();// Launching browser
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		String emailID = "Naveen@gmail.com";
//		StringBuilder emailBuilder = new StringBuilder("test@gmail.com");
//		StringBuffer emailBuffer = new StringBuffer("tom@gmail.com");
//		driver.findElement(By.id("input-email")).sendKeys(emailID,emailBuilder,emailBuffer);
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		String initialName = "Naveen";
		String middleName = "Automation";
		String lastName = "Labs";
		driver.findElement(By.id("input-firstname")).sendKeys(initialName," ",middleName," ",lastName);
		//null is not allowed
		//driver.findElement(By.id("input-lastname")).sendKeys(null);
		By lastname = By.id("input-lastname");
		ElementUtils eleUtil = new ElementUtils(driver);
		eleUtil.doSendKeys(lastname, "testing");
		
		//SendKeys:
		//Single Value --- Allowed
		//Multiple Value --- Allowed
		//String, SB,SBF --- Allowed
		//null --- Not allowed
		
	}

}
