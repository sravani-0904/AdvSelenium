package Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepository.CartPage;
import ObjectRepository.LoginPage;
import ObjectRepository.ProductPage;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();// launch the Browser
driver.manage().window().maximize();// maximize the browser
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// implicit wait
driver.get("https://www.saucedemo.com/");// launch the browser
Thread.sleep(2000);
//LoginPage
LoginPage lp= new LoginPage(driver);
lp.getUn().sendKeys("standard_user");
lp.getPw().sendKeys("secret_sauce");
lp.getLoginbtn().click();
//ProductAdding
CartPage cp= new CartPage(driver);
ProductPage pp =new ProductPage(driver);
pp.getProdname().click();
pp.getAddtocartbutton().click();
pp.getCarticon().click();
//validation
String ProductName= cp.getInventitems().getText();
if(ProductName.equals("Sauce Labs Backpack"))
{
	System.out.println("Pass");
}
else {
	System.out.println("Fail");
}
cp.getBurgerIcon().click();
cp.getLogout().click();
//Thread.sleep(10000);
//driver.findElement(By.id("remove")).click();
//driver.findElement(By.className("product_sort_container")).click();

	}

}

