package evaluation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Seleniumtestng {

	WebDriver driver ;
@Test	(priority=1)
void launchbrowser() {
	
	driver =new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	System.out.println("this is : "+ driver.getTitle());
	
}
	@Test(priority=2)
void registeration() {
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("gender-female")).click();
	driver.findElement(By.id("FirstName")).sendKeys("priyanka");
	driver.findElement(By.id("LastName")).sendKeys("kush");
	driver.findElement(By.id("Email")).sendKeys("kunnu9089@gmail.com");
	driver.findElement(By.id("Company")).sendKeys("masai school");
	driver.findElement(By.id("Password")).sendKeys("4@Ayz7dEmR3wM@V");
	driver.findElement(By.id("ConfirmPassword")).sendKeys("4@Ayz7dEmR3wM@V");
	driver.findElement(By.id("register-button")).sendKeys("4@Ayz7dEmR3wM@V");
	driver.findElement(By.linkText("Log in")).click();
	}
	
	
	@Test(priority=3)
	
	void login() {
		
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("kunnu@9089gmail.com");
	driver.findElement(By.id("Password")).sendKeys("4@Ayz7dEmR3wM@V");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	driver.switchTo().alert().accept();
	}
	
	@Test
	void searchtheproduct(){
		driver.findElement(By.id("small-searchterms")).sendKeys("phone");
		driver.findElement(By.linkText("Search")).click();
	}
	
	
	
}
