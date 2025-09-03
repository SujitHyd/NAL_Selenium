package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleBrowserHandle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");//Parent window
		Thread.sleep(3000);
		//Capturing the parentWindowID for future purpose as after close all the window will be closed and driver will be lost.
		String parentWindowId = driver.getWindowHandle();
		WebElement fbEle = driver.findElement(By.cssSelector("img[alt='facebook logo']"));
		WebElement linkEle = driver.findElement(By.cssSelector("img[alt='linkedin logo']"));
		WebElement ytEle = driver.findElement(By.cssSelector("img[alt='youtube logo']"));
		fbEle.click();
		linkEle.click();
		ytEle.click();
		//Capturing all the windowIDs
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();// Iterate the windows one by one.
		
		// Why while - As we not sure how many time loop will iterate.
		//hasNext() : will return boolean saying yes, there is element in storage/Segment
		//next() : will bring the control to capture the windowID in the segment
		while(it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);
			System.out.println(driver.getCurrentUrl() + " : " + driver.getTitle());
			if(!windowID.equals(parentWindowId)) {
				driver.close();
				
			}
			Thread.sleep(3000);
		}
		// Question : I am not closing the driver for Parent window , OK, means driver is not yet lost, then why i have to switch to parentwindow when my windowID is not lost.
		
		driver.switchTo().window(parentWindowId);
		System.out.println(driver.getCurrentUrl() + " : " + driver.getTitle());
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Test Automation");
	}

}
