package Automation;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FBScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://www.facebook.com/");
TakesScreenshot tcs= (TakesScreenshot) driver;
File scr= tcs.getScreenshotAs(OutputType.FILE);
File dest = new File("./Screenshot/facebook.png");
FileHandler.copy(scr,dest);
driver.quit();
	}

}