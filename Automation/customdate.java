package Automation.Automation;
	import java.time.Month;
	import java.util.HashMap;
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	
	public class customdate {
		static WebDriver driver;
		static String year = "2027";
		static String month = "October";
		static String date = "24";
		
		public static void main(String[] args) throws InterruptedException {
			
			driver = new ChromeDriver();
			driver.get("https://www.hyrtutorials.com/");
			driver.manage().window().maximize();
			Thread.sleep(5000);
			WebElement seleniumPractice = driver.findElement(By.xpath("//a[text()='Selenium Practice']"));
			Actions actions = new Actions(driver);
			actions.moveToElement(seleniumPractice).perform();
			Thread.sleep(5000);
			WebElement xpathPractice = driver.findElement(By.xpath("//a[text()='Calendars Practice']"));
			xpathPractice.click();
			Thread.sleep(5000);
			WebElement calendar = driver.findElement(By.xpath("//img[@title='Calendar-icon']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);",calendar);
			Thread.sleep(5000);
			calendar.click();
			selectYear(year,js);
			selectMonth(month);
			selectDate(date);
		}
		public static void selectYear(String year,JavascriptExecutor js) throws InterruptedException
		{
			while(true)
			{
				WebElement act_year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']"));
				String actualYear = act_year.getText();
			    int temp1 = Integer.parseInt(year);
			    int temp2 = Integer.parseInt(actualYear);
			    
			    System.out.println(temp1+" "+temp2);
			    
			    if(temp1>temp2)
			    {
			    	WebElement next = driver.findElement(By.xpath("//a[@title='Next']"));
			    	
			    	js.executeScript("arguments[0].click();", next);
			    }
			    else if(temp1<temp2)
			    {
			    	WebElement prev = driver.findElement(By.xpath("//a[@title='Prev']/span[text()='Prev']"));
			    	
			    	js.executeScript("arguments[0].click();", prev);
			    }
			    else
			    {
			    	return;
			    }
			    	
			}
		}
			
			public static void selectMonth(String month)
			{
				while(true)
				{
					WebElement actualMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
					String mon = actualMonth.getText();
					WebElement next = driver.findElement(By.xpath("//a[@title='Next']"));
					WebElement prev = driver.findElement(By.xpath("//a[@title='Prev']/span[text()='Prev']"));
					
					Month actualMon = fetch_Method(mon);
					Month expectedMon = fetch_Method(month);
					
					if(actualMon.compareTo(expectedMon)>0)
					{
						prev.click();
					}
					else if(actualMon.compareTo(expectedMon)<0)
					{
						next.click();
					}
					else
					{
						break;
					}
					
				}
			}
		
			
			public static Month fetch_Method(String exp_month)
			{
				HashMap<String,Month> mon = new HashMap<>();
				
				mon.put("January", Month.JANUARY);
				mon.put("February", Month.FEBRUARY);
				mon.put("March", Month.MARCH);
				mon.put("April", Month.APRIL);
				mon.put("May", Month.MAY);
				mon.put("June", Month.JUNE);
				mon.put("July", Month.JULY);
				mon.put("August", Month.AUGUST);
				mon.put("September", Month.SEPTEMBER);
				mon.put("October",Month.OCTOBER);
				mon.put("November", Month.NOVEMBER);
				mon.put("December", Month.DECEMBER);
				
				return mon.get(exp_month);
			}
			
			public static void selectDate(String date)
			{
				String xpath = "//a[@class='ui-state-default' and text()='"+date+"']";
				WebElement actualDate = driver.findElement(By.xpath(xpath));
				actualDate.click();
			}
	
	
	




}


