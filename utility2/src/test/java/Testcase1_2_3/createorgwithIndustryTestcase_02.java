package Testcase1_2_3;

 import java.io.IOException;
import java.time.Duration;
 import java.util.Random;

 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createorgwithIndustryTestcase_02 {

	public static void main(String[] args) throws IOException {
  
		//read the data from properties files
		//create object
		
		Fileutility flib= new Fileutility();
		Excelutility elib=new Excelutility();
				
				
			String BROWSER =flib.getDataFromPropertiesFile("browser");
			String URL = flib.getDataFromPropertiesFile("url");
			String USERNAME = flib.getDataFromPropertiesFile("username");
			String PASSWORD =flib.getDataFromPropertiesFile("password");
			//
			
			//Generate random number
			Random random=new Random();
			int randomint = random.nextInt(1000);
			 
			//read the script dta from excel file
			 String orgname=elib.getDataFromExcel("org",4,2)+randomint;
			 String industry = elib.getDataFromExcel("org",4,4);
			  String type = elib.getDataFromExcel("org",4,5);
			 
			 
			 
			 
			 
		 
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
				System.out.println(type +"Information is pass"); 
			 }
			 else
			 {
				 System.out.println(type +"Information is fail");
			 }
			
			WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
			Actions act=new Actions(driver);
			act.moveToElement(sign_out).perform();
			driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
			driver.quit();
	}

}
