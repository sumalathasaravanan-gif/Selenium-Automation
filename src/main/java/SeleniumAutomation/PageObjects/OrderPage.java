package SeleniumAutomation.PageObjects;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumAutomation.ReusableComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{


		WebDriver driver;
		
		public OrderPage (WebDriver driver) {
		
		super(driver); 
		this.driver= driver;
		
		PageFactory.initElements(driver, this);
		
		}
		
		@FindBy (css=".cartwrap h3") 
		List<WebElement> cartProducts;
		
		@FindBy (css=".totalRow button")
		
		WebElement submitOrderButton;
		
		@FindBy(css="tr td:nth-child(3)") 
		List<WebElement> orderPageProducts;
		
		public Boolean verifyOrderDisplay (String productName) throws InterruptedException
		{
		Boolean match =orderPageProducts.stream().
		
		anyMatch (ExpectedProduct->ExpectedProduct.getText().equalsIgnoreCase (productName));
		
		return match;
		
		}
		
		}