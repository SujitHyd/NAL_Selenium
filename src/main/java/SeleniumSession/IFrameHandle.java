package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameHandle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		//Page
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[contains(@title, 'Vehicle-Registration-Forms')]")).click();
		Thread.sleep(3000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id, 'frame-one')]")));
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='RESULT_TextField-1']")).sendKeys("Test Automation");
		driver.findElement(By.xpath("//input[@id='RESULT_TextField-3']")).sendKeys("Selenium Automation");
		driver.findElement(By.xpath("//textarea[@id='RESULT_TextArea-5']")).sendKeys("Test Test Test Description");
		driver.findElement(By.xpath("//input[@id='RESULT_FileUpload-6']")).sendKeys("Resume");
		driver.switchTo().defaultContent();
		
	}

}
