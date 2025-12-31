package objectrepository;

import java.net.http.WebSocket;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class organizationPage {
	//decleration
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement plusIcon;
	
	@FindBy(name="accountname")
	private WebElement orgname;
	
	@FindBy(name="industry")
	private WebElement industry;
	
	@FindBy(id="phone")
	private WebElement phoneno;
	
	@FindBy(name="ship_street")
	private WebElement shipaddress;
	
	

	@FindBy(id="email1")
	private WebElement emailid;
	
	@FindBy(name="bill_street")
	private WebElement billaddress;
	
	@FindBy(name="ship_street")
	private WebElement shipstreet;
	
	@FindBy(name ="bill_city")
	private WebElement billcity;
	
	@FindBy(name="ship_city")
	private WebElement shipcity;
	
	@FindBy(id="bill_state")
	private WebElement billstate;
	
	
	@FindBy(id="ship_state")
	private WebElement shipstate;
	
	@FindBy(xpath="//input[@name='website']")
	private WebElement website;
	
	public WebElement getWebsite() {
		return website;
	}

	

	@FindBy(id="bill_code")
	private WebElement billcode;
	
	@FindBy(id="ship_code")
	private WebElement shipcode;
	
	@FindBy(id="bill_country")
	private WebElement billcountry;
	
	@FindBy(id="ship_country")
	private WebElement shipcountry;
	
	@FindBy(name="description")
	private WebElement description;
	
	@FindBy(xpath="//input[@value='  Save  ']")
	private WebElement save;
	
	@FindBy(xpath="//input[@value='  Cancel  ']")
	private WebElement canecl;
	
	//initilization
	public organizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}

	public WebElement getPlusIcon() {
		return plusIcon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getIndustry() {
		return industry;
	}

	public WebElement getPhoneno() {
		return phoneno;
	}

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShipstreet() {
		return shipstreet;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShipcity() {
		return shipcity;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	public WebElement getBillcode() {
		return billcode;
	}

	public WebElement getShipcode() {
		return shipcode;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement getCanecl() {
		return canecl;
	}

	public WebElement getWebsite1() {
		
		return website;
	}

	
	public WebElement getShipaddress() {
		return shipaddress;
	}
	

	
	
	
	
	
	

}
