package com.comcast.crm.product;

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
import com.comcat.crm.objectrepositoryutility.caledarPage;
import com.comcat.crm.objectrepositoryutility.contactPage;
import com.comcat.crm.objectrepositoryutility.contactinfo;
import com.comcat.crm.objectrepositoryutility.invoicePage;
import com.comcat.crm.objectrepositoryutility.morePgae;
import com.comcat.crm.objectrepositoryutility.productPage;
import com.comcat.crm.objectrepositoryutility.productinfo;
import com.comcat.crm.objectrepositoryutility.salesorderPage;

import Baseutility.Baseclass;

@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class createorgwithproductTest extends Baseclass {

	@Test(/*groups = "smokeTest"*/)
	public void createorgwthcontact_product() throws InterruptedException, EncryptedDocumentException, IOException {

		// Generate random number
		int randomint = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, " read the script dta from excel file");
		String orgname = elib.getDataFromExcel("contact", 3, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 3, 4);
		String type = elib.getDataFromExcel("contact", 3, 5);
		String phone = elib.getDataFromExcel("contact", 3, 6);
		String lastname = elib.getDataFromExcel("contact", 3, 2) + randomint;
		String productname = elib.getDataFromExcel("product", 1, 1) + randomint;
		HomePage hp = new HomePage(driver);
		hp.getOrglink().click();
		utilityclassobject.gettest().log(Status.INFO, "navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " organization created with industry, type, phone");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, orgname + " Organization created succesfully with phone number ");
		Assert.assertTrue(info.actualindustry().equals(industry));
		utilityclassobject.gettest().log(Status.PASS, industry + " industry name verified succesfully ");
		Assert.assertTrue(info.actualtype().equals(type));
		utilityclassobject.gettest().log(Status.PASS, type + "type is verified successfully ");
		Assert.assertTrue(info.actualphoneno().equals(phone));
		utilityclassobject.gettest().log(Status.PASS, phone + " phone number verified successfully");
		hp.getContactlink().click();
		utilityclassobject.gettest().log(Status.INFO, " navigate to contact page");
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
		utilityclassobject.gettest().log(Status.PASS, "Start date is verified successfully");
		Assert.assertTrue(coninfo.actualenddate().contains(date2));
		utilityclassobject.gettest().log(Status.PASS, "End date is verified successfully");
		Assert.assertTrue(infocontact.actualheader().contains(infocontact.actuallastname()));
		utilityclassobject.gettest().log(Status.PASS, "Contact created succesfully with last name,start date,enddate");
		hp.getProductlink().click();
		utilityclassobject.gettest().log(Status.INFO, " navigate to product page");
		productPage prop = new productPage(driver);
		prop.createproduct();
		prop.productnam(productname);
		prop.savebutton();
		Thread.sleep(2000);
		System.out.println("product page created successfully");
		productinfo proinfo = new productinfo(driver);
		Assert.assertTrue(proinfo.actualheader().contains(productname));
		utilityclassobject.gettest().log(Status.INFO, productname + " prpoduct name is verified ");
	}

	@Test(/*groups = "regressionTest"*/)
	public void createorgwithproduct_calendar_invoice()
			throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		int randomint = jlib.getRandomNumber();
		String startdate = jlib.getSystemDateYYYYMMDD();
		String enddate = jlib.getRequiredDateYYYYMMDD(30);
		// read the script dta from excel file
		utilityclassobject.gettest().log(Status.INFO, " read the script dta from excel file");
		String orgname = elib.getDataFromExcel("event", 2, 6) + randomint;
		String productname2 = elib.getDataFromExcel("event", 2, 10) + randomint;
		String eventname = elib.getDataFromExcel("event", 2, 1) + randomint;
		String subject = elib.getDataFromExcel("event", 2, 7) + randomint;
		String shippingadress = elib.getDataFromExcel("event", 2, 9) + randomint;
		String billingadress = elib.getDataFromExcel("event", 2, 8) + randomint;
		String quantity = elib.getDataFromExcel("event", 2, 11);
		utilityclassobject.gettest().log(Status.INFO, "navigate to home page");
		HomePage hp = new HomePage(driver);
		hp.organizationlink();
		utilityclassobject.gettest().log(Status.INFO, "navigate to organization  page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.organizationame(orgname);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, "organization created successfully");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, text2 + " Organization created succesfully with phone number ");
		hp.getProductlink().click();
		utilityclassobject.gettest().log(Status.INFO, "navigate to product page");
		productPage prop = new productPage(driver);
		prop.newproduct();
		prop.productname(productname2);
		prop.savebutton();
		Thread.sleep(2000);
		utilityclassobject.gettest().log(Status.INFO, "product is added successfully");
		productinfo propinfo = new productinfo(driver);
		Assert.assertTrue(propinfo.actualheader().contains(productname2));
		utilityclassobject.gettest().log(Status.PASS, productname2 + " productname verified successfully ");
		utilityclassobject.gettest().log(Status.INFO, "navigate to calendar");
		prop.caledarlnk();
		prop.addbutton();
		prop.meetingbutton();
		caledarPage cp = new caledarPage(driver);
		cp.event(eventname);
		cp.getStarthour().sendKeys("23");
		cp.getStartmin().sendKeys("15");
		cp.getStartdate().clear();
		cp.getStartdate().sendKeys(startdate);
		cp.getEndhour().sendKeys("23");
		cp.getEndmin().sendKeys("59");
		cp.getEnddate().clear();
		cp.getEnddate().sendKeys(enddate);
		// chage timings
		cp.saveButton();
		utilityclassobject.gettest().log(Status.INFO, "start date and end date added successfully");
		utilityclassobject.gettest().log(Status.INFO, "navigate to more");
		hp.more();
		morePgae mp = new morePgae(driver);
		utilityclassobject.gettest().log(Status.INFO, "navigate to invoice page");
		mp.invoice();
		invoicePage inp = new invoicePage(driver);
		inp.newinvoice();
		inp.subjecttext(subject);
		inp.orgimg();
		wlib.switchToTabonURL(driver, "Accounts&action");
		Thread.sleep(2000);
		inp.serachtext(orgname);
		Thread.sleep(2000);
		inp.searchbutton();
		Thread.sleep(2000);
		inp.link();
		wlib.switchToAlertandAccept(driver);
		wlib.switchToTabonURL(driver, "Invoice&action");
		Thread.sleep(2000);
		utilityclassobject.gettest().log(Status.INFO, "organization name added successfully");
		inp.billing(billingadress);
		inp.shippping(shippingadress);
		inp.product();
		wlib.switchToTabonURL(driver, "Products&action");
		Thread.sleep(2000);
		inp.getSearchtextfield().sendKeys(productname2);
		inp.searchbutton();
		inp.link();
		utilityclassobject.gettest().log(Status.INFO, "product is added successfully");
		wlib.switchToTabonURL(driver, "Invoice&action");
		Thread.sleep(2000);
		inp.Quantityno(quantity);
		inp.savebutton();
		utilityclassobject.gettest().log(Status.INFO, "quantity added successfully");
		Thread.sleep(2000);
		Assert.assertTrue(inp.actualheader().contains(inp.actualinvoiceno()));
		utilityclassobject.gettest().log(Status.PASS, "invoice number is verfied successfully");
		utilityclassobject.gettest().log(Status.PASS, "organization is created with product ,calendar, and invoice");

	}

	@Test(/*groups = "regressionTest"*/)
	public void createorgwith_salesorder_product()
			throws EncryptedDocumentException, IOException, InterruptedException {

		// Generate random number
		int randomint = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, " read the script dta from excel file");
		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("salesorder", 1, 1) + randomint;
		String subject = elib.getDataFromExcel("salesorder", 1, 2) + randomint;
		String invoice = elib.getDataFromExcel("salesorder", 1, 4);
		String productname1 = elib.getDataFromExcel("salesorder", 1, 8);
		String shippingadress = elib.getDataFromExcel("salesorder", 1, 5) + randomint;
		String billingadress = elib.getDataFromExcel("salesorder", 1, 6) + randomint;
		HomePage hp = new HomePage(driver);
		utilityclassobject.gettest().log(Status.INFO, " navigate to home page");
		hp.organizationlink();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorganization();
		op.organizationame(orgname);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO, " organization name is created successfully");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS, " Organization created succesfully with phone number");
		morePgae mp = new morePgae(driver);
		utilityclassobject.gettest().log(Status.INFO, " navigate to more link");
		hp.more();
		mp.salesorder();
		utilityclassobject.gettest().log(Status.INFO, " navigate to sales order");
		salesorderPage sp = new salesorderPage(driver);
		sp.saleorderimage();
		sp.subjecttext(subject);
		sp.orgimg();
		utilityclassobject.gettest().log(Status.INFO, " add organization name");
		wlib.switchToTabonURL(driver, "Accounts&action");
		Thread.sleep(2000);
		sp.searchtext(orgname);
		sp.searchbutton();
		Thread.sleep(2000);
		sp.organizationlink();
		wlib.switchToAlertandAccept(driver);
		wlib.switchToTabonURL(driver, "SalesOrder&action");
		Thread.sleep(2000);
		WebElement scroll1 = sp.getTermsandcondition();
		wlib.scrollToelement(driver, scroll1);
		WebElement invoicedropdown = sp.getInvoicestatus();
		wlib.selectByVisibleText(invoicedropdown, invoice);
		sp.billing(billingadress);
		sp.shipping(shippingadress);
		sp.quickcreteproduct();
		Thread.sleep(2000);
		sp.producttextfield(productname1);
		Thread.sleep(2000);
		productinfo info1 = new productinfo(driver);
		Thread.sleep(2000);
		Assert.assertTrue(info1.actualheader().contains(productname1));
		utilityclassobject.gettest().log(Status.PASS," organization created successfully with sales order and product ");

	}

}
