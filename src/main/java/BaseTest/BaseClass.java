package BaseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import ObjectRepository.CartPage;
import ObjectRepository.LoginPage;
import genericUtility.PropertiesUtilityFile;
import genericUtility.WebDriverUtility;

public class BaseClass {
	public WebDriver driver= null;
	public PropertiesUtilityFile putil = new PropertiesUtilityFile();
	public WebDriverUtility wutil= new WebDriverUtility();
	 @BeforeSuite
	  public void beforeSuite() {
		  Reporter.log("DB Open",true);
	  }
	//@Parameters("Browser")
	 @BeforeClass//(groups= {"smoke","regression"})
	  public void beforeClass() throws Throwable{
		 String Browser= putil.togetDataFromPropertiesFile("Browser");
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
		  Reporter.log("Browser Open",true);
	  }
	 @BeforeMethod//(groups= {"smoke","regression"})
	  public void beforeMethod() throws IOException {
		 
			String Url= putil.togetDataFromPropertiesFile(("URL"));
			String Username= putil.togetDataFromPropertiesFile(("USERNAME"));
			String Password= putil.togetDataFromPropertiesFile(("PASSWORD"));
			driver.manage().window().maximize();
			wutil.waitForPageToLoad(driver);
			driver.get(Url);
			
			LoginPage lp= new LoginPage(driver);
			lp.getUn().sendKeys(Username);
			lp.getPw().sendKeys(Password);
			lp.getLoginbtn().click();
		  Reporter.log("Login",true);
	  }

	  @AfterMethod//(groups= {"smoke","regression"})
	  public void afterMethod() {
		  CartPage cp= new CartPage(driver);
		  cp.getBurgerIcon().click();
		  cp.getLogout().click();
		  Reporter.log("Logout",true);
	  }

	 

	  @AfterClass//(groups= {"smoke","regression"})
	  public void afterClass() {
		  driver.quit();
		  Reporter.log("Close Browser",true);
	  }
	  @AfterSuite//(groups= {"smoke","regression"})
	  public void afterSuite() {
		  Reporter.log("DB Close",true);
	  }
	  
}
