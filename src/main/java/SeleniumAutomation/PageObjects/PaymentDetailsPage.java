package SeleniumAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumAutomation.ReusableComponents.AbstractComponent;

	
	public class PaymentDetailsPage extends AbstractComponent{
		
		WebDriver driver;
		public PaymentDetailsPage (WebDriver driver)
		{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		} 
		@FindBy (css=" [placeholder='Select Country']")
		WebElement countryTextbox;
		
		Object a;
		
		@FindBy (css=".ta-item")
		List<WebElement> DropdownOptions;
		
		@FindBy (css=".action_submit")
		WebElement confirmOrderButtonElement;
		
		public void selectCountry (String countryNameExpected) {
		scroll(0, 700);
		countryTextbox.click();
		countryTextbox.sendKeys(countryNameExpected);
		WebElement CountryNameActual=DropdownOptions.stream().filter (ExpectedResult->ExpectedResult.getText().
				trim().equalsIgnoreCase(countryNameExpected)).findFirst().orElse(null);
		
		waitForElement (CountryNameActual);
		CountryNameActual. click();
		
		} 
		public ConfirmationPage confirmOrder() {
		confirmOrderButtonElement.click();
		ConfirmationPage confirmationPage=new ConfirmationPage(driver);
		return confirmationPage;
		}
}