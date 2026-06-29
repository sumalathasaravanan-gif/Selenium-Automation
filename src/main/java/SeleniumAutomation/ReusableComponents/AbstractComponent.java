package SeleniumAutomation.ReusableComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumAutomation.PageObjects.CartPage;
import SeleniumAutomation.PageObjects.OrderPage;

import java.time.Duration;
public class AbstractComponent {

		WebDriver driver;
		
	public AbstractComponent(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements (driver, this);
		} 
	
		@FindBy(css="[routerlink='cart']")
		WebElement cartElement;
		@FindBy(css="[routerlink='myorders']")
		WebElement orderHeaderElement;
		
		public void scroll(int x, int y) {
		JavascriptExecutor js= (JavascriptExecutor)driver; js.executeScript("window.scrollBy(arguments[0], arguments[1]);",x,y);
}
		
		public OrderPage goToOrdersPage(){
		orderHeaderElement.click();
		OrderPage orderPage=new OrderPage(driver);	
		return orderPage;
		}
		public void waitForElementToAppear (By findBy) {
		
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		}
		public void waitForElement (WebElement waitElement) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(waitElement));
		}
		public CartPage goToCartPage() {
		cartElement.click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
		
		}
		
		public Actions actionsClass() {
		Actions a =new Actions (driver);
		return a;

 }


}