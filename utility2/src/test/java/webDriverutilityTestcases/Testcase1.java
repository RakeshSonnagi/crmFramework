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

public class Testcase1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//create object
		   Fileutility flib=new Fileutility();
		    Excelutility elib = new Excelutility();
		    javautility jlib = new javautility();
		    webDriverutility wlib = new webDriverutility();
				
				
				
			String BROWSER = flib.getDataFromPropertiesFile("browser");
			String URL = flib.getDataFromPropertiesFile("url");
			String USERNAME = flib.getDataFromPropertiesFile("username");
			String PASSWORD = flib.getDataFromPropertiesFile("password");

			
			//Generate random number
			 int randomint = jlib.getRandomNumber();
			 
			//read the script dta from excel file
			String orgname =elib.getDataFromExcel("org",1,2)+randomint;
		     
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
			//implicit wait from webdriver
			wlib.waitForPageLoad(driver);
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();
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
		      System.out.println("organization name and header name both are same ");		
			}
			else
			{
				
			}
			
			String actualname = driver.findElement(By.id("dtlview_Organization Name")).getText();
			
			if(actualname.contains(orgname))
			{
				System.out.println("organization name is perfect");
			}
			
			WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
			Actions act=new Actions(driver);
			act.moveToElement(sign_out).perform();
			driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
			driver.quit();
	}

}
