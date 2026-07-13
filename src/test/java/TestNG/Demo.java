package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Demo {
@Test
public void login()
{
	String expTitle="Facebook";
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	String actTitle = driver.getTitle();
	
	SoftAssert soft = new SoftAssert();
	soft.assertEquals(actTitle,expTitle);
	System.out.println("Step1");
	System.out.println("Step2");
	soft.assertAll();
	
}
}
