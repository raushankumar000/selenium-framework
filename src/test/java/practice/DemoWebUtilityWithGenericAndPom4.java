package practice;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import ElementRepository.CreateOrgPage;
import ElementRepository.HeaderInfoPage;
import ElementRepository.Homepage;
import ElementRepository.LoginPage;
import ElementRepository.OrgpagePlus;
import ElementRepository.VadlidationofContactsAndOrganistatio0n;
import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.WebDriverUtility;

public class DemoWebUtilityWithGenericAndPom4 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility excel=new ExcelUtility();
		PropertyFileUtility proprties=new PropertyFileUtility();
		WebDriverUtility webdu=new WebDriverUtility();
		//To read the data from excel
		String orgname = excel.toreadTheDataFromExcel("Organisation", 1, 2);
		
		//To read the data from properties file
		String BROWSER = proprties.toreadDataFromPropertyFile("browser");
		String URL = proprties.toreadDataFromPropertyFile("url");
		String PASSWORD = proprties.toreadDataFromPropertyFile("password");
		String USERNAME = proprties.toreadDataFromPropertyFile("username");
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
						webdu.toMaximize(driver);
						webdu.toWaitForElement(driver);
						//Login to application with valid credentials
					LoginPage lhp=new LoginPage(driver);
						driver.get(URL);
						lhp.getNameLink().sendKeys(USERNAME);
						lhp.getPasswordText().sendKeys(PASSWORD);
						lhp.getSubmitlink().click();
						//Click on organization
						HeaderInfoPage hifo=new HeaderInfoPage(driver);
						hifo.getOrganization().click();
						//Click on organization loop up image
						OrgpagePlus plus=new OrgpagePlus(driver);
						plus.getPlusorgplus().click();
						//Take a random number
						Random r=new Random();
						int rando = r.nextInt(1000);
						//Create organization with mandatory field
						CreateOrgPage org=new CreateOrgPage(driver);
						org.getAccountName().sendKeys(orgname+rando);
						CreateOrgPage orna=new CreateOrgPage(driver);
						WebElement industry = orna.getIndustrydropdown();
						WebElement Type = orna.getTypeDrop();
						webdu.toHandleDropDown("Chemicals", industry);
						webdu.toHandleDropDown("Customer",Type);
						//save and verify
						org.getSaveorg().click();
						VadlidationofContactsAndOrganistatio0n orgn=new VadlidationofContactsAndOrganistatio0n(driver);
						if(orgn.getSavelinkvalorga().isDisplayed())
						{
							System.out.println(orgname+rando);
						}
						else
						{
							System.out.println("Not selected");
						}
						Homepage hp=new Homepage(driver);
						hp.getAdministrtor().click();
						hp.getSingout();
						driver.quit();

		
	}

}
