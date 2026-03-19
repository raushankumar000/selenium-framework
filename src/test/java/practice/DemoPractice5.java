package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoPractice5 {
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
		String contac = wb.getSheet("Contacts").getRow(1).getCell(2).toString();
		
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
		Random r=new Random();
		int number = r.nextInt();
		//step 3: Navigate to contact link
		driver.findElement(By.linkText("Contacts")).click();
				//step 4:click on contact look up image
				driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
				//step 5:create contact with contact look up image
				driver.findElement(By.name("lastname")).sendKeys(contac+number);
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
				//driver.findElement(By.name("//img[@alt='Create Organization...']")).sendKeys("Raushsnamamaa");
				driver.findElement(By.name("accountname")).sendKeys(LastName+number);
				//save and verify
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(text.contains( LastName+number))
				{
					System.out.println(text + "Its matching");
				}
				else {
					System.out.println(text+"Not Matching");
				}
				driver.quit();
	}

}
