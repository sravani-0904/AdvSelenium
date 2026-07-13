package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion {
@Test
public void login()
{
	String expTitle="Facebook";
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	String actTitle = driver.getTitle();
	Assert.assertEquals(expTitle, actTitle);
	System.out.println("hi");
}
}
