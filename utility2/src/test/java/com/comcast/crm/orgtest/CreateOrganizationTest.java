package com.comcast.crm.orgtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.utilityclassobject;
import com.comcast.crm.listnerutility.ListnerImp;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;

import Baseutility.Baseclass;

@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class CreateOrganizationTest extends Baseclass {

	@Test(/*groups = { "smokeTest" }*/)
	public void createorgTest() throws EncryptedDocumentException, IOException, InterruptedException {

		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		utilityclassobject.gettest().log(Status.INFO, "read data from Excel");
		String orgname = elib.getDataFromExcel("org", 7, 2) + jlib.getRandomNumber();
		String industry = elib.getDataFromExcel("org", 7, 4);
		Thread.sleep(2000);

		HomePage hp = new HomePage(driver);
		wlib.waitForElementPresent(driver,hp.getOrglink());
		hp.organizationlink();
		Thread.sleep(2000);
		OrganizationPage orgp = new OrganizationPage(driver);
		orgp.createorgbtn();
		utilityclassobject.gettest().log(Status.INFO, "navigate to create organization page");
		orgp.createorg(orgname, industry);
		orgp.savebutton();
		utilityclassobject.gettest().log(Status.INFO, "orgaizatio name and industry added successfully");
		// varify header msg
		Thread.sleep(2000);
		
		Organizationinfo info = new Organizationinfo(driver);
		Assert.assertTrue(info.headertext().contains(orgname));
		utilityclassobject.gettest().log(Status.PASS, orgname + " organization name is verified ");

	}

	@Test(/*groups = { "regressionTest" }*/)
	public void createorgwithindustryTest() throws InterruptedException, EncryptedDocumentException, IOException {
		// Generate random number
		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		int randomint = jlib.getRandomNumber();
		// read the script dta from excel file
		ListnerImp.test.log(Status.INFO, "read data from Excel");
		String orgname = elib.getDataFromExcel("org", 7, 1) + randomint;
		String industry = elib.getDataFromExcel("org", 7, 4);
		// create organization
		Thread.sleep(2000);
		HomePage hp = new HomePage(driver);
		//wlib.waitForElementPresent(driver,hp.getOrglink());
		hp.getOrglink().click();
		utilityclassobject.gettest().log(Status.INFO, "navigate to organization page");
		// create organization with industry
		OrganizationPage orgp = new OrganizationPage(driver);
		orgp.createorgbtn();
		orgp.createorg(orgname, industry);
		orgp.savebutton();
		utilityclassobject.gettest().log(Status.INFO, "Organization created successfully with industry");
		// varify header msg
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		Assert.assertTrue(info.headertext().contains(orgname));
		utilityclassobject.gettest().log(Status.PASS, "organization name verified successfully");
		Assert.assertTrue(info.actualindustry().equals(industry));
		utilityclassobject.gettest().log(Status.PASS, industry + " Industry verified successfully");

	}

	@Test(/*groups = { "regressionTest" }*/)

	public void createorgwithphonenoTest() throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		String homeTitle=driver.getTitle();
		wlib.waitForElementPresent(driver, homeTitle);
		int randomint = jlib.getRandomNumber();
		// read the script dta from excel file
		utilityclassobject.gettest().log(Status.INFO, "read data from Excel");
		String orgname = elib.getDataFromExcel("org", 7, 2) + randomint;
		String industry = elib.getDataFromExcel("org", 7, 4);
		String type = elib.getDataFromExcel("org", 7, 5);
		String phone = elib.getDataFromExcel("org", 7, 6);
		HomePage hp = new HomePage(driver);
		wlib.waitForElementPresent(driver,hp.getOrglink());
		hp.getOrglink().click();
		utilityclassobject.gettest().log(Status.INFO, "navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, "organization created with industry,type,phone number");
		Thread.sleep(3000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		boolean actheader2 = text1.contains(text2);
		Assert.assertEquals(actheader2, true);
		utilityclassobject.gettest().log(Status.INFO, orgname + " organization name is created");
		String actindustryname = info.actualindustry();
		boolean actindname = actindustryname.contains(industry);
		SoftAssert assertobj = new SoftAssert();
		assertobj.assertEquals(actindname, true);
		utilityclassobject.gettest().log(Status.PASS, industry + " industry verified");
		boolean acttype = info.actualtype().equals(type);
		assertobj.assertEquals(acttype, true);
		utilityclassobject.gettest().log(Status.PASS, type + " type is verified");
		boolean actphone = info.actualphoneno().equals(phone);
		assertobj.assertEquals(actphone, true);
		utilityclassobject.gettest().log(Status.PASS, phone + " phone is verified");
		assertobj.assertAll();

	}
}
