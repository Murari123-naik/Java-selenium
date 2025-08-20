package Automation.Automation;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_click {

	public static void main(String[] args) throws InterruptedException {
		try {
		WebDriver driver = new ChromeDriver();
		String url="https://www.hyrtutorials.com/p/calendar-practice.html";
		String seleniumpractice="//a[text()='Selenium Practice']";
		String calenderPractice="//a[text()='Calendars Practice']";
		String calendericon="//img[@alt='Calendar-icon']";
		String next="//span[text()='Next']";
		String prev="//span[text()='Prev']";
		String month="//span[@class='ui-datepicker-month']";
		String year="//span[@class='ui-datepicker-year']";
		
		
		LocalDate date = LocalDate.of(2026, 12, 14); // Year 2023, December, 5th
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);
        String formattedDate = date.format(formatter);
        System.out.println(formattedDate);
        
        String splitDate = formattedDate.substring(3);
        String dd = formattedDate.substring(0, 2);
        System.out.println(splitDate);
        System.out.println(dd);
        String onlyyear=formattedDate.substring(formattedDate.length()-4);
        System.out.println(onlyyear);
        
        int yyyy=Integer.parseInt(onlyyear);
        System.out.println(onlyyear);
        String DDdate = "//a[@class='ui-state-default' and text()='"+dd+"']";
		
		
		driver.get(url);
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath(seleniumpractice)).click();
		Thread.sleep(3000);
		WebElement Seleniumpractice=driver.findElement(By.xpath(seleniumpractice));

		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", Seleniumpractice);
		Thread.sleep(3000);
		driver.findElement(By.xpath(calenderPractice)).click();
		
		WebElement icon=	driver.findElement(By.xpath(calendericon));
		js.executeScript("arguments[0].scrollIntoView();", icon);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath(calendericon)).click();
		
		
		
		while(true) {
			
			Thread.sleep(2000);
			String Month=driver.findElement(By.xpath(month)).getText();
			Thread.sleep(2000);
			String Year=driver.findElement(By.xpath(year)).getText();
			
			int YYYY=Integer.parseInt(Year);
			
			
			String monthyear= Month+" "+Year;
			System.out.println(monthyear);
			
			if(splitDate.equalsIgnoreCase(monthyear)) {
				
				driver.findElement(By.xpath(DDdate)).click();
			}else {
				driver.findElement(By.xpath(next)).click();
				
			}
			
			
//			if(yyyy<YYYY) {
//				driver.findElement(By.xpath(prev));
//				
//			}else {
//				driver.findElement(By.xpath(next)).click();
//				
//				
			}
		}catch(Exception e) {
				System.out.println(e.getMessage());
			}
	
		

		
	}

}
