package SELENIUM_PACKAGE;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindAllLinks {
	public static void main(String args[]) {
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.calculator.net/");
		
		//finds all <a> (anchor) tags on the Webpage. Returns a list of webElements representing each link
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		//Returns the total number of link found
		System.out.println("No of links are: "+links.size());
		
		//Loops through each link (starting from index 1, not 0). You might want to start from 0 to include the first link.
		for(int i=1;i<links.size();i++) {
			
			//links.get(i).getText()->Gets the visible text of each link on the page
			System.out.println("Name of the link is: "+links.get(i).getText());
		}
	}
}
