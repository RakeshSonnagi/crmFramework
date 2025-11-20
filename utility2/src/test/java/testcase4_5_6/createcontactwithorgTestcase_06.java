package testcase4_5_6;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createcontactwithorgTestcase_06 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		//read the data from properties files
				Fileutility flib=new Fileutility();
				Excelutility elib=new Excelutility();
				
				
			String BROWSER = flib.getDataFromPropertiesFile("browser");
			String URL = flib.getDataFromPropertiesFile("url");
			String USERNAME =flib.getDataFromPropertiesFile("username");
			String PASSWORD =flib.getDataFromPropertiesFile("password");
			//
			
			//Generate random number
			Random random=new Random();
			int randomint = random.nextInt(3000);
			 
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
			//String org_name1=org_name.getText();=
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
			driver.findElement(By.xpath("//img[@src=\"themes/softed/images/select.gif\"]")).click();
			Set<String> set = driver.getWindowHandles();
			Iterator<String> it = set.iterator();
			while(it.hasNext())
			{
				String windowId = it.next();
				driver.switchTo().window(windowId);
				String acturl=driver.getCurrentUrl();
				if(acturl.contains("module=Accounts"))
					
				{
					WebElement search = driver.findElement(By.id("search_txt"));
				Thread.sleep(2000);
				search.click();
				search.sendKeys(orgname);
				driver.findElement(By.xpath("//input[@type='button']")).click();
				driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
					
					break;
					
				}
			}
				

				Set<String> set1 = driver.getWindowHandles();
				Iterator<String> it1 = set1.iterator();
				while(it1.hasNext())
				{
				String windowId1=it1.next();
				driver.switchTo().window(windowId1);

				String acturl1 = driver.getCurrentUrl();
				System.out.println(acturl1);
				if(acturl1.contains("Contacts&action"))
				{
					// System.out.println("hi");
					break;
				}
				}
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String org1 = driver.findElement(By.xpath("//td[contains(text(),'Organization Name')]/following-sibling::td[@id=\"mouseArea_Organization Name\"]")).getText();
				
			System.out.println(org1);
			if(org1.contains(orgname))
			{
				System.out.println("organization name is verified");
			}
			
			
			WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
			Actions act=new Actions(driver);
			act.moveToElement(sign_out).perform();
			driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
			driver.quit();
			

	}

}
