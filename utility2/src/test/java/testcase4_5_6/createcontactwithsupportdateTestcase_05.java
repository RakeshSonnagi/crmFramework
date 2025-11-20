package testcase4_5_6;

 import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
 

import org.apache.poi.EncryptedDocumentException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createcontactwithsupportdateTestcase_05 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		//read the data from properties files
		 //crete object
		Fileutility flib= new Fileutility();
		Excelutility elib=new Excelutility();
		javautility jlib = new javautility();
	
		
		
		
	String BROWSER =flib.getDataFromPropertiesFile("browser");
	String URL =flib.getDataFromPropertiesFile("url");
	String USERNAME =flib.getDataFromPropertiesFile("username");
	String PASSWORD =flib.getDataFromPropertiesFile("password");
	//
	
	//Generate random number
              int randomint = jlib.getRandomNumber();
	 
	//read the script dta from excel file
	 
	 String orgname =elib.getDataFromExcel("contact",3,3)+randomint;
	 String industry=elib.getDataFromExcel("contact",3,4);
	 String type=elib.getDataFromExcel("contact",3,5);
	 String phone =elib.getDataFromExcel("contact",3,6);
	  
	 String Lastname =elib.getDataFromExcel("contact",3,2)+randomint;
	 
     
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
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	driver.findElement(By.linkText("Organizations")).click();
	driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
	driver.findElement(By.name("accountname")).sendKeys(orgname);
	
	
	WebElement industrydropdown = driver.findElement(By.name("industry"));
	
	Select s = new Select(industrydropdown);
	s.selectByVisibleText(industry);
	
	WebElement typedropdown = driver.findElement(By.name("accounttype"));
	
	Select s1 = new Select(typedropdown);
	s1.selectByVisibleText(type);
	
	
	
	driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();
	
	driver.findElement(By.id("phone")).sendKeys(phone);
	driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	
	//driver.switchTo().alert().accept();
	WebElement header = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
	System.out.println(header.getText());
	
	WebElement org_name = driver.findElement(By.id("mouseArea_Organization Name"));
	System.out.println(org_name.getText());
	
	String Header=header.getText();
	//String org_name1=org_name.getText();
	if(Header.contains(orgname))
	{
      System.out.println(orgname  +"  organization name and header name both are same ");		
	}
	else
	{
		
	}
	
	
	 String actulaindustry = driver.findElement(By.id("dtlview_Industry")).getText();
	 
	 if(actulaindustry.equals(industry))
	 {
		System.out.println(industry +" Information is pass"); 
	 }
	 else {
		 System.out.println(industry+" Infornamin is fail");
	 }
	 
	 String actualType = driver.findElement(By.id("dtlview_Type")).getText();
	 if(actualType.equals(type))
	 {
		System.out.println(type +" Information is pass"); 
	 }
	 else
	 {
		 System.out.println(type +"Information is fail");
	 }
	 String phnno = driver.findElement(By.xpath("//span[@id=\"dtlview_Phone\"]")).getText();
	if(phnno.contains(phone))
	{
		System.out.println("Phone number verified");
	}	
	else {
		System.out.println("Phone number not verified");
	}
	
	driver.findElement(By.xpath("//a[contains(text(),'Contacts')]")).click();
	driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
	driver.findElement(By.name("lastname")).sendKeys(Lastname);
	
	WebElement m1 = driver.findElement(By.xpath("//b[text()='Address Information']"));
	JavascriptExecutor js= (JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView()", m1 );
	//startdate and end date
	 Date dateobj=new Date();
	 SimpleDateFormat sim= new SimpleDateFormat("yyyy-MM-dd");
	 String startdate = sim.format(dateobj);
	 System.out.println(startdate);
	 Calendar cal = sim.getCalendar();
	 cal.add(Calendar.DAY_OF_MONTH,30);
	 String enddate = sim.format(cal.getTime());
	 System.out.println(cal.getTime());
	 driver.findElement(By.xpath("//input[@name=\"support_start_date\"]")).clear();
	 driver.findElement(By.xpath("//input[@name=\"support_start_date\"]")).sendKeys(startdate);
	 driver.findElement(By.xpath("//input[@name=\"support_end_date\"]")).clear();
	 driver.findElement(By.xpath("//input[@name=\"support_end_date\"]")).sendKeys(enddate);
	 
	 driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	
	String actualstartDate = driver.findElement(By.xpath("//span[@id='dtlview_Support Start Date']")).getText();
	System.out.println(actualstartDate);
	if(actualstartDate.equals(startdate))
	{
		System.out.println(startdate+" start date is verified ");
	}
	else
	{
		System.out.println("start date us not verified");
	}
	String actualenddate = driver.findElement(By.xpath("//span[@id=\"dtlview_Support End Date\"]")).getText();
	if(actualenddate.equals(enddate))
	{
		System.out.println(enddate+" end date is verified");
		System.out.println("contact is created with stsrt date and end date");
	}
	else
	{
		System.out.println("End date is not verified");
	}
	
	
	String contact1 = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
	System.out.println(contact1);
	String ctid = driver.findElement(By.xpath("(//td[@class=\"dvtCellInfo\"])[2]")).getText();
	if(contact1.contains(ctid))
	{
		System.out.println("Contact is created successfully and displayed in header successfully  ");
	}
	WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
	Actions act=new Actions(driver);
	act.moveToElement(sign_out).perform();
	driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
	driver.quit();
	}

}
