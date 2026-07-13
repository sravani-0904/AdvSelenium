package TestCases_self;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.WebDriverUtility;
import ObjectRepository.CartPage;
import ObjectRepository.LoginPage;
import ObjectRepository.ProductPage;

public class loginPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		FileInputStream fis= new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop= new Properties();
		prop.load(fis);
		String Browser= prop.getProperty("Browser");
		String Url= prop.getProperty("URL");
		String Username= prop.getProperty("USERNAME");
		String Password= prop.getProperty("PASSWORD");
	    WebDriver driver=null;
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
	    WebDriverUtility wu= new WebDriverUtility();
	    wu.waitForPageToLoad(driver);
	    wu.waitForVisibiliyOfElement(driver);
	    LoginPage lp= new LoginPage(driver);
	    ProductPage pp= new ProductPage(driver);
	    CartPage cp= new CartPage(driver);
	    driver.get(Url);
	    lp.getUn().sendKeys(Username);
	    lp.getPw().sendKeys(Password);
	    lp.getLoginbtn().click();
	    pp.getProdname().click();
	    pp.getAddtocartbutton().click();
	    pp.getBacktoProducts().click();
	   pp.getProdname2().click();
	   pp.getAddtocartbutton().click();
	   Thread.sleep(4000);
	    pp.getCarticon().click();
	    String Productname= cp.getInventitems().getText();
	    System.out.println(Productname);
	    

	}

}
