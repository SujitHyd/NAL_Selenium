package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorWithWebTable {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		selectUserName("Joe.Root");
		WebElement playerName = driver.findElement(By.linkText("Joe.Root"));
		
		String abovePlayerName = driver.findElement(RelativeLocator.with(By.tagName("a")).above(playerName)).getText();
		System.out.println(abovePlayerName);
		
		String belowPlayerName = driver.findElement(RelativeLocator.with(By.tagName("a")).below(playerName)).getText();
		System.out.println(belowPlayerName);
		
		String userRole = driver.findElement(RelativeLocator.with(By.tagName("td")).toRightOf(playerName)).getText();
		System.out.println(userRole);
		
		
		
	}

	public static void selectUserName(String username) {
		
		WebElement playerName = driver.findElement(By.linkText(username));
		driver.findElement(RelativeLocator.with(By.name("chkSelectRow[]")).toLeftOf(playerName)).click();
	}
}
