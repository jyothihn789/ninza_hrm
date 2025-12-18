
package testng_com.crm.genericbaseUtility;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	// create Object
	public DataBaseUtility dLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wlib=new WebDriverUtility();
	public WebDriver driver = null;
	
	public String username;
	public String password;
	

	@BeforeSuite
	public void configBS() throws SQLException {
		System.out.println("=====Connect to DB, Report config====");
		dLib.getDbConnection1();

	}

	// @Parameters("BROWSER")
	@BeforeClass
	
		public void configBC() throws Throwable {
			
			// String BROWSER = Browser;
			String BROWSER = fLib.getDataFromPropertiesFile("browser");
			
			 Map<String, Object> prefs = new HashMap<>();
		        
		        // Disable the password manager and credential services
		        prefs.put("credentials_enable_service", false);
		        prefs.put("profile.password_manager_enabled", false);
		        // This preference specifically helps with the "password compromised" pop-up in newer Chrome versions
		        prefs.put("profile.password_manager_leak_detection", false);

		        // Create ChromeOptions object and set the experimental options (prefs)
		        ChromeOptions options = new ChromeOptions();
		        options.setExperimentalOption("prefs", prefs);


		        System.out.println("==login==");
				String url = fLib.getDataFromPropertiesFile("url");
				username = fLib.getDataFromPropertiesFile("username");
				password = fLib.getDataFromPropertiesFile("password");
				
			if (BROWSER.equals("chrome")) {
				driver = new ChromeDriver(options);
			} else if (BROWSER.equals("firefox")) {
				driver = new FirefoxDriver();
			} else if (BROWSER.equals("edge")) {
				driver = new EdgeDriver();
			}
			
			driver.get(url);
        driver.manage().window().maximize();
		wlib.waitForPageToLoad(driver);
		System.out.println("===Launch the BROWSER===");
		
		

		
	}

	@BeforeMethod
	public void configBM() throws Throwable {
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp( username, password);

	}

	@AfterMethod
	public void configAM() throws InterruptedException {
		System.out.println("==logout==");

		HomePage hp = new HomePage(driver,wlib);
		hp.logout();

	}

	@AfterClass
	public void configAC() {
		System.out.println("====close the BROWSER====");

		driver.quit();

	}

	@AfterSuite
	public void configAS() throws SQLException {
		System.out.println("====close DB,Report backUP");
		dLib.closeDbConnection();

	}

}
