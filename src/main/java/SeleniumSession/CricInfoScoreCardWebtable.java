package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CricInfoScoreCardWebtable {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		 driver = new ChromeDriver();
		
		driver.get("https://www.espncricinfo.com/series/india-in-england-2025-1445348/england-vs-india-5th-test-1448353/full-scorecard");
		Thread.sleep(5000);
		
		WebElement wcTaker = driver.findElement(By.xpath("//span[text()='KL Rahul']/ancestor::td/following-sibling::td/span/span"));
		
		String WCTakerName = wcTaker.getText();
		
		System.out.println(WCTakerName);
		
		System.out.println(driver.findElement(By.xpath("//span[text()='Sai Sudharsan']/ancestor::td/following-sibling::td/span/span")).getText());
		
		System.out.println(getWicketTakerName("Shubman Gill"));
		
	}
	
	
	

public static String getWicketTakerName(String user) {
	
	String wcTaker = driver.findElement(By.xpath("//span[text()='"+user+"']/ancestor::td/following-sibling::td/span/span")).getText();
	return wcTaker;
	
}

}

