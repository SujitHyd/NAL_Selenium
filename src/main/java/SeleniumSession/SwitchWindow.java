package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchWindow {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");//Parent window
		Thread.sleep(3000);
		
		String parentWindowId = driver.getWindowHandle();
		WebElement fbEle = driver.findElement(By.cssSelector("img[alt='facebook logo']"));
		fbEle.click();
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();		
		//String childWindowID = it.next();			
		//driver.switchTo().window(childWindowID);

		String PID = it.next();
		System.out.println(driver.getTitle());
		String CID = it.next();
		driver.switchTo().window(CID);
		Thread.sleep(3000);
		System.out.println("title : " + driver.getTitle() + "URL :" + driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(PID);
		Thread.sleep(3000);
		System.out.println("title : " + driver.getTitle() + "URL :" + driver.getCurrentUrl());
		Thread.sleep(3000);
		WebElement linkEle = driver.findElement(By.cssSelector("img[alt='linkedin logo']"));
		
		linkEle.click();
		String PIDLink = it.next();
		String CIDLink = it.next();
		driver.switchTo().window(CIDLink);
		Thread.sleep(3000);
		System.out.println("title : " + driver.getTitle() + "URL :" + driver.getCurrentUrl());
		driver.close();
	}

}
