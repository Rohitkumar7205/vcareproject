package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vcare.Genericlibrary.Seleniumutility;



public class HomePage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminIcon;

	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;

	@FindBy(linkText = "Organizations")
	private WebElement orgelement;

	@FindBy(linkText = "contacts")
	private WebElement contactelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opporunitieselement;

	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

	public WebElement getAdminIcon() {
		return adminIcon;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContactelement() {
		return contactelement;
	}

	public WebElement getOpporunitieselement() {
		return opporunitieselement;
	}
	public void Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//bussiness logic 
	public void logout(WebDriver driver) {
		HomePage hp= new HomePage(driver);
		WebElement element= hp.getAdminIcon();
		Seleniumutility sutil = new Seleniumutility();
		sutil.MouseHover1(driver, element);
		hp.getSignoutlink().click();
	}

}




