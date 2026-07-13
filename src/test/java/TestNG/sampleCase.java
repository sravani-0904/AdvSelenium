package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class sampleCase {

@Test (priority=-1)
public void apple()
{
	Reporter.log("apple",true);
}
@Test
public void Banana()
{
	Reporter.log("Banana",true);
}
@Test(priority=-1)
public void kiwi()
{
	Reporter.log("kiwi", true);
}
@Test
public void Grapes()
{
	Reporter.log("Grapes",true);
}
}