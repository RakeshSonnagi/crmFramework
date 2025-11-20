package TestngAsserts;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void homePage(Method mtd)
	{    
		System.out.println(mtd.getName()+"Test start");
		String expectedPage="Home";
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		String acttitle = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
		System.out.println(acttitle);
		//Hard assert
	    Assert.assertEquals(acttitle, expectedPage);
	    driver.close();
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
 		//Assert.assertEquals(true, status);
 		Assert.assertTrue(status); 
		driver.close();
		System.out.println(mtd.getName()+"Test end");
	}
}
