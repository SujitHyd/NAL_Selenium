package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleBrowserHandleOneByOne {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");//Parent window
		Thread.sleep(3000);
		
		String parentWindowId = driver.getWindowHandle();
		WebElement fbEle = driver.findElement(By.cssSelector("img[alt='facebook logo']"));
		fbEle.click();

		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();//Iterator is orderless and no duplicate record maintain.
		
		
		String childWindowID = it.next();
				
			
		driver.switchTo().window(childWindowID);
		//driver.switchTo().window(handles.iterator().next());
		Thread.sleep(4000);
		System.out.println("child window title/URL : " + driver.getTitle() + " : " + driver.getCurrentUrl());
		driver.close();
		
		driver.switchTo().window(parentWindowId);
		Thread.sleep(4000);
		System.out.println("child window title/URL : " + driver.getTitle() + " : " + driver.getCurrentUrl());
		
		
	}

}
