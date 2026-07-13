package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class dependsOnMethod {
@Test
public void createAcc()
{
	Reporter.log("Account created succesfully",true);
}
@Test (dependsOnMethods = "createAcc")
public void editAcc()
{
	WebDriver driver= new ChromeDriver();
	driver.get("ww.amazon.com");
}
@Test (dependsOnMethods= "editAcc")
public void deleteAcc()
{
	Reporter.log("Account deleted succesfully",true);
}
}