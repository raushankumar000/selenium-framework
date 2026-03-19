package practice;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;

public class DemoScriptWithGu5 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//To read the data from properties file
		PropertyFileUtility pro=new PropertyFileUtility();
	String BROWSER = pro.toreadDataFromPropertyFile("browser");
		String URL = pro.toreadDataFromPropertyFile("url");
		String PASSORD = pro.toreadDataFromPropertyFile("password");
		String USERNAME = pro.toreadDataFromPropertyFile("username");
		//To read the data from excel
		ExcelUtility exUtil=new ExcelUtility();
		String organisa = exUtil.toreadTheDataFromExcel("Organisation", 1, 2);
		String Contact = exUtil.toreadTheDataFromExcel("Contacts", 1, 2);
		Random r=new Random();
		int random = r.nextInt();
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
				//step 3: Navigate to contact link
				driver.findElement(By.linkText("Contacts")).click();
				//step 4:click on contact look up image
				driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
				//step 5:create contact with contact look up image
				driver.findElement(By.name("lastname")).sendKeys(organisa+random);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String str = driver.getWindowHandle();
				Set<String> getwi = driver.getWindowHandles();
				getwi.remove(str);
				for(String x:getwi)
				{
					driver.switchTo().window(x);
					
					
					
				}
				driver.findElement(By.linkText("Organizations")).click();
				driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
				driver.findElement(By.name("accountname")).sendKeys(Contact+random);
				//save and verify
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(text.contains(organisa+random))
				{
					System.out.println(text + "Its matching");
				}
				else {
					System.out.println(text+"Not Matching");
				}
				driver.quit();
				
		

}
}