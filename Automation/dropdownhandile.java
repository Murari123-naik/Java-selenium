package Automation.Automation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownhandile {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
		String URL="https://practice.expandtesting.com/dropdown";
		String dropdown="//select[@id='country']";
		
		
		
		driver.get(URL);
		WebElement option=driver.findElement(By.xpath(dropdown));
		Select s=new Select(option);
		s.selectByIndex(5);
		s.selectByVisibleText("Afghanistan");
		s.selectByValue("DZ");
	
		
	}

}
