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
import com.comcat.crm.objectrepositoryutility.caledarPage;
import com.comcat.crm.objectrepositoryutility.invoicePage;
import com.comcat.crm.objectrepositoryutility.morePgae;
import com.comcat.crm.objectrepositoryutility.productPage;
import com.comcat.crm.objectrepositoryutility.productinfo;

public class createorgproductcalendarinvoiceTestcase14 {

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
		String startdate = jlib.getSystemDateYYYYMMDD();
		String enddate = jlib.getRequiredDateYYYYMMDD(30);

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("event",2,6) + randomint;
		String productname = elib.getDataFromExcel("event",2,10)+randomint;
		String eventname = elib.getDataFromExcel("event",2,1)+randomint;
		String subject = elib.getDataFromExcel("event",2,7)+randomint;
		String shippingadress = elib.getDataFromExcel("event",2,9)+randomint;
		String billingadress = elib.getDataFromExcel("event",2,8)+randomint;
		String quantity = elib.getDataFromExcel("event",2,11);

	 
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
		op.createorgbtn();
		op.organizationame(orgname);
		op.savebutton();
		 
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2=info.actualorgtext();
		if(text1.contains(text2))
		{
			System.out.println("Organization created succesfully with phone number");
		}
		hp.getProductlink().click();
		productPage prop=new productPage(driver);
		prop.newproduct();
		prop.productname(productname);
		prop.savebutton();
		productinfo propinfo = new productinfo(driver);
		if(propinfo.actualheader().contains(productname))
		{
			System.out.println("productname verified successfully");
		}
		prop.caledarlnk();
		prop.addbutton();
		prop.meetingbutton();
		caledarPage cp=new caledarPage(driver);
		cp.event(eventname);
		cp.getStarthour().sendKeys("23");
		cp.getStartmin().sendKeys("15");
		cp.getStartdate().clear();
		cp.getStartdate().sendKeys(startdate);
		cp.getEndhour().sendKeys("23");
		cp.getEndmin().sendKeys("59");
		cp.getEnddate().clear();
		cp.getEnddate().sendKeys(enddate);
		//chage timings
 		cp.saveButton();
		hp.more();
		morePgae mp= new morePgae(driver);
		mp.invoice();
		invoicePage inp=new invoicePage(driver);
		inp.newinvoice();
		inp.subjecttext(subject);
		inp.orgimg();
		wlib.switchToTabonURL(driver,"Accounts&action");
		Thread.sleep(2000);
	
		inp.serachtext(orgname);
		Thread.sleep(2000);
		inp.searchbutton();
		inp.link();
		wlib.switchToAlertandAccept(driver);

		wlib.switchToTabonURL(driver,"Invoice&action");
		Thread.sleep(2000);
		inp.billing(billingadress);
		inp.shippping(shippingadress);
		inp.product();
		wlib.switchToTabonURL(driver,"Products&action");
		Thread.sleep(2000);
		inp.getSearchtextfield().sendKeys(productname);
		inp.searchbutton();
		inp.link();
		wlib.switchToTabonURL(driver, "Invoice&action");
		Thread.sleep(2000);
		inp.Quantityno(quantity);
		inp.savebutton();
		if(inp.actualheader().contains(inp.actualinvoiceno()))
		{
			System.out.println("invoice number is verfied successfully");
		}
		hp.logout();
		driver.quit();
	}

}
