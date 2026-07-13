package TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class orderOfExecutionTest {
  @Test
  public void tc() {
	  Reporter.log("Tc Executed",true);
  }
  @BeforeMethod
  public void beforeMethod() {
	  Reporter.log("Login",true);
  }

  @AfterMethod
  public void afterMethod() {
	  Reporter.log("Logout",true);
  }

  @BeforeClass
  public void beforeClass() {
	  Reporter.log("Browser Open",true);
  }

  @AfterClass
  public void afterClass() {
	  Reporter.log("Close Browser",true);
  }

  @BeforeTest
  public void beforeTest() {
	  Reporter.log("Pre Condition",true);
  }

  @AfterTest
  public void afterTest() {
	  Reporter.log("Post Condition",true);
  }

  @BeforeSuite
  public void beforeSuite() {
	  Reporter.log("DB Open",true);
  }

  @AfterSuite
  public void afterSuite() {
	  Reporter.log("DB Close",true);
  }

}
