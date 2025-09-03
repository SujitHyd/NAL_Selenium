package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementCustomSendKeys {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();// Launching browser
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		By firstname = By.id("input-firstname");
		ElementUtils eleUtil = new ElementUtils(driver);
		eleUtil.doMultipleSendKeys(firstname, "Naveen"," ","Automation"," ","Labs", null);// This will throw illegalArgumentException
	}

}
