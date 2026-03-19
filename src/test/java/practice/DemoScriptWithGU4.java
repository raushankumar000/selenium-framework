package practice;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;

public class DemoScriptWithGU4 {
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
				driver.findElement(By.linkText("Organizations")).click();
				//Step 4:click on create organization link
				driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
				//Step 5:Create organization with mandatory fields
				Random r=new Random();
				int number = r.nextInt();
				//Step 5:Create organization with mandatory fields
				driver.findElement(By.name("accountname")).sendKeys(organisa+number);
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
				if(text.contains(organisa+number))
				{
					System.out.println(text+"+"+ "Is matching");
				}else
				{
					System.out.println(text +"+"+"Not Matching");
				}
				driver.quit();

	}

}
