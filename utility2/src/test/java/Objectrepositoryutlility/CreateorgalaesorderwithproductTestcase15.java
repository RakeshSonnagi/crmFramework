package Objectrepositoryutlility;

import java.io.IOException;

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
import com.comcat.crm.objectrepositoryutility.morePgae;
import com.comcat.crm.objectrepositoryutility.productinfo;
import com.comcat.crm.objectrepositoryutility.salesorderPage;

public class CreateorgalaesorderwithproductTestcase15 {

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
		String orgname = elib.getDataFromExcel("salesorder",1,1) + randomint;
		String subject = elib.getDataFromExcel("salesorder",1,2) + randomint;
		String invoice = elib.getDataFromExcel("salesorder",1,4);
		String productname1= elib.getDataFromExcel("salesorder",1,8);



	 
 		String shippingadress = elib.getDataFromExcel("salesorder",1,5)+randomint;
		String billingadress = elib.getDataFromExcel("salesorder",1,6)+randomint;
  
	 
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
		hp.organizationlink();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorganization();
		op.organizationame(orgname);
		op.savebutton();
		 
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2=info.actualorgtext();
		if(text1.contains(text2))
		{
			System.out.println("Organization created succesfully with phone number");
		}
		else
		{
			System.out.println("Organization created succesfully with phone number");
		}
		
		morePgae mp=new morePgae(driver);
		hp.more();
		mp.salesorder();
		salesorderPage sp=new salesorderPage(driver);
		sp.saleorderimage();
		sp.subjecttext(subject);
		sp.orgimg();
		wlib.switchToTabonURL(driver,"Accounts&action");
		Thread.sleep(2000);
		sp.searchtext(orgname);
		sp.searchbutton();
		Thread.sleep(2000);
		sp.organizationlink();
		wlib.switchToAlertandAccept(driver);
		wlib.switchToTabonURL(driver,"SalesOrder&action");
		Thread.sleep(2000);
		WebElement scroll1 = sp.getTermsandcondition();
		wlib.scrollToelement(driver, scroll1);
		WebElement invoicedropdown = sp.getInvoicestatus();
		wlib.selectByVisibleText(invoicedropdown, invoice);
		sp.billing(billingadress);
		sp.shipping(shippingadress);
		sp.quickcreteproduct();
		sp.producttextfield(productname1);
		productinfo info1= new productinfo(driver);
		Thread.sleep(2000);
		if(info1.actualheader().contains(productname1))
		{
			System.out.println("Organization with productname created successfully");
		}
		else
		{
			System.out.println("Organization with productname not created");
		}
		hp.logout();
		driver.quit();
		
	}

}
