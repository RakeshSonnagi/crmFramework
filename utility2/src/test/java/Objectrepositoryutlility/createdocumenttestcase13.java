package Objectrepositoryutlility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.DocumentsPage;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.LoginPage;
 
public class createdocumenttestcase13 {

	public static void main(String[] args) throws IOException, InterruptedException {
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
		 String title = elib.getDataFromExcel("Title",1,1)+randomint;
		 
			//oppurnity name
 		 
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
		System.out.println("Logged in successfully");
	      HomePage hp= new HomePage(driver);
	      hp.documentlink();
	      DocumentsPage docp=new DocumentsPage(driver);
	      docp.cretedocument();
	      docp.getTitle().sendKeys(title);
	      wlib.scrollToelement(driver,docp.getFilename());
	      docp.getFilename().sendKeys("D:/p1/read.xlsx");
	      docp.savebutton();
	      if(docp.actualheader().contains(title))
	      {System.out.println("Document is created and verified successfully");}
	      hp.logout();
	      driver.quit();
	      
	}

}
