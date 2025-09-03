package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationForm {

	static WebDriver driver;
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		// // input-firstname, input-lastname, input-email, input-telephone, input-password, input-confirm
		
		By firstName=By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By email = By.id("input-email");
		By telephone = By.id("input-telephone");
		By password = By.id("input-password");
		By confirmPassword = By.id("input-confirm");
		By checkBox = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
		
		ElementUtils eleutil = new ElementUtils(driver);
		
		eleutil.doSendKeys(firstName, "Sujit");
		eleutil.doSendKeys(lastName, "Patra");
		eleutil.doSendKeys(email, "sujit@naveenclass.com");
		eleutil.doSendKeys(telephone, "1234567890");
		eleutil.doSendKeys(password, "Sujit@123");
		eleutil.doSendKeys(confirmPassword, "Sujit@123");
		eleutil.doClick(checkBox);
	}

}
