package ninza_hrm;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreateProjectPage;
import com.comcast.crm.objectrepositoryutility.EmployeePage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.ProjectPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class CreateProjectTest extends BaseClass {

	@Test
	public void createProjectTest() throws Throwable {

		String projectName = eLib.getDataFromExcel("ninza_hrm", 1, 1) + jLib.getRandomNumber();
		System.out.println(projectName);
		String projectManager = eLib.getDataFromExcel("ninza_hrm", 1, 2) + jLib.getRandomNumber();
		String value = eLib.getDataFromExcel("ninza_hrm", 1, 3);

		HomePage hp = new HomePage(driver, wlib);
		hp.clickProjects();

		ProjectPage pp = new ProjectPage(driver);
		pp.getCreateProjectButton().click();

		CreateProjectPage cpp = new CreateProjectPage(driver);
		cpp.createProject(projectName, projectManager, value);

		Thread.sleep(1000);
		String actualProjectName = driver.findElement(By.xpath("//table[@class='table table-striped table-hover']/tbody/tr/td[.='"+projectName+"']")).getText();
		//String actualProjectName = cpp.getprovalidatebtn().getText();
		System.out.println("p:"+projectName+" a:"+actualProjectName);
		Assert.assertTrue(projectName.contains(actualProjectName));
		Thread.sleep(5000);
	}

	@Test
	public void CreateEmployeeTest() throws Throwable {
		String name = eLib.getDataFromExcel("ninza_hrm", 4, 1) + jLib.getRandomNumber();
		String email = eLib.getDataFromExcel("ninza_hrm", 4, 2);
		String phone = eLib.getDataFromExcel("ninza_hrm", 4, 3);
		String username = eLib.getDataFromExcel("ninza_hrm", 4, 4) + jLib.getRandomNumber();
		String designation = eLib.getDataFromExcel("ninza_hrm", 4, 5);
		String experience = eLib.getDataFromExcel("ninza_hrm", 4, 6);
		String value = eLib.getDataFromExcel("ninza_hrm", 4, 7);

		EmployeePage hp = new EmployeePage(driver);
		hp.getemployeeBtn().click();

		hp.getaddNewemployeeBtn().click();

		hp.addEmployee(name, email, phone, username, designation, experience, value);

		Thread.sleep(2000);
		String actempname = hp.getEmpvalidate().getText();
		System.out.println("p:"+name+" a:"+actempname);
		Assert.assertTrue(name.contains(actempname));
		Thread.sleep(5000);

	}
}