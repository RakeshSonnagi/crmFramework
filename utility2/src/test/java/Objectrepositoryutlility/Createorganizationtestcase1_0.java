package Objectrepositoryutlility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

 import com.comcast.crm.generic.webdriverutility.webDriverutility;
 import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.LoginPage;

public class Createorganizationtestcase1_0 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

		// create object
		Fileutility flib = new Fileutility();
 		webDriverutility wlib = new webDriverutility();

		String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");

		// Generate random number
 
		// read the script dta from excel file
 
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

		LoginPage lp = new LoginPage(driver);
		lp.getloginToapp(USERNAME, PASSWORD);
	 

	}

}
