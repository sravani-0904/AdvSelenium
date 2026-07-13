package DataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class propertiesFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
FileInputStream fis= new FileInputStream("./src/test/resources/CommonData.properties");
Properties p= new Properties();
p.load(fis);
String Browser= p.getProperty("Browser");
String URL= p.getProperty("URL");
String USERNAME= p.getProperty("USERNAME");
String PASSWORD= p.getProperty("PASSWORD");
WebDriver driver = null;
if (Browser.equals("Edge"))
{
	driver= new EdgeDriver();
}
else if(Browser.equals("Firefox"))
{
	driver = new FirefoxDriver();
}
else if (Browser.equals("Chrome"))
{
	driver= new ChromeDriver();
	
}
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get(URL);
driver.findElement(By.id("user-name")).sendKeys(USERNAME);
driver.findElement(By.id("password")).sendKeys(PASSWORD);
driver.findElement(By.id("login-button")).click();
System.out.println(Browser);






	}

}
