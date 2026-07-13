package DataDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
FileInputStream fis1= new FileInputStream("./src/test/resources/Product2.xlsx");
Workbook wb= WorkbookFactory.create(fis1);
Sheet sh = wb.getSheet("Product");
Row row = sh.getRow(1);
Row row2 = sh.getRow(4);
String Prodname = row.getCell(2).getStringCellValue();
System.out.println(Prodname);
String SortOption = row2.getCell(1).getStringCellValue();
System.out.println(SortOption);



	}

}
