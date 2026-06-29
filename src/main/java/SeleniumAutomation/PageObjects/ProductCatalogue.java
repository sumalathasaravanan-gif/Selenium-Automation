package SeleniumAutomation.PageObjects;

import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support. FindBy;
import org.openqa.selenium.support.PageFactory;
import SeleniumAutomation. ReusableComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{

		WebDriver driver;
		public ProductCatalogue (WebDriver driver) {
		super (driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
		
		@FindBy(css=".col-lg-4")
		List<WebElement> productsList;
		
		By pageLoadBy=By.xpath("//h3[text()='Automation']");
		By productsBy=By.cssSelector(".col-lg-4");
		By addToCartBy=By.cssSelector(".card-body button:nth-child(4)");
		By toastMessage=By.cssSelector("#toast-container");
	
		public List<WebElement> getProductsList()
		
		{
			waitForElementToAppear (pageLoadBy);
			scroll(0,50);
			waitForElementToAppear (productsBy);
			return productsList;
		}
		public WebElement getProductByName(String productName ) {
	
			WebElement prod= getProductsList().stream().filter(product->product.findElement(By.tagName("b")).
			getText().equals(productName)).findFirst().orElse (null);
	
		return prod;
	
		}
		
		
		
		public void addProductToCart(String productName) {	
		WebElement prod=getProductByName (productName);	
		prod.findElement(addToCartBy).click();
		}
		public void checkout() throws InterruptedException {
		waitForElementToAppear (toastMessage);
		Thread.sleep(4000);
		}		
		}