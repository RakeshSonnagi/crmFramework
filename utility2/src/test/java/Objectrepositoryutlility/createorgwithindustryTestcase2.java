package Objectrepositoryutlility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.LoginPage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;

public class createorgwithindustryTestcase2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		// create object
		Fileutility flib = new Fileutility();
		Excelutility elib = new Excelutility();
		javautility jlib = new javautility();
		webDriverutility wlib = new webDriverutility();

		String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		 

		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("org", 7, 1) + randomint;
		String industry = elib.getDataFromExcel("org",7,4);

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}

		// login to application
		driver.get(URL);
		driver.manage().window().maximize();
		// implicit wait from webdriver
		wlib.waitForPageLoad(driver);
		//login to app
		LoginPage lp= new LoginPage(driver);
	     lp.getloginToapp(USERNAME, PASSWORD);
		//create organization
		Thread.sleep(2000);
		HomePage hp=new HomePage(driver);
		hp.organizationlink();
		Thread.sleep(2000);
		
		//create organization with industry
		OrganizationPage orgp= new OrganizationPage(driver);
		orgp.createorgbtn();
		orgp.createorg(orgname, industry);
		orgp.savebutton();
		//varify header msg
		Organizationinfo info= new Organizationinfo(driver);
		if(info.headertext().contains(orgname))
		{
		System.out.println("Organization created suceesfully");	
		}
	    if(info.actualindustry().equals(industry))
	    {
	    	System.out.println("Industry verified successfully");
	    }
		hp.logout();
		driver.quit();
		 
	}

}
