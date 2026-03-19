package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoScript2 {
	public static void main(String[] args) throws IOException {
		//to read the data from proprties file
				FileInputStream prfis=new FileInputStream(".\\src\\test\\resources\\CommonData.properties");
				Properties pro=new Properties();
				pro.load(prfis);
				String Browser = pro.getProperty("browser");
				String URL = pro.getProperty("url");
				String Passwoerd = pro.getProperty("password");
				String USERNAME = pro.getProperty("username");
				//Fetch the data from xcel
				FileInputStream fis=new FileInputStream("\\src\\test\\resources\\TestData.xls");
				Workbook wb=WorkbookFactory.create(fis);
				String firs = wb.getSheet("organization").getRow(1).getCell(2).toString();
				//Test Script
				//Step 1:- Launch browser
				WebDriver driver=null;
				if(Browser.equals("chrome"))
				{
					driver =new ChromeDriver();
				}else if(Browser.equals("edge"))
				{
					driver=new EdgeDriver();
				}else if(Browser.equals("firefox"))
				{
					driver=new FirefoxDriver();
				}
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.get(URL);
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(Passwoerd);
				driver.findElement(By.id("submitButton")).click();
				//Step 3:Navigate to organization link
				driver.findElement(By.linkText("Organizations")).click();
				Random r=new Random();
				int mg = r.nextInt(1000);       
				//Step 4:click on create organization link
				driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
				                                                                                                                                     
				//Step 5:Create organization with mandatory fields
				driver.findElement(By.name("accountname")).sendKeys(firs+mg);
				//Step 6: save and verify
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String text = driver.findElement(By.xpath("//span[text()='[ ACC8 ] Rahman -  Organization Information']")).getText();
				if(text.contains(firs+mg))
				{
					System.out.println(text + "Its matching");
				}
				else {
					System.out.println(text+"Not Matching");
				}
				//Setep 6:logout
				WebElement web = driver.findElement(By.xpath("//img[@border='0']"));
				Actions act=new Actions(driver);
				act.moveToElement(web).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();
				
				
	}

}
