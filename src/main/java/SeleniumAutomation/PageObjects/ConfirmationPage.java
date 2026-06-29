package SeleniumAutomation.PageObjects;


 import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.WebElement;
 import org.openqa.selenium.support.FindBy;
 import org.openqa.selenium.support.PageFactory;
 import SeleniumAutomation.ReusableComponents.AbstractComponent;

 public class ConfirmationPage extends AbstractComponent{

	public ConfirmationPage (WebDriver driver) { 
	super (driver);
	PageFactory.initElements (driver, this);
	}
	// TODO Auto-generated constructor stub

	@FindBy (css=".hero-primary")

	WebElement messageElement;

	//String confirmMessage= this.messageElement.getText();

	public String getConfirmationMessage() {

		return messageElement.getText();
	}
	}