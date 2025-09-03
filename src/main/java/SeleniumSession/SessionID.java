package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionID {

	public static void main(String[] args) {
		
		// Launching the browser
		//Once the line gets executed SessionID is generated and SessionID is maintained throughout till driver is quit/closed
		WebDriver driver = new ChromeDriver(); 
		
		
		//Open the URL
		//SessionID = 2dbd8796ea1df9767c0d484bc4e56d75 generated
		driver.get("https://www.google.com");
		
		//Getting the Current URL of the site
		//SessionID = 2dbd8796ea1df9767c0d484bc4e56d75
		String URL = driver.getCurrentUrl();
		System.out.println("Page URL = " + URL);
		
		//Getting the Title
		//SessionID = 2dbd8796ea1df9767c0d484bc4e56d75
		String title = driver.getTitle();
		System.out.println("Page Title = " + title);
		
		//close the browser
		driver.quit(); // org.openqa.selenium.NoSuchSessionException: Session ID is null. Using WebDriver after calling quit()?
		driver.close(); // org.openqa.selenium.NoSuchSessionException: invalid session id
		
		System.out.println(driver.getTitle()); // After quit() session ID is always NULL , where as after close() session ID is always invalid/expired there is no use of the session ID
	}

}
