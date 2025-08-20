package Automation.Automation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readcellvalue {
	
public static void main(String[]args) throws IOException {
		
		FileInputStream file=new FileInputStream("C://Users//murari.n//Documents//readfile.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sheet=wb.getSheet("Sheet1");
		XSSFRow row=sheet.getRow(0);
		XSSFCell cell=row.getCell(1);
		
		
		XSSFCell cellvalue=sheet.getRow(0).getCell(0);
		XSSFCell cellvalue2=sheet.getRow(0).getCell(1);
		
		System.out.println(cellvalue);
		System.out.println(cellvalue2);

}

}
