package SELENIUM_PACKAGE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClass {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://petstore.octoperf.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Enter the Store")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Sign In")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.name("username")).sendKeys("sampritig2003");
		
		driver.findElement(By.name("password")).sendKeys("1sampriti456");
		
		driver.findElement(By.name("signon")).click();
		
		driver.findElement(By.name("username")).clear();
		
		driver.findElement(By.name("password")).clear();
		
	    driver.findElement(By.name("username")).sendKeys("j2ee");
	    Thread.sleep(3000);
	  
		driver.findElement(By.name("password")).sendKeys("j2ee");
		Thread.sleep(3000);
		driver.findElement(By.name("signon")).click();
		Thread.sleep(10000);
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();  
	}
}
