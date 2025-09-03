package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandle {

	public static void main(String[] args) throws InterruptedException {

		//Multiple windows/Tabs
		//target=_blank (HTML tag inside the DOM refers thats page opens in next tab )
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");//Parent window
		Thread.sleep(4000);
		driver.findElement(By.linkText("OrangeHRM")).click();
		
		//Get the windows ids:
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();//Iterator is orderless and no duplicate record maintain.
		String parentWindowID = it.next(); // Iterator is always point above the first segment means (-1) thats why .next() is must
		System.out.println("Parent window id : " + parentWindowID);
		String childWindowID = it.next();
		System.out.println("child window id : " + childWindowID);
		
		//2. Switching work
		
		driver.switchTo().window(childWindowID);
		System.out.println("child window title : " + driver.getCurrentUrl());
		
		//close the child window, here dont use driver.quit() as it close the windows
		
		driver.close();
		//driver is lost for the child window
		
		//come back to parent window again
		//if we won't switch back , system will throw an exception saying : NoSuchWindowException
		
		driver.switchTo().window(parentWindowID); 
		System.out.println("parent window url : " + driver.getCurrentUrl());
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Test Automation");
		driver.quit();
		
	}

}
