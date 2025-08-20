package Automation.Automation;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class assignment {

	public static String readfile(String filename,String sheetname, int rownumber, int cellnumber) throws IOException {
		
		FileInputStream file=new FileInputStream(filename);
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sheet=wb.getSheet(sheetname);
		XSSFRow row=sheet.getRow(rownumber);
		XSSFCell cell=row.getCell(cellnumber);
		
		String cellValue="";
		if(cell!=null) {
			switch (cell.getCellType()) {
			case STRING:
				 cellValue=cell.getStringCellValue();
				 break;
			case NUMERIC:
				cellValue=String.valueOf(cell.getNumericCellValue());
				break;
			case BOOLEAN:
				cellValue=String.valueOf(cell.getBooleanCellValue());
				break;
			default:
				cellValue="";
			
			}
		}
		
		
		wb.close();
		file.close();
		return cellValue;
		
	}
	
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		String filepath="C://Users//murari.n//Documents//readfile.xlsx";
		
		String username=readfile(filepath,"Sheet1",0,0);
		String password=readfile(filepath,"Sheet1",0,1);
		
		System.out.println("Username: " + username);
        System.out.println("Password: " + password);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(5000);
		
		String userinput="//input[@name='username']";
        String passwordinput="//input[@name='password']";
        String login="//button[text()=' Login ']";
        
        
        driver.findElement(By.xpath(userinput)).sendKeys(username);
        driver.findElement(By.xpath(passwordinput)).sendKeys(password);
        driver.findElement(By.xpath(login)).click();
		
	}

}
