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
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;

public class createcontacttestcase4 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {

		// create object
		Fileutility flib = new Fileutility();
		Excelutility elib = new Excelutility();
		javautility jlib = new javautility();
		webDriverutility wlib = new webDriverutility();

		String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String usernames = flib.getDataFromPropertiesFile("username");
		String passwords = flib.getDataFromPropertiesFile("password");

		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("contact", 1, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 1, 4);
		String type = elib.getDataFromExcel("contact", 1, 5);
		String phone = elib.getDataFromExcel("contact", 1, 6);
		String lastname = elib.getDataFromExcel("contact", 1, 2) + randomint;

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}

		// login to application
		driver.get(URL);
		// implicit wait from webdriver
		wlib.waitForPageLoad(driver);
		LoginPage lp = new LoginPage(driver);
		lp.getloginToapp(usernames, passwords);
		System.out.println("Logged in successfully");

		HomePage hp = new HomePage(driver);
		hp.organizationlink();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		System.out.println("phone number succesfully added");
		op.savebutton();

		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		if (text1.contains(text2)) {
			System.out.println("Organization created succesfully with phone number");
		}
		if (info.actualindustry().equals(industry)) {
			System.out.println("Industry name verified succesfully");
		}
		if (info.actualtype().equals(type)) {
			System.out.println("type is verified successfully");
		}
		if (info.actualphoneno().equals(phone)) {
			System.out.println("phone number verified successfully");
		}

		hp.contactlink();
		contactPage cncp = new contactPage(driver);
		cncp.contactimg();
		cncp.Lastname(lastname);
		cncp.savebutton();
		contactinfo infocontact = new contactinfo(driver);
		if (infocontact.actualheader().contains(infocontact.actuallastname())) {
			System.out.println("Contact created succesfully with last name");
		}
		hp.logout();
		driver.quit();
	}

}
