package SELENIUM_PACKAGE;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String args[]) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.ebay.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		Actions action=new Actions(driver);
		WebElement element=driver.findElement(By.linkText("electronics"));
		action.moveToElement(element).build().perform();
		Thread.sleep(2000);
		
		WebElement element2=driver.findElement(By.linkText("Apple"));
		action.moveToElement(element2).click().build().perform();
		Thread.sleep(2000);
		
		driver.close();
	}
}
