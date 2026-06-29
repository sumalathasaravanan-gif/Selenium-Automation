package SeleniumAutomation.PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import SeleniumAutomation.ReusableComponents.AbstractComponent;
public class LandingPage extends AbstractComponent{

	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		@FindBy(id="userEmail")
		WebElement userEmail;
		
		@FindBy(id="userPassword")
		WebElement userPassword;
		
		@FindBy(id="login")
		WebElement submit;
		
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMessageElement;
	public ProductCatalogue loginApplication (String email, String password) throws InterruptedException
	{
	userEmail.sendKeys(email);
	userPassword.sendKeys(password);
	waitForElement(submit);
	submit.click();
	
	//Thread.sleep(1000);
	// ((JavascriptExecutor) driver)
	//.executeScript("arguments[0].click();", submit);
	ProductCatalogue productCatalogue =new ProductCatalogue(driver);
	return productCatalogue;
	}

	public String getErrorMessage() {
	waitForElement(errorMessageElement);	
	return errorMessageElement.getText();	
	} 
	void goTo() {
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	
	}
	
	}
		
	
