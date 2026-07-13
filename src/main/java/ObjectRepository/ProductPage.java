package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	private WebElement prodname;
	@FindAll({@FindBy(xpath=("//div[text()='Sauce Labs Bike Light']")),@FindBy(id="item_0_title_link")})
	private WebElement prodname2;
@FindBy(xpath="//button[text()='Add to cart']")
private WebElement addtocartbutton;
@FindBy(className = "shopping_cart_link")
private WebElement carticon;
@FindBy(id="back-to-products")
private WebElement backtoProducts;
public WebElement getBacktoProducts() {
	return backtoProducts;
}
public WebElement getProdname() {
	return prodname;
}
public WebElement getProdname2() {
	return prodname2;
}
public WebElement getAddtocartbutton() {
	return addtocartbutton;
}
public WebElement getCarticon() {
	return carticon;
}


}
