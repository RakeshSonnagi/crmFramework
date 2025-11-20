package webDriverutilityTestcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createorgproductcalanderivoicetestcase14 {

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
		String orgname = elib.getDataFromExcel("event", 2, 6) + randomint;
		String eventname = elib.getDataFromExcel("event", 2, 1) + randomint;
 		String endhour = elib.getDataFromExcel("event", 2, 4);
		String endmin = elib.getDataFromExcel("event", 2, 5);
		String subject = elib.getDataFromExcel("event", 2, 7);
		String billingadress = elib.getDataFromExcel("event", 2, 8);
		String shippingadress = elib.getDataFromExcel("event", 2, 9);
		String productname = elib.getDataFromExcel("event", 2, 10) + randomint;
		String quantity = elib.getDataFromExcel("event", 2, 11);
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
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		// driver.switchTo().alert().accept();
		WebElement header = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		System.out.println(header.getText());
		WebElement org_name = driver.findElement(By.id("mouseArea_Organization Name"));
		System.out.println(org_name.getText());
		String Header = header.getText();
		// String org_name1=org_name.getText();
		if (Header.contains(orgname)) {
			System.out.println("organization name and header name both are same ");
		} else {
			System.out.println("orgnization name and header name not same");
		}

		String actualname = driver.findElement(By.id("dtlview_Organization Name")).getText();

		if (actualname.contains(orgname)) {
			System.out.println("organization name is perfect");
		}
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		driver.findElement(By.name("productname")).sendKeys(productname);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		String header1 = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
		System.out.println(header1);
		String actualpriductnum = driver
				.findElement(By.xpath("//td[text()='Product No']/following-sibling::td[@class=\"dvtCellInfo\"]"))
				.getText();
		System.out.println(actualpriductnum);
		if (header1.contains(actualpriductnum)) {
			System.out.println("product is created successfully");
		}
		driver.findElement(By.xpath("//a[contains(text(),'Calendar')]")).click();
		driver.findElement(By.xpath("//td[@class=\"calAddButton\"]")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Meeting')]")).click();
		driver.findElement(By.xpath("(//input[@type=\"text\"])[3]")).sendKeys(eventname);
		WebElement stime = driver.findElement(By.name("starthr"));
		stime.sendKeys("23");
		WebElement smin = driver.findElement(By.name("startmin"));
		smin.sendKeys("55");
		String date1 = jlib.getSystemDateYYYYMMDD();
		driver.findElement(By.name("date_start")).clear();
		driver.findElement(By.name("date_start")).sendKeys(date1);
		// sdate.sendKeys(date1);
		driver.findElement(By.name("endhr")).sendKeys(endhour);
		driver.findElement(By.name("endmin")).sendKeys(endmin);
		driver.findElement(By.name("due_date")).clear();
		driver.findElement(By.name("due_date")).sendKeys(jlib.getRequiredDateYYYYMMDD(2));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@alt=\"Save [Alt+S]\"]")).click();

		WebElement ele = driver.findElement(By.xpath("//a[contains(text(),'More')]"));
		wlib.mousemoveonElement(driver, ele);
		
		//Creaing invoice
		driver.findElement(By.name("Invoice")).click();
		driver.findElement(By.xpath("//img[@alt=\"Create Invoice...\"]")).click();
		driver.findElement(By.name("subject")).sendKeys(subject);
		//Selecting created org
		driver.findElement(By.xpath("//input[@id='single_accountid']/following-sibling::img")).click();
		Thread.sleep(3000);
		wlib.switchToTabonURL(driver, "Accounts");
		driver.findElement(By.name("search_text")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
		wlib.switchToAlertandAccept(driver);
		Thread.sleep(2000);
		wlib.switchToTabonURL(driver, "EditView&return_action");
		Thread.sleep(2000);
		driver.findElement(By.name("bill_street")).sendKeys(billingadress);
		driver.findElement(By.name("ship_street")).sendKeys(shippingadress);
		WebElement ele1 = driver.findElement(By.name("grandTotal"));
		wlib.scrollToelement(driver, ele1);
		
		//Selecting product
		driver.findElement(By.xpath("//img[@id=\"searchIcon1\"]")).click();
		wlib.switchToTabonURL(driver, "Products&action");
		driver.findElement(By.name("search_text")).sendKeys(productname);
		Thread.sleep(3000);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+productname+"']")).click();
		wlib.switchToTabonURL(driver, "Invoice&action");
		driver.findElement(By.name("qty1")).sendKeys(quantity);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		String inv = driver.findElement(By.xpath("//td[contains(text(),'Invoice No')]/following-sibling::td[@class=\"dvtCellInfo\"]")).getText();
		System.out.println(inv + " invoice is creted successfully");
		WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
		Actions act = new Actions(driver);
		act.moveToElement(sign_out).perform();
		driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
		driver.quit();
		// change time remember

	}

}
