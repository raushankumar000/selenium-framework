package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice4 {
	public static void main(String[] args) {
	//Step 1:- Launch a browser
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	//Step 2:- Login to application with valid credentials
	driver.get("http://localhost:8888/index.php?action=index&module=Home");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("password");
	driver.findElement(By.id("submitButton")).click();
	//Step 3:Navigate to organization link
	driver.findElement(By.linkText("Organizations")).click();
	//Step 4:click on create organization link
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	//Step 5:Create organization with mandatory fields
	Random r=new Random();
	int number = r.nextInt();
	//Step 5:Create organization with mandatory fields
	driver.findElement(By.name("accountname")).sendKeys("marvel"+number);
	//step 6:select Energey in industry drop down
	WebElement industry = driver.findElement(By.name("industry"));
	Select selectindu=new Select(industry);
	selectindu.selectByValue("Energy");
    WebElement Type = driver.findElement(By.name("accounttype"));
    Select type=new Select(Type);
    type.selectByValue("Customer");
   // step 7:save and verify
    driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	if(text.contains("marvel"+number))
	{
		System.out.println(text+ "Is matching");
	}else
	{
		System.out.println(text +"Not Matching");
	}
	driver.quit();
    
}
	
}