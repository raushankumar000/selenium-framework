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
import org.openqa.selenium.support.ui.Select;

public class DemoPractice4 {
	public static void main(String[] args) throws IOException {
		//to read the data from proprties file
		FileInputStream prfis=new FileInputStream(".\\src\\test\\resources\\CommonTestData.Properties");
		Properties pro=new Properties();
		pro.load(prfis);
		String Browser = pro.getProperty("browser");
		String URL = pro.getProperty("url");
		String Passwoerd = pro.getProperty("password");
		String USERNAME = pro.getProperty("username");
		//To read the data from excel
		FileInputStream efis=new FileInputStream(".\\src\\test\\resources\\TestData2.xlsx");
		Workbook wb=WorkbookFactory.create(efis);
		String LastName = wb.getSheet("Organisation").getRow(1).getCell(2).toString();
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
		//Step 3:Navigate to organization link
		driver.findElement(By.linkText("Organizations")).click();
		//Step 4:click on create organization link
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		//Step 5:Create organization with mandatory fields
		Random r=new Random();
		int number = r.nextInt();
		//Step 5:Create organization with mandatory fields
		driver.findElement(By.name("accountname")).sendKeys(LastName+number);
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
		if(text.contains(LastName+number))
		{
			System.out.println(text+ "Is matching");
		}else
		{
			System.out.println(text +"Not Matching");
		}
		driver.quit();
	}

}
