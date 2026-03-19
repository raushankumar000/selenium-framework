package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import ElementRepository.Homepage;
import ElementRepository.LoginPage;

public class BaseClass {
	PropertyFileUtility pro=new PropertyFileUtility();
	ExcelUtility excel=new ExcelUtility();
	WebDriverUtility webd=new WebDriverUtility();
	public WebDriver driver;
	public static WebDriver sDriver;//Listeners
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Database conection got eastablisted");
	}
	//@Parameters("browser")
	//@BeforeTest
	@BeforeClass
	public void beforeClassConfig(/*BROWSER*/) throws IOException {
		String BROWSER = pro.toreadDataFromPropertyFile("browser");
		String URL = pro.toreadDataFromPropertyFile("url");
		

		// launch broswer

		if (BROWSER.equals("chrome")) {// Property File
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		System.out.println("Browser got Launched");
       sDriver =driver;//Listeners
		webd.toMaximize(driver);
		webd.toWaitForElement(driver);
		driver.get(URL);
	}
	@BeforeMethod //To login
	public void beforeMethodConfi() throws IOException
	{
		String USERNAME = pro.toreadDataFromPropertyFile("username");
		String PASSWORD = pro.toreadDataFromPropertyFile("password");
		LoginPage lp=new LoginPage(driver);
		lp.getNameLink().sendKeys(USERNAME);
		lp.getPasswordText().sendKeys(PASSWORD);
		lp.getSubmitlink().click();
	}
	
	@AfterMethod
	public void afterMethodConfi()
	{
		Homepage hp=new Homepage(driver);
		webd.toMouseHover(driver, hp.getAdministrtor());
		hp.getSingout().click();
	}
	@AfterClass
	public void afterClassCofi()
	{
		driver.quit();
		System.out.println("Browser got closed");
	}

	@AfterSuite
	public void afterSuite()
	{
		System.out.println("Datbase got disconected");
	}

}
