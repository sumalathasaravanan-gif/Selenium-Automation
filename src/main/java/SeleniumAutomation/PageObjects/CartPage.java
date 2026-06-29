package SeleniumAutomation.PageObjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import SeleniumAutomation.ReusableComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartWrap h3")
	List<WebElement> cartProducts;
	@FindBy(css = ".totalRow button")
	WebElement submitOrderButton;

	public Boolean verifyCartProducts(String productName) throws InterruptedException {
		Boolean match = cartProducts.stream()
				.anyMatch(ExpectedProduct -> ExpectedProduct.getText().equalsIgnoreCase(productName));

		return match;
	}

	public PaymentDetailsPage checkoutPage() {
		scroll(0, 800);
		waitForElement(submitOrderButton);
		submitOrderButton.click();
		PaymentDetailsPage paymentDetailsPage = new PaymentDetailsPage(driver);
		return paymentDetailsPage;
	}

}
