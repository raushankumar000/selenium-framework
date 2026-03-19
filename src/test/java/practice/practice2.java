package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;




import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class practice2 {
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
		Random r=new Random();
		int mg = r.nextInt();        
		//Step 4:click on create organization link
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		                                                                                                                                    
		//Step 5:Create organization with mandatory fields
		driver.findElement(By.name("accountname")).sendKeys("infoys"+mg);
		//Step 6: save and verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String text = driver.findElement(By.xpath("//span[text()='[ ACC8 ] Rahman -  Organization Information']")).getText();
		if(text.contains("infoys"+mg))
		{
			System.out.println(text + "Its matching");
		}
		else {
			System.out.println(text+"Not Matching");
		}
		//Setep 6:logout
		WebElement wb = driver.findElement(By.xpath("//img[@border='0']"));
		Actions act=new Actions(driver);
		act.moveToElement(wb).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();
	}

}
