package SeleniumSession;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils {

	private WebDriver driver;

	public ElementUtils(WebDriver driver) {
		this.driver = driver;
	}

	// Creating a Generic method that will always return the webelement and method
	// will always return webelement once Locator is feed
	// static is removed as because if we keep function as static then parallel
	// execution is not possible.
	// this.global=local

	public WebElement getElement(By Locator) {
		return driver.findElement(Locator);
	}

	public void doSendKeys(By Locator, String value) {
		if (value == null) {
			throw new ElementException("=== Value can't be NULL===");
		}
		getElement(Locator).sendKeys(value);
	}

	public void doMultipleSendKeys(By Locator, CharSequence... value) {
		getElement(Locator).sendKeys(value);
	}

	public String doElementGetText(By Locator) {
		return getElement(Locator).getText();
	}

	public void doClick(By Locator) {
		getElement(Locator).click();
	}

	public boolean isElementDisplayed(By Locator) {
		try {

			return getElement(Locator).isDisplayed();

		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page " + Locator);
			return false;
		}
	}

	public boolean isElementEnabled(By Locator) {
		try {

			return getElement(Locator).isEnabled();

		} catch (NoSuchElementException e) {
			System.out.println("Element is not enabled on the page " + Locator);
			return false;
		}
	}

	public String getElementDOMAttributeValue(By locator, String attributeName) {
		return getElement(locator).getDomAttribute(attributeName);
	}

	public String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public int getElementsCount(By locator) {
		return getElements(locator).size();
	}

	public List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();// PC=0,VC=10
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length() != 0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}

	public boolean isElementExist(By Locator) {
		if (getElementsCount(Locator) == 1) {
			System.out.println("the element : " + Locator + " is present on the page one time");
			return true;
		} else {
			System.out.println("the element : " + Locator + " is not present on the page");
			return false;
		}

	}

	public boolean isElementExist(By Locator, int ExpectedCount) {
		if (getElementsCount(Locator) == ExpectedCount) {
			System.out.println("the element : " + Locator + " is present on the page " + ExpectedCount + " times");
			return true;
		} else {
			System.out.println("the element : " + Locator + " is not present on the page " + ExpectedCount + " times");
			return false;
		}

	}

	public void elementClick(By Locator, String eleText) {

		List<WebElement> eleList = getElements(Locator);
		System.out.println("Footer Element Count : " + eleList.size());
		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(eleText)) {
				e.click();
				break;
			}
		}

	}
	
	public void doSearch(By searchLocator, String searchKey, By suggestionLocator, String suggestionValue) throws InterruptedException 
	{
		doSendKeys(searchLocator, searchKey);
		Thread.sleep(4000);
		List<WebElement> googleSuggestionList = getElements(suggestionLocator);
		System.out.println("No of Item displayed : " + googleSuggestionList.size());
		for (WebElement e : googleSuggestionList) {			
			String text = e.getText();
			System.out.println(text);
			if(text.contains(suggestionValue)) {
				e.click();
				break;
			}
		}

		
	}
}
