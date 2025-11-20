package Baseutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.utilityclassobject;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.LoginPage;

public class Baseclass {

	public Fileutility flib = new Fileutility();
	public Excelutility elib = new Excelutility();
	public javautility jlib = new javautility();
	public webDriverutility wlib = new webDriverutility();

	public WebDriver driver = null;
	public static  WebDriver sdriver=null;

//	@Parameters({"browser"})
	@BeforeClass(alwaysRun = true)
	public void Bc(/*@Optional("Chrome") String browser*/) throws IOException, InterruptedException {
		System.out.println("Before class");
		Thread.sleep(2000);
		String BROWSER = flib.getDataFromPropertiesFile("browser");

		if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();

		}
		else
		{
			driver=new ChromeDriver();
		}
		sdriver= driver;
		utilityclassobject.setDriver(driver);
         wlib.waitForPageLoad(driver);
}

	@BeforeMethod(alwaysRun = true)
	public void Bm() throws IOException, InterruptedException {
		System.out.println("Before method");
		String URL = flib.getDataFromPropertiesFile("url");
		Thread.sleep(2000);

		driver.get(URL);
		wlib.waitForPageLoad(driver);
		Thread.sleep(2000);

		String USERNAME = flib.getDataFromPropertiesFile("username");
		System.out.println(USERNAME);
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.getloginToapp(USERNAME, PASSWORD);

	}

	@AfterMethod(alwaysRun = true)
	public void Am() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("After method");
		HomePage hp = new HomePage(driver);
		hp.logout();
	}

	@AfterClass(alwaysRun = true)
	public void Ac() throws InterruptedException {
		System.out.println("After class");
		Thread.sleep(2000);

		driver.quit();
	}
}
