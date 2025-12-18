package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateProjectPage extends WebDriverUtility{
	WebDriver driver;
	public WebDriverUtility wlib=new WebDriverUtility();
	public CreateProjectPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Project']")
	private WebElement createLink;

	@FindBy(name = "projectName")
	private WebElement projectLink;

	@FindBy(name = "createdBy")
	private WebElement createbyLink;

	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement addProjectbtn;
	
	@FindBy(xpath="//div[@class='form-group']/label[@class='col-form-label']/parent::div/select")
	private WebElement statusLink;
	
	@FindBy(xpath="(//table[@class='table table-striped table-hover']/tbody/tr/td)[2]")
	private WebElement provalidatebtn;
	
	

	public WebElement getcreateLink() {
		return createLink;
	}

	public WebElement getprojectLink() {
		return projectLink;
	}

	public WebElement getcreatebyLink() {
		return createbyLink;
	}

	public WebElement getaddProjectLink() {
		return addProjectbtn;
	}
	
	public WebElement getstatusLink() {
		return statusLink;
	}
	public WebElement  getprovalidatebtn() {
		return  provalidatebtn;
	}

	public void createProject(String ProjectName, String ProjectManager,String value) {
		projectLink.sendKeys(ProjectName);
		createbyLink.sendKeys(ProjectManager);

		wlib.select(statusLink, value);
		
		addProjectbtn.click();
		
	
		
		

	}

}
