package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//decleration
	@FindBy(name="user_name")
	private WebElement untx;
	
	@FindBy(name="user_password")
	private WebElement pwtx;
	
	@FindBy(id="submitButton")
	private WebElement lg;
	

	
	//initilization
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}

	//utilization
	public WebElement getUntx() {
		return untx;
	}

	public WebElement getPwtx() {
		return pwtx;
	}

	public WebElement getLg() {
		return lg;
	}
	
//business logic
	public void loginToVCare(WebDriver driver , String un , String PWD) {
		LoginPage lp = new LoginPage(driver);
		lp.getUntx().sendKeys(un);
		lp.getPwtx().sendKeys(PWD);
		lp.getLg().click();
	}
	
	
	
}