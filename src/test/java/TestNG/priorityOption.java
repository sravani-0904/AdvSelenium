package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class priorityOption {
@Test(priority=5)
public void Zebra()
{
	Reporter.log("Zebra", true);
}
@Test(priority=-1)
public void Elephant()
{
	Reporter.log("Elephant", true);
}
@Test(priority=2)
public void Tiger()
{
	Reporter.log("Tiger", true);
}
@Test
public void Lion()
{
	Reporter.log("Lion", true);
}
@Test (priority=-2,invocationCount=3,threadPoolSize=2)
public void Mouse()
{
	Reporter.log("Mouse",true);
}
}
