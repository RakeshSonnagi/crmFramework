package Baseutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.LoginPage;

public class Baseclass2 {
	public Fileutility flib = new Fileutility();
	public Excelutility elib = new Excelutility();
	public javautility jlib = new javautility();
	public webDriverutility wlib = new webDriverutility();
	public WebDriver driver = null;
	
	@Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void Bc(String browser) throws IOException
	{
		System.out.println("Before class");
		String BROWSER = browser;
	
		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		
	    }
    }
		@BeforeMethod(groups = {"smokeTest","regressionTest"})
		public void Bm() throws IOException
		{   
			System.out.println("Before method");
			String URL= flib.getDataFromPropertiesFile("url");
			driver.get(URL);
			String USERNAME=flib.getDataFromPropertiesFile("username");
			System.out.println(USERNAME);
			String PASSWORD=flib.getDataFromPropertiesFile("password");
			LoginPage lp = new LoginPage(driver);
			lp.getloginToapp(USERNAME, PASSWORD);
			
		}
		@AfterMethod(groups = {"smokeTest","regressionTest"})
		public void Am() throws InterruptedException
		{
			System.out.println("After method");
			HomePage hp= new HomePage(driver);
			hp.logout();
		}
		@AfterClass(groups = {"smokeTest","regressionTest"})
		public void Ac()
		{
			System.out.println("After class");
			driver.quit();
}
}
