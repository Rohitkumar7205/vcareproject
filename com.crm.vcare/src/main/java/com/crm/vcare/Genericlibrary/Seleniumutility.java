package com.crm.vcare.Genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Seleniumutility {
	/**
	 * 
	 * @param driver
	 */
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
/**
 * 
 * @param driver
 */
	public void implicityWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	/**
	 * 
	 * @param driver
	 * @param u
	 */
	public void NavigateToApp(WebDriver driver, String u) {
		driver.get(u);
		
	}
/**
 * 
 * @param driver
 * @param element
 */
	public void MouseHover1(WebDriver driver, WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element).perform();
	}
	/**
	 * 
	 * @param driver
	 */
	public void closedBroswer(WebDriver driver) {
		driver.quit();
	}
	/**
	 * 
	 * @param address
	 * @param text
	 */
	public void SelectByVisibletext(WebElement address , String text) {
		Select s= new Select(address);
		s.selectByVisibleText(text);
				
}
}


