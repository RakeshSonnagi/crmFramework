package task111;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class task1 {

	public static void main(String[] args) {
	    ChromeDriver driver = new ChromeDriver();
	    driver.get("https://testautomationpractice.blogspot.com/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    Actions act= new Actions(driver);
	    WebElement ele1 = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
	    act.scrollToElement(ele1).perform();
	//String firefoxnetwork = driver.findElement(By.xpath("//td[contains(text(),'Internet')]/../td[contains(text(),' Mbps')]")).getText();
		String firefoxnetwork = driver.findElement(By.xpath(" //td[contains(text(),'Internet')]/parent::tr/td[contains(text(),'Mbps')]")).getText();

       
	    System.out.println(firefoxnetwork);
	   // driver.quit();
	    
	}

}
