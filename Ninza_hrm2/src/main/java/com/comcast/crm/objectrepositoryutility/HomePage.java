
package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class HomePage {
	WebDriver driver;
WebDriverUtility wlib;
	public HomePage(WebDriver driver,WebDriverUtility wlib) {
		this.driver = driver;
		this.wlib=wlib;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//ul[@class='list-unstyled components']/li/a[.='Projects']")
	private WebElement projectLink;

	@FindBy(xpath = "(//*[local-name()='svg'])[4]")
	private WebElement logout;
	
	@FindBy(xpath = "(//*[local-name()='svg'])[1]")
	private WebElement home;

	public WebElement getHome() {
		return home;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getprojectLink() {
		return projectLink;
	}

	public void clickProjects() {
		projectLink.click();
	}

	public void logout() throws InterruptedException {
		Thread.sleep(3000);
		home.click();
		Thread.sleep(3000);
		logout.click();
		
//		try {
//			logout.click();
//		} catch (Exception e) {
//			// fallback if normal click fails (SVG issue)
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].click();", logout);
		
		//wlib.clickUsingJS(driver, logout);

		}

	}

