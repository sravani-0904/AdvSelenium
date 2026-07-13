package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
@Test(enabled = false)
public void True()
{
	Reporter.log("Case missed",true);
}
@Test(enabled = true)
public void False()
{
	Reporter.log("Case is executed",true);
}
}
