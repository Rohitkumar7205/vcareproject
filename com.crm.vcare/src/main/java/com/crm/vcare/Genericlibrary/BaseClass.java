package com.crm.vcare.Genericlibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;


import objectrepository.HomePage;
import objectrepository.LoginPage;


public class BaseClass {
	public static WebDriver driver;
	Seleniumutility sutil= new Seleniumutility();
	Fileutility f = new Fileutility();

	@BeforeSuite
	public void databaseconnected() {
		Reporter.log("data base is connected", true);
	}

	@BeforeTest
	public void launchBrowser() throws IOException {
		 driver = new ChromeDriver();
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		sutil.maximize(driver);
		sutil.implicityWait(driver);
		
		String URl = f.readdatafromproperty("url");
		sutil.NavigateToApp(driver, URl);
		
		
//		FileUtility file = new FileUtility();
//		String URL = file.readDataFromProperty("url");
//		driver.get(URL);
		Reporter.log("browser is launched ", true);
	}

	@BeforeMethod
	public void loginTOVcare() throws IOException {
		String un = f.readdatafromproperty("username");
		String pwd = f.readdatafromproperty("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToVCare(driver, un, pwd);
		Reporter.log("login sucessfully", true);
	}
	
	@AfterMethod
	public void logoutFromVCare() throws IOException {
		HomePage hp= new HomePage(driver);
		hp.logout(driver);
		Reporter.log("logged out successfullt", true);
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.close();
	}
	@AfterSuite
	public void databaseDisconnected() {
		Reporter.log("data base is disconnected", true);
	}
	
}