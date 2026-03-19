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
import org.openqa.selenium.support.ui.Select;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;

public class DemoScriptwithGU3 {
	public static void main(String[] args) throws IOException {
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
						//Step 3:Navigate to organization link
						driver.findElement(By.linkText("Organizations")).click();
						Random r=new Random();
						int number = r.nextInt();
						//Step 4:click on create organization link
						driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
						//Step 5:Create organization with mandatory fields
						
						driver.findElement(By.name("accountname")).sendKeys(organisa +number);
						//Step 6:select chemical in mandatory field
						
						WebElement insustry = driver.findElement(By.name("industry"));
						Select sele=new Select(insustry);
						sele.selectByValue("Chemicals");
						
						//step 7:save and verify
						driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
						String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
						if(text.contains(organisa+number))
						{
							System.out.println(organisa+"This is  Pass");
						}else
						{
							System.out.println("This is Fail");
						}
					driver.quit();

	}

}
