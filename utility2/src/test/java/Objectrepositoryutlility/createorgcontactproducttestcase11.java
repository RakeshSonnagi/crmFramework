package Objectrepositoryutlility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;
import com.comcat.crm.objectrepositoryutility.productPage;
import com.comcat.crm.objectrepositoryutility.productinfo;

public class createorgcontactproducttestcase11 {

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
		String lastname = elib.getDataFromExcel("contact", 3, 2)+randomint;
		
		//produc details
		String productname = elib.getDataFromExcel("product",1,1)+randomint;
		

		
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
		if(info.actualindustry().equals(industry))
		{
			System.out.println("Industry name verified succesfully");
		}
		if(info.actualtype().equals(type))
		{
			System.out.println("type is verified successfully");
		}
		if(info.actualphoneno().equals(phone))
		{
			System.out.println("phone number verified successfully");
		}
		
		hp.getContactlink().click();
		contactPage cncp=new contactPage(driver);
		cncp.contactimg();
		cncp.Lastname(lastname);
		cncp.getStartdate().clear();
		String date1 = jlib.getSystemDateYYYYMMDD();
		cncp.getStartdate().sendKeys(date1);
		cncp.getEnddate().clear();
		String date2 = jlib.getRequiredDateYYYYMMDD(30);
		cncp.getEnddate().sendKeys(date2);
		WebElement scroll = cncp.getSavebtn();
		wlib.scrollToelement(driver,scroll);
		
		 cncp.savebutton();
	     contactinfo infocontact=new contactinfo(driver);
	     
	    
	     contactinfo coninfo=new contactinfo(driver);
	     if(coninfo.actualstartdate().contains(date1))
	     {
	    	 System.out.println("Start date is verified successfully");
	     }
	     if(coninfo.actualenddate().contains(date2))
	     {
	    	 System.out.println("End date is verified successfully");
	     }
	     if(infocontact.actualheader().contains(infocontact.actuallastname()))
	     {
	    	 System.out.println("Contact created succesfully with last name,start date,enddate");
	     }
	     hp.getProductlink().click();
	     
	     productPage prop=new productPage(driver);
	     prop.createproduct();
	     prop.productnam(productname);
	     prop.savebutton();
	     System.out.println("product page created successfully");
	     productinfo proinfo= new productinfo(driver);
	     if(proinfo.actualheader().contains(productname))
	     {
	    	 System.out.println("prpoduct name is verified ");
	    	 
	     }
	     hp.logout();
	     driver.quit();
	     
	}

}
