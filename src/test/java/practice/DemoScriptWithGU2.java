package practice;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;

public class DemoScriptWithGU2 {
	public static void main(String[] args) throws IOException {
		//To read the data from properties file
				PropertyFileUtility pro=new PropertyFileUtility();
			String BROWSER = pro.toreadDataFromPropertyFile("browser");
				String URL = pro.toreadDataFromPropertyFile("url");
				String PASSORD = pro.toreadDataFromPropertyFile("password");
				String USERNAME = pro.toreadDataFromPropertyFile("username");
				//To read the data from excel
				ExcelUtility exUtil=new ExcelUtility();
				String SHEET = exUtil.toreadTheDataFromExcel("Contacts", 1, 2);
				//Script start
				//Step 1:- Launch browser
				WebDriver driver=null;
				if(BROWSER.equals("chrome"))
				{
					driver =new ChromeDriver();
				}else if(BROWSER.equals("edge"))
				{
					driver=new EdgeDriver();
				}else if(BROWSER.equals("firefox"))
				{
					driver=new FirefoxDriver();
				}
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.get(URL);
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSORD);
				driver.findElement(By.id("submitButton")).click();
				//Step 3:Navigate to organization link
				driver.findElement(By.linkText("Organizations")).click();
				Random r=new Random();
				int mg = r.nextInt();        
				//Step 4:click on create organization link
				driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
				//Step 5:Create organization with mandatory fields
				driver.findElement(By.name("accountname")).sendKeys(SHEET+mg);
				//Step 6: save and verify
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(text.contains(SHEET+mg))
				{
					System.out.println(text + "Its matching");
				}
				else {
					System.out.println(text+"Not Matching");
				}
				WebElement web = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
				Actions act=new Actions(driver);
				act.moveToElement(web).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();
	}

}
