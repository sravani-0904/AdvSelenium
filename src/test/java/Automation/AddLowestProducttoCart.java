package Automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AddLowestProducttoCart {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
FileInputStream fis= new FileInputStream("./src/test/resources/CommonData.properties");
Properties p= new Properties();
p.load(fis);
String Browser= p.getProperty("Browser");
String URL= p.getProperty("URL");
String USERNAME= p.getProperty("USERNAME");
String PASSWORD= p.getProperty("PASSWORD");

WebDriver driver = null;
if (Browser.equals("Chrome"))
{
	driver= new ChromeDriver();
	
}
else if (Browser.equals("FireFox"))
{
	driver= new FirefoxDriver();
}
else if (Browser.equals("Edge"))
{
	driver= new EdgeDriver();
	
}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(URL);
	driver.findElement(By.id("user-name")).sendKeys(USERNAME);
	driver.findElement(By.id("password")).sendKeys(PASSWORD);
	driver.findElement(By.id("login-button")).click();
	Thread.sleep(2000);
	FileInputStream fis2= new FileInputStream("./src/test/resources/Product2.xlsx");
	Workbook wb= WorkbookFactory.create(fis2);
	Sheet s= wb.getSheet("Product");
	//Add a product and check the added product
	Row r= s.getRow(1);
	String Product= r.getCell(2).getStringCellValue();
	driver.findElement(By.xpath("//div[text()='"+Product+"']")).click();
	driver.findElement(By.id("add-to-cart")).click();
	driver.findElement(By.id("back-to-products")).click();
	// System.out.println(Product);
	//if (Product.equals(AddedItem))
	
	//{
		//System.out.println("Pass");
	//}
	//else System.out.println("Fail");


	//add lowest price item to cart and validate
	driver.findElement(By.className("product_sort_container")).click();
	driver.findElement(By.xpath("//option[text()='Price (low to high)']")).click();
	Row r2= s.getRow(4);
	String LowestItem= r2.getCell(3).getStringCellValue();
	driver.findElement(By.xpath("//div[text()='"+LowestItem+"']")).click();
	driver.findElement(By.id("add-to-cart")).click();
	driver.findElement(By.className("shopping_cart_link")).click();
	String AddedItem=driver.findElement(By.className("inventory_item_name")).getText();
	System.out.println(AddedItem);
	if (Product.equals(AddedItem))
		
		{
			System.out.println("Item added is not the lowest price");
		}
		else if (LowestItem.equals(AddedItem))
		{
			System.out.println("Item addded is the Lowest Price");
		}
	}
}
