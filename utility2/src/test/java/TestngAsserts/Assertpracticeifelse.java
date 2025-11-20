package TestngAsserts;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assertpracticeifelse {

	@Test
	public void homePage(Method mtd)
	{    
		System.out.println(mtd.getName()+"Test start");
		String expectedPage="Home Pge";
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		String acttitle = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
		System.out.println(acttitle);
		if(acttitle.equals(expectedPage))
		{
			System.out.println(expectedPage+"Page is verified");
		}
		else {
			System.out.println(expectedPage+"Page is not verified");
		}
		System.out.println(mtd.getName()+"Test end");

	}
	@Test
	public void verifylogohomePageTest(Method mtd)
	{
		System.out.println(mtd.getName()+"Test start");
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		boolean status = driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
 		if(status)
		{
			System.out.println("Logo is verified");
		}
		else {
			System.out.println("Logo is not verified");
		}
		System.out.println(mtd.getName()+"Test end");
	}
}
