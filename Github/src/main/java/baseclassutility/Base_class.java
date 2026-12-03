package baseclassutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import practice.objectRepository.LoginPage;

import practice.genericUtility.*;


import practice.genericUtility.File_Utility;

public class Base_class {
	public File_Utility fLib=new File_Utility();
	
	 public WebDriver driver = null;
	 public static WebDriver sdriver = null;

	@BeforeSuite
	public void configBS() {
		System.out.println("===Connect to DB , Report Config===");
	}
	
	@BeforeClass
	public void configBC() throws IOException {
		System.out.println("==Launch The BROWSER==");
		System.out.println("Launch the Browser");
		String browser=fLib.getDataFromPropertiesFile("browser");
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver=driver;
	}
	
	
	
	@BeforeMethod
	public void configBM() throws IOException {
		System.out.println("=Login=");
		String url=fLib.getDataFromPropertiesFile("url");
		String username=fLib.getDataFromPropertiesFile("Username");
		String password=fLib.getDataFromPropertiesFile("Password");
		//LoginPage lp=new LoginPage(driver);
		//lp.loginToapp(url,username, password);
		}
	
	
	
	@AfterMethod
	public void configAM() {
		System.out.println("=Logout=");
		
	}
	
	
	@AfterClass
	public void configAC() {
		System.out.println("==Close The BROWSER==");
	}
	
	@AfterSuite
	public void configAS() {
		System.out.println("===Close Db , Report backUP==="); 
	}
	
	
}
