package Automation.Automation;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeexcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file=new FileInputStream("C://Users//murari.n//Documents//writefile.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(file);
		
		XSSFSheet sheet=wb.getSheet("Sheet1");
		
		XSSFRow row=sheet.getRow(0);
		
		if(row==null) 
			row=sheet.createRow(0);
			
			XSSFCell cell= row.createCell(0);
			
			cell.setCellValue("helloworld");
			
			System.out.println(cell);
			
		FileOutputStream fos=new FileOutputStream("C://Users//murari.n//Documents//writefile.xlsx");
		
		wb.write(fos);
		wb.close();
		fos.close();
		
		

	}

}
