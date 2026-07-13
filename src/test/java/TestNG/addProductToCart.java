package TestNG;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Automation.ExcelUtility;
import BaseTest.BaseClass;
import ObjectRepository.CartPage;
import ObjectRepository.ProductPage;

public class addProductToCart extends BaseClass{
@Test(groups= "smoke")

public void toAddProdTest() throws IOException, Throwable{
	ExcelUtility eutil= new ExcelUtility();
	String prodname= eutil.toReadDataFromExcel("Product", 1, 2);
	//add product
	ProductPage pp= new ProductPage(driver);
	CartPage cp= new CartPage(driver);
	pp.getProdname().click();
	pp.getAddtocartbutton().click();
	pp.getCarticon().click();
	//validation
	String cartItem= cp.getInventitems().getText();
	Assert.assertEquals(prodname, cartItem);
	System.out.println("pass");
	//if (cartItem.equals(prodname))
	//{
		//System.out.println("Pass");
	//}
	//else {
		//System.out.println("Fail");
	//}
}
}
