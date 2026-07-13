package Automation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String toReadDataFromExcel(String Sheetname, int Rowno, int Cellno) throws EncryptedDocumentException, IOException
{
	FileInputStream fis1= new FileInputStream("./src/test/resources/Product2.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	String data= wb.getSheet(Sheetname).getRow(Rowno).getCell(Cellno).getStringCellValue();
	return data;
}
public int togetlast(String Sheetname) throws EncryptedDocumentException, IOException
{
	FileInputStream fis1= new FileInputStream("./src/test/resources/Product2.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	Sheet sh= wb.getSheet(Sheetname);
	int count= sh.getLastRowNum();
	return count;
	
}
}
