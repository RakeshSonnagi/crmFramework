package Testng;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;

import Baseutility.Baseclass;
@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class CreateContactTest extends Baseclass {

	@Test(groups = {"smokeTest"})
	public void createcontactTest() throws EncryptedDocumentException, IOException, InterruptedException {

		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("contact", 1, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 1, 4);
		String type = elib.getDataFromExcel("contact", 1, 5);
		String phone = elib.getDataFromExcel("contact", 1, 6);
		String lastname = elib.getDataFromExcel("contact", 1, 2) + randomint;

		HomePage hp = new HomePage(driver);
		hp.organizationlink();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		System.out.println("phone number succesfully added");
		op.savebutton();
		Thread.sleep(2000);

		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		Reporter.log(orgname+" organization name is verified ",true);
		Assert.assertTrue(info.actualindustry().equals(industry));
		Reporter.log(industry+" industry  is verified ",true);
		Assert.assertTrue(text1.contains(text2));
		Reporter.log(phone+" phone is verified ",true);
		Assert.assertTrue(info.actualtype().equals(type));
		Reporter.log(type+" type is verified ",true);
		hp.contactlink();
		contactPage cncp = new contactPage(driver);
		cncp.contactimg();
		cncp.Lastname(lastname);
		cncp.savebutton();
		Thread.sleep(2000);
		contactinfo infocontact = new contactinfo(driver);
	
		Assert.assertTrue(infocontact.actualheader().contains(infocontact.actuallastname()));
		Reporter.log(" Contact created succesfully with last name ",true);
	

	}

	@Test(groups = {"regressionTest"})
	public void createcontactwithstartdateenddateTest()
			throws InterruptedException, EncryptedDocumentException, IOException {

		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("contact", 3, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 3, 4);
		String type = elib.getDataFromExcel("contact", 3, 5);
		String phone = elib.getDataFromExcel("contact", 3, 6);
		String lastname = elib.getDataFromExcel("contact", 3, 2) + randomint;

		HomePage hp = new HomePage(driver);
		hp.organizationlink();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		System.out.println("phone number succesfully added");
		op.savebutton();
		Thread.sleep(2000);

		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		Reporter.log(orgname+" organization name is verified with phone no ",true);
		Assert.assertTrue(info.actualindustry().equals(industry));
		Reporter.log(industry+" Industry name verified succesfully ",true);
		Assert.assertTrue(info.actualtype().equals(type));
		Reporter.log(type+" type is verified successfully ",true);
		Assert.assertTrue(info.actualphoneno().equals(phone));
		Reporter.log(phone+" phone number verified successfully ",true);
		 

		hp.contactlink();
		contactPage cncp = new contactPage(driver);
		cncp.contactimg();
		cncp.Lastname(lastname);
		cncp.getStartdate().clear();
		String date1 = jlib.getSystemDateYYYYMMDD();
		cncp.getStartdate().sendKeys(date1);
		cncp.getEnddate().clear();
		String date2 = jlib.getRequiredDateYYYYMMDD(30);
		cncp.getEnddate().sendKeys(date2);
		WebElement scroll = cncp.getSavebtn();
		wlib.scrollToelement(driver, scroll);
		cncp.savebutton();
		Thread.sleep(2000);
		contactinfo infocontact = new contactinfo(driver);

		contactinfo coninfo = new contactinfo(driver);
		if (coninfo.actualstartdate().contains(date1)) {
			System.out.println("Start date is verified successfully");
		}
		if (coninfo.actualenddate().contains(date2)) {
			System.out.println("End date is verified successfully");
		}
		if (infocontact.actualheader().contains(infocontact.actuallastname())) {
			System.out.println("Contact created succesfully with last name,start date,enddate");
		}

	}

	@Test(groups = {"regressionTest"})
	public void createcontactwithorgTest() throws EncryptedDocumentException, IOException, InterruptedException {
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file

		String orgname = elib.getDataFromExcel("contact", 4, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 4, 4);
		String type = elib.getDataFromExcel("contact", 4, 5);
		String phone = elib.getDataFromExcel("contact", 4, 6);

		String Lastname = elib.getDataFromExcel("contact", 4, 2) + randomint;

		HomePage hp = new HomePage(driver);
		hp.organizationlink();

		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.typedd(type);

		op.enterphoneno(phone);
		op.savebutton();
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		Assert.assertTrue(info.headertext().contains(info.actualorgtext()));
		Reporter.log(orgname+" Organization name is verified ",true);
		Assert.assertTrue(info.actualindustry().equals(industry));
		Reporter.log(industry+" Industy is verified ",true);
		Assert.assertTrue(info.actualtype().equals(type));
		Reporter.log(type+" Type is verified ",true);
		Assert.assertTrue(info.actualphoneno().equals(phone));
		Reporter.log(phone+" phone number is verified ",true);
		 
		 
		hp.contactlink();
		contactPage cp = new contactPage(driver);
		cp.contactimg();
		cp.Lastname(Lastname);
		cp.orgbutton();
		wlib.switchToTabonURL(driver, "Accounts&action");
		cp.searchtext(orgname);
		cp.searchbutton();
		Thread.sleep(2000);
		cp.links();
		wlib.switchToTabonURL(driver, "Contacts&action");

		cp.savebutton();
		Thread.sleep(2000);
		contactinfo cinfo = new contactinfo(driver);
		Assert.assertTrue(cinfo.actualheader().contains(Lastname));
		Reporter.log(Lastname+" contact is not verified ",true);
		 

	}

}
