package practice;

import java.time.Duration;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice5 {
	public static void main(String[] args) {
		//Step 1:- Launch a browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Step 2:- Login to application with valid credentials
		driver.get("http://localhost:8888/index.php?action=index&module=Home");
		String str = driver.getWindowHandle();
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();
	//step 3: Navigate to contact link
		driver.findElement(By.linkText("Contacts")).click();
		Random t=new Random();
		int na = t.nextInt(100);
		//step 4:click on contact look up image
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		//step 5:create contact with contact look up image
		driver.findElement(By.name("lastname")).sendKeys("raushan");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Set<String> getwi = driver.getWindowHandles();
		getwi.remove(str);
		for(String x:getwi)
		{
			driver.switchTo().window(x);
			
			
			
		}
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		//driver.findElement(By.name("//img[@alt='Create Organization...']")).sendKeys("Raushsnamamaa");
		driver.findElement(By.name("accountname")).sendKeys("Apna"+na);
		//save and verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(text.contains("Apna"+na))
		{
			System.out.println(text + "Its matching");
		}
		else {
			System.out.println(text+"Not Matching");
		}
		driver.quit();
		
		
		
}
}
