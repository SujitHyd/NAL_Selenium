package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIFrame {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-scenario/");
		Thread.sleep(4000);
		driver.switchTo().frame("pact1");//Frame 1
		driver.findElement(By.id("inp_val")).sendKeys("Selenium");
		driver.switchTo().frame("pact2");//Frame 2
		driver.findElement(By.id("jex")).sendKeys("Testing");
		driver.switchTo().frame("pact3");//Frame 3
		driver.findElement(By.id("glaf")).sendKeys("Automation");
//		//Frame 3 to Frame 2
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("jex")).sendKeys(" Playwright");
//		//Frame 2 to Frame 1
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("inp_val")).sendKeys(" Cypress");
//		//Frame 1 to Page
//		driver.switchTo().defaultContent();
//		String header = driver.findElement(By.tagName("h3")).getText();
//		System.out.println(header);
		
		//Frame 3 to Frame 1 ---- > Not Allowed
//		driver.switchTo().frame("pact2");// Frame 1
//		driver.findElement(By.id("inp_val")).sendKeys("Sujit");
		
		//Frame 3 to Frame 2 ----- > Not Allowed
//		driver.switchTo().frame("pact2");// Frame 2
//		driver.findElement(By.id("jex")).sendKeys("Manual Testing");
		
		//Frame 3 to default content ---- > main page
		driver.switchTo().defaultContent();
		String header1 = driver.findElement(By.tagName("h3")).getText();
		System.out.println(header1);
		
		//Conslusion : 
		//Page ----> F1 -- swtichTo().frame1
		//F1 -----> F2 -- switchTo().frame2
		//F2 -----> F3 -- switchTo().frame3
		//F3 ----> F2 --- switchTo().parentFrame()
		//F2 ---->F1 --- switchTo().parentFrame()
		//F1 ----> Page --- switchTo().defaultContent()
		//Page ----> F3 ---  : Page -> F1->F2->F3
		//F3 ---> Page switchTo().defaultContent()
		
		
		
		
		
	}

}
