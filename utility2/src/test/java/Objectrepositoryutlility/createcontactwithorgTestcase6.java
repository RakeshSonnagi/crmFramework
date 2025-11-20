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
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;

public class createcontactwithorgTestcase6 {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		Fileutility flib=new Fileutility();
		Excelutility elib=new Excelutility();
		javautility jlib= new javautility();
		webDriverutility wlib= new webDriverutility();
		
		
	String BROWSER = flib.getDataFromPropertiesFile("browser");
	String URL = flib.getDataFromPropertiesFile("url");
	String USERNAME =flib.getDataFromPropertiesFile("username");
	String PASSWORD =flib.getDataFromPropertiesFile("password");
	//
	
	//Generate random number
	 int randomint = jlib.getRandomNumber();
	 
	//read the script dta from excel file
	 
	 String orgname = elib.getDataFromExcel("contact",4,3)+randomint;
	 String industry=elib.getDataFromExcel("contact",4,4) ;
	 String type=elib.getDataFromExcel("contact",4,5);
	 String phone = elib.getDataFromExcel("contact",4,6);
	  
	 String Lastname = elib.getDataFromExcel("contact",4,2)+randomint;

     
	WebDriver driver=null;

	if(BROWSER.equals("firefox"))
	{
		driver=new FirefoxDriver();
		
	}
	else if(BROWSER.equals("chrome"))
	{
		driver=new ChromeDriver();
	}
	
	 //login to application
	
	driver.get(URL);
	wlib.waitForPageLoad(driver);

	LoginPage lp = new LoginPage(driver);
	lp.getloginToapp(USERNAME, PASSWORD);
	 
	System.out.println("Logged in successfully");
	
	HomePage hp= new HomePage(driver);
	hp.organizationlink();
	
	OrganizationPage op= new OrganizationPage(driver);
	op.createorgbtn();
	op.createorg(orgname, industry);
	op.typedd(type);
 
	op.enterphoneno(phone);
	op.savebutton();
	Organizationinfo info= new Organizationinfo(driver);
	if (info.headertext().contains(info.actualorgtext())) {
		System.out.println("Organization name is verified");
		
	}
	else {
		System.out.println("Organization name is not verified");
	}
	if(info.actualindustry().equals(industry)) {
		System.out.println("Industy is verified");
	}
	else {
		System.out.println("Industy is  not verified");
	}
	if(info.actualtype().equals(type))
	{
		System.out.println("Type is verified");
	}
	else {
		System.out.println("Industy is not verified");
	}
	if(info.actualphoneno().equals(phone))
	{
		System.out.println("phone number is verified");
	}
	else
	{
		System.out.println("phoneno is not verified");
	}
	hp.contactlink();
	contactPage cp= new contactPage(driver);
	cp.contactimg();
	cp.Lastname(Lastname);
	cp.orgbutton();
	wlib.switchToTabonURL(driver,"Accounts&action");
	cp.searchtext(orgname);
	cp.searchbutton();
	Thread.sleep(2000);
	cp.links();
	wlib.switchToTabonURL(driver, "Contacts&action");

	cp.savebutton();
	contactinfo cinfo= new contactinfo(driver);
	if(cinfo.actualheader().contains(Lastname))
	{
		System.out.println("Contact is verified");
	}
	else {
		System.out.println("contact is not verified");
	}
	
	hp.logout();
    driver.quit();
	
	 
	
	}

}
