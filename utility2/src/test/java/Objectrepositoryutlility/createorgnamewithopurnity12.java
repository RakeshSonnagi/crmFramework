package Objectrepositoryutlility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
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
import com.comcat.crm.objectrepositoryutility.opportunitiesPage;

public class createorgnamewithopurnity12 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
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
				String orgname = elib.getDataFromExcel("contact",3, 3) + randomint;
				String industry = elib.getDataFromExcel("contact",3,4);
				String type=elib.getDataFromExcel("contact",3,5);
				String phone=elib.getDataFromExcel("contact",3,6);
 				
			
 				//oppurnity name
				String oppurnityname = elib.getDataFromExcel("product",2,3)+randomint;
				

				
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
				
				
				HomePage hp=  new HomePage(driver);
				hp.getOrglink().click();
				OrganizationPage op = new OrganizationPage(driver);
				op.createorgbtn();
				op.createorg(orgname, industry);
				op.createorgwithphone(type);
				op.enterphoneno(phone);
				System.out.println("phone number succesfully added");
				op.savebutton();
				
				
				Organizationinfo info = new Organizationinfo(driver);
				String text1 = info.headertext();
				String text2=info.actualorgtext();
				if(text1.contains(text2))
				{
					System.out.println("Organization created succesfully with phone number");
				}
				op.getOpportunitieslink().click();
				
				opportunitiesPage oppu=new opportunitiesPage(driver);
				 
				 oppu.getCreateoppurnityimg().click();
				 
				 oppu.oppurnityname(oppurnityname);
				 oppu.relatedtoorganization();
				 wlib.switchToTabonURL(driver,"vtlibPopupView&forfield");
				 oppu.searchorg(orgname);
				 oppu.searchbutton();
				 oppu.linkon();
				 wlib.switchToTabonURL(driver,"Potentials&action");
				 oppu.saveButton();
				 if(oppu.actualheder().contains(oppurnityname))
				 {
					 System.out.println("oppurnity name verified successfully");
				 }
			     hp.logout();
			     driver.quit();
                
				
	}

}
