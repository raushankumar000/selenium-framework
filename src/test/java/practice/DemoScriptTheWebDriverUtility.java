package practice;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.WebDriverUtility;

public class DemoScriptTheWebDriverUtility {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility ecelU=new ExcelUtility();
		PropertyFileUtility proF=new PropertyFileUtility();
		WebDriverUtility wbd=new WebDriverUtility();
		String DataExcel = ecelU.toreadTheDataFromExcel("Contacts", 1, 2);
		String Browser = proF.toreadDataFromPropertyFile("browser");
		String Url = proF.toreadDataFromPropertyFile("url");
		String Username = proF.toreadDataFromPropertyFile("username");
		String Password = proF.toreadDataFromPropertyFile("password");
		PropertyFileUtility pro=new PropertyFileUtility();
		String BROWSER = pro.toreadDataFromPropertyFile("browser");
			String URL = pro.toreadDataFromPropertyFile("url");
			String PASSORD = pro.toreadDataFromPropertyFile("password");
			String USERNAME = pro.toreadDataFromPropertyFile("username");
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
					wbd.toMaximize(driver);
					wbd.toWaitForElement(driver);
					driver.get(URL);
					driver.findElement(By.name("user_name")).sendKeys(Username);
					driver.findElement(By.name("user_password")).sendKeys(Password);
					driver.findElement(By.id("submitButton")).click();
					//Step 3:Navigate to contact link
					driver.findElement(By.linkText("Contacts")).click();
					//step 4:-click on create contact link
					driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
					//Step 5: create contact with mandatory
					driver.findElement(By.name("lastname")).sendKeys( DataExcel);
					//step 6: save and verify
					driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
					String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
					if(text.contains( DataExcel))
					{
						System.out.println(DataExcel+".......pass");
					}else
					{
						System.out.println( DataExcel+".....fail");
					}
					WebElement web = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
					wbd.toMouseHover(driver, web);
					driver.findElement(By.linkText("Sign Out")).click();
					driver.quit();

		
		
	}

}
