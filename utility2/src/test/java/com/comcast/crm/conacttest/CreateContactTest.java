package com.comcast.crm.conacttest;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.utilityclassobject;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;
import Baseutility.Baseclass;

@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class CreateContactTest extends Baseclass {

	@Test(/*groups = { "smokeTest" }*/)
	public void createcontactTest() throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		int randomint = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, " read the script dta from excel file");
		String orgname = elib.getDataFromExcel("contact", 1, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 1, 4);
		String type = elib.getDataFromExcel("contact", 1, 5);
		String phone = elib.getDataFromExcel("contact", 1, 6);
		String lastname = elib.getDataFromExcel("contact", 1, 2) + randomint;
		HomePage hp = new HomePage(driver);
		wlib.waitForElementPresent(driver,hp.getOrglink());
		hp.organizationlink();
		utilityclassobject.gettest().log(Status.INFO, " navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " organization created with industry, type, phone successfully");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, orgname + " organization name is verified ");
		Assert.assertTrue(info.actualindustry().equals(industry));
		utilityclassobject.gettest().log(Status.PASS, industry + " industry  is verified ");
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, phone + " phone is verified ");
		Assert.assertTrue(info.actualtype().equals(type));
		utilityclassobject.gettest().log(Status.PASS, type + " type is verified ");
		hp.contactlink();
		utilityclassobject.gettest().log(Status.INFO, " navigate  to contact page ");
		contactPage cncp = new contactPage(driver);
		cncp.contactimg();
		cncp.Lastname(lastname);
		cncp.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " contact created with lastname ");
		Thread.sleep(2000);
		contactinfo infocontact = new contactinfo(driver);
		Assert.assertTrue(infocontact.actualheader().contains(infocontact.actuallastname()));
		utilityclassobject.gettest().log(Status.PASS, "contact is created with lastname verified successfully");

	}

	@Test(/*groups = { "regressionTest" }*/)
	public void createcontactwithstartdateenddateTest()
			throws InterruptedException, EncryptedDocumentException, IOException {

		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		// Generate random number
		int randomint = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, " read the data from excel");
		String orgname = elib.getDataFromExcel("contact", 3, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 3, 4);
		String type = elib.getDataFromExcel("contact", 3, 5);
		String phone = elib.getDataFromExcel("contact", 3, 6);
		String lastname = elib.getDataFromExcel("contact", 3, 2) + randomint;
		HomePage hp = new HomePage(driver);
		Thread.sleep(2000);
		wlib.waitForElementPresent(driver,hp.getOrglink());
		hp.organizationlink();
		utilityclassobject.gettest().log(Status.INFO, " navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " organization created successfully with industry, type, phone");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, orgname + " organization name is verified with phone no ");
		Assert.assertTrue(info.actualindustry().equals(industry));
		utilityclassobject.gettest().log(Status.PASS, industry + " Industry name verified succesfully ");
		Assert.assertTrue(info.actualtype().equals(type));
		utilityclassobject.gettest().log(Status.PASS, type + " type is verified successfully ");
		Assert.assertTrue(info.actualphoneno().equals(phone));
		utilityclassobject.gettest().log(Status.PASS, phone + " phone number verified successfully ");
		hp.contactlink();
		utilityclassobject.gettest().log(Status.INFO, " navigate to contact page ");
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
		Assert.assertTrue(coninfo.actualstartdate().contains(date1));
		utilityclassobject.gettest().log(Status.PASS, " start date is verified");
		Assert.assertTrue(coninfo.actualenddate().contains(date2));
		utilityclassobject.gettest().log(Status.PASS, "End date is verified successfully");
		Assert.assertTrue(infocontact.actualheader().contains(infocontact.actuallastname()));
		utilityclassobject.gettest().log(Status.PASS, "Contact created succesfully with last name,start date,enddate");
	}

	@Test(/*groups = { "regressionTest" }*/)
	public void createcontactwithorgTest() throws EncryptedDocumentException, IOException, InterruptedException {
		int randomint = jlib.getRandomNumber();
		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		// read the script dta from excel file
		utilityclassobject.gettest().log(Status.INFO, " read the data from excel");
		String orgname = elib.getDataFromExcel("contact", 4, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 4, 4);
		String type = elib.getDataFromExcel("contact", 4, 5);
		String phone = elib.getDataFromExcel("contact", 4, 6);
		String Lastname = elib.getDataFromExcel("contact", 4, 2) + randomint;
		HomePage hp = new HomePage(driver);
		wlib.waitForElementPresent(driver,hp.getOrglink());

		hp.organizationlink();
		utilityclassobject.gettest().log(Status.INFO, " navigat to organization page ");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.typedd(type);
		op.enterphoneno(phone);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " organization created with industry, type,phone ");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		Assert.assertTrue(info.headertext().contains(info.actualorgtext()));
		utilityclassobject.gettest().log(Status.PASS, orgname + " Organization name is verified ");
		Assert.assertTrue(info.actualindustry().equals(industry));
		utilityclassobject.gettest().log(Status.PASS, industry + " Industy is verified ");
		Assert.assertTrue(info.actualtype().equals(type));
		utilityclassobject.gettest().log(Status.PASS, type + " Type is verified ");
		Assert.assertTrue(info.actualphoneno().equals(phone));
		utilityclassobject.gettest().log(Status.PASS, phone + " phone number is verified ");
		hp.contactlink();
		utilityclassobject.gettest().log(Status.INFO, "navigate to contact page");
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
		utilityclassobject.gettest().log(Status.INFO, "contact is created with organization name");
		Thread.sleep(2000);
		contactinfo cinfo = new contactinfo(driver);
		Assert.assertTrue(cinfo.actualheader().contains(Lastname));
		utilityclassobject.gettest().log(Status.PASS, Lastname + " contact is not verified ");
	}

}
