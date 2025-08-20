package Automation.Automation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.osgl.xls.ExcelReader;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcel {

	
	public static String getCellValue(String filepath, String Sheetname,int rownum,int colnum) throws IOException {
	
		FileInputStream	file = new FileInputStream(filepath);
		XSSFWorkbook workbook = new XSSFWorkbook(file);
	    XSSFSheet sheet=workbook.getSheet(Sheetname);
	    XSSFRow row=sheet.getRow(rownum);
	    XSSFCell cell= row.getCell(colnum);
	
	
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
	
	workbook.close();
	file.close();
	return cellValue;
	

}
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String filePath = "C://Users//murari.n//Documents//readexcel1.xlsx";
		
        String username = getCellValue(filePath, "Sheet1", 0, 0);
        
        String password = getCellValue(filePath, "Sheet1", 0, 1);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        
        
        
        String userinput="//input[@name='username']";
        String passwordinput="//input[@name='password']";
        String login="//button[text()=' Login ']";
        
        
        driver.findElement(By.xpath(userinput)).sendKeys(username);
        driver.findElement(By.xpath(passwordinput)).sendKeys(password);
        driver.findElement(By.xpath(login)).click();
		

	}
	
}
