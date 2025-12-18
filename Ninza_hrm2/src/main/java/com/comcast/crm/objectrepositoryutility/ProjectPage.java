package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	WebDriver driver;
	
	@FindBy(xpath = "//span[.='Create Project']")
	private WebElement createProjectButton;
	
	
	public ProjectPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	public WebElement getCreateProjectButton() {
		return createProjectButton;
	}


	public void setCreateProjectButton(WebElement createProjectButton) {
		this.createProjectButton = createProjectButton;
	}

		
		
	
}
