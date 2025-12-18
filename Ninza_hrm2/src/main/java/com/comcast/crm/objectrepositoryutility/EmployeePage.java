package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class EmployeePage extends WebDriverUtility{
	public WebDriverUtility wlib=new WebDriverUtility();
	
	WebDriver driver;

	public EmployeePage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//ul[@class=\"list-unstyled components\"]/li/a[.='Employees']")
	private WebElement employeeBtn;
	
	@FindBy(xpath="//button[@class=\"btn btn-success\"]")
	private WebElement addNewemployeeBtn;
	
	@FindBy(xpath="//label[text()='Name*']/parent::div/input")
	private WebElement nameEdt;
	
	@FindBy(xpath="//label[text()='Email*']/following-sibling::input")
	private WebElement emailEdt;
	
	@FindBy(xpath="//label[text()='Phone*']/following-sibling::input")
	private WebElement phoneEdt;
	
	@FindBy(xpath="//label[text()='Username*']/following-sibling::input")
	private WebElement usernameEdt;
	
	@FindBy(xpath="//label[text()='Designation*']/following-sibling::input")
	private WebElement designationnameEdt;
	

	@FindBy(xpath = "//label[text()='Experience*']/following-sibling::input")
	private WebElement experienceEdt;
	
	@FindBy(xpath = "//label[text()=' Project*']/parent::div/select[@name='project']")
	private WebElement projectDD;
	
	@FindBy(xpath = "//input[@class='btn btn-success']")
	private WebElement addBtn;
	
	@FindBy(xpath = "(//table[@class='table table-striped table-hover']/tbody/tr/td[3])[1]")
	private WebElement Empvalidate;
	
	
	public WebElement getEmpvalidate() {
		return Empvalidate;
	}

	public WebElement getemployeeBtn() {
		return employeeBtn;
	}
	
	public WebElement getaddNewemployeeBtn() {
		return addNewemployeeBtn;
	}
	
	public WebElement getnameEdt() {
		return nameEdt;
	}
	

	public WebElement getemailEdt() {
		return emailEdt;
	}

	public WebElement getphoneEdt() {
		return phoneEdt;
	}
	
	public WebElement getusernameEdt() {
		return usernameEdt;
	}
	public WebElement getdesignationnameEdt() {
		return designationnameEdt;
	}
	public WebElement getexperienceEdt() {
		return experienceEdt;
	}
	

	public WebElement getaddBtn() {
		return addBtn;
	}
	
   
	public void addEmployee(String name,String email,String phone,String username,String designation,String experience,String value) {
		nameEdt.sendKeys(name);
		emailEdt.sendKeys(email);
		 phoneEdt.sendKeys(phone);
		 usernameEdt.sendKeys(username);
		 designationnameEdt.sendKeys(designation);
		 experienceEdt.sendKeys(experience);
		 wlib.select(projectDD,value);
		 wlib.clickUsingJS(driver, addBtn);
		
		 
	}
	
	
}

