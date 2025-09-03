package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartRegistrationPage {

	public static void main(String[] args) {
		
		
		BrowserUtils bu = new BrowserUtils();
		WebDriver  driver = bu.driverInitialization("chrome");
		bu.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		String title = bu.getPageTitle();
		Verifyequals.verifyTitle(title, "Register Account");
		
		
		
		By TextHeader = By.tagName("h1");		
		By FName = By.id("input-firstname");
		By LName = By.id("input-lastname");
		By Email = By.id("input-email");
		By Phone = By.id("input-telephone");
		By Password = By.id("input-password");
		By CPassword = By.id("input-confirm");
		By Check = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
		By Continue = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		
		ElementUtils eu = new ElementUtils(driver);
		eu.doSendKeys(FName, "Sujit");
		eu.doSendKeys(LName, "Patra");
		eu.doSendKeys(Email,"Sujit.Patra@gmail.com");
		eu.doSendKeys(Phone,"1234567890");
		eu.doSendKeys(Password, "Admin@123");
		eu.doSendKeys(CPassword, "Admin@123");
		eu.doClick(Check);
		eu.doClick(Continue);
		String HeaderText = eu.doElementGetText(TextHeader);
		System.out.println(HeaderText);
		

	}

}
