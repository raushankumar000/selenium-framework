package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoSript001 {
	public static void main(String[] args) throws IOException {
		//to read the data from proprties file
		FileInputStream prfis=new FileInputStream(".\\src\\test\\resources\\CommonData.properties");
		Properties pro=new Properties();
		pro.load(prfis);
		String Browser = pro.getProperty("browser");
		String URL = pro.getProperty("url");
		String Passwoerd = pro.getProperty("password");
		String USERNAME = pro.getProperty("username");
		//To read the data from excel
		FileInputStream efis=new FileInputStream(".\\src\\test\\resources\\TestData.ods");
		Workbook wb=WorkbookFactory.create(efis);
		String LastName = wb.getSheet("contacts").getRow(1).getCell(2).toString();
		//Test Script
		//Step 1:- Launch browser
		WebDriver driver=null;
		if(Browser.equals("chrome"))
		{
			driver =new ChromeDriver();
		}else if(Browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}else if(Browser.equals("firefor"))
		{
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(Passwoerd);
		driver.findElement(By.id("submitButton")).click();
		//Step 3:Navigate to contact link
		driver.findElement(By.linkText("Contacts")).click();
		//step 4:-click on create contact link
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		//Step 5: create contact with mandatory
		driver.findElement(By.name("lastname")).sendKeys(LastName);
		//step 6: save and verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(text.contains(LastName))
		{
			System.out.println("pass");
		}else
		{
			System.out.println("fail");
		}
		WebElement web = driver.findElement(By.xpath("//img[@border='c']"));
		Actions act=new Actions(driver);
		act.moveToElement(web).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();
		
		
		
		
		
		
	}

}
