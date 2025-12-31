package com.crm.Vcare.Oraganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.vcare.Genericlibrary.BaseClass;
import com.crm.vcare.Genericlibrary.Fileutility;
import com.crm.vcare.Genericlibrary.Listenerimplementation;
import com.crm.vcare.Genericlibrary.Seleniumutility;

import objectrepository.HomePage;
import objectrepository.organizationPage;

@Listeners(Listenerimplementation.class)

public class CreateOrganization extends BaseClass {
	@Test
	public void createorg() throws EncryptedDocumentException, IOException {

		HomePage hp = new HomePage(driver);
		hp.getOrgelement().click();
		organizationPage op = new organizationPage(driver);
		op.getPlusIcon().click();

		Fileutility file = new Fileutility();
		String name = file.readDataFromExcelStringValue("VCareProject", 1, 1);
		op.getOrgname().sendKeys(name);

		op.getPhoneno().sendKeys("9876543210");

		String email = file.readDataFromExcelStringValue("VCareProject", 1, 3);
		op.getEmailid().sendKeys(email);

		String billaddress = file.readDataFromExcelStringValue("VCareProject", 1, 4);
		op.getBilladdress().sendKeys(billaddress);

		String shipingaddress = file.readDataFromExcelStringValue("VCareProject", 1, 5);
		op.getShipaddress().sendKeys(shipingaddress);

		String billstate = file.readDataFromExcelStringValue("VCareProject", 1, 6);
		op.getBillstate().sendKeys(billstate);

		String shippingState = file.readDataFromExcelStringValue("VCareProject", 1, 7);
		op.getShipstate().sendKeys(shippingState);

		String billcity = file.readDataFromExcelStringValue("VCareProject", 1, 8);
		op.getBillcity().sendKeys(billcity);

		String shippingCity = file.readDataFromExcelStringValue("VCareProject", 1, 9);
		op.getShipcity().sendKeys(shippingCity);

		String description = file.readDataFromExcelStringValue("VCareProject", 1, 10);
		op.getDescription().sendKeys(description);

		String billingcountry = file.readDataFromExcelStringValue("VCareProject", 1, 11);
		op.getBillcountry().sendKeys(billingcountry);

		String shippingcountry = file.readDataFromExcelStringValue("VCareProject", 1, 12);
		op.getShipcountry().sendKeys(shippingcountry);

		String website = file.readDataFromExcelStringValue("VCareProject", 1, 14);
		op.getWebsite().sendKeys(website);
		WebElement address = op.getIndustry();

		String type = file.readDataFromExcelStringValue("VCareProject", 1, 11);
		Seleniumutility sutil = new Seleniumutility();
		sutil.SelectByVisibletext(address, type);

		op.getSave().click();

		String ActualOrgname = driver
				.findElement(By.xpath("//span[text()='[ ACC9 ] " + name + " -  Organization Information']"))
				.getTagName();
		String expectedOrgname = "[ ACC9 ] qspd - Organization Information";

		SoftAssert s = new SoftAssert();
		s.assertEquals(ActualOrgname, expectedOrgname);
		s.assertAll();

	}

}
