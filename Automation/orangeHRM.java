package Automation.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class orangeHRM {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		
		String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String username="//input[@name='username']";
		String password="//input[@placeholder='Password']";
		String login="//button[text()=' Login ']";
		
		
		driver.get(url);
		Thread.sleep(10000);
		driver.findElement(By.xpath(username)).sendKeys("Admin");
		driver.findElement(By.xpath(password)).sendKeys("admin123");
		driver.findElement(By.xpath(login)).click();
		
		
		

	}

}
