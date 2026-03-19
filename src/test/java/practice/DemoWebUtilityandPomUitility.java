package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import ElementRepository.ContactinfoPage;
import ElementRepository.ContactsPage;
import ElementRepository.Homepage;
import ElementRepository.LoginPage;
import ElementRepository.VadlidationofContactsAndOrganistatio0n;
import GenericUtility.ExcelUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.WebDriverUtility;

public class DemoWebUtilityandPomUitility {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility excel=new ExcelUtility();
		PropertyFileUtility proprties=new PropertyFileUtility();
		WebDriverUtility webdu=new WebDriverUtility();
		//To read the data from excel
		String contacts = excel.toreadTheDataFromExcel("Contacts", 1, 2);
		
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
						//navigate to contacts link
						ContactinfoPage info=new ContactinfoPage(driver);
						info.getLinktextContacts().click();
						//click on contact look up image
						info.getContactlookup().click();
						//Create contact with mandatry field
						info.getLastname().sendKeys(contacts);
						//save and verify
						info.getSavelink().click();
						//logout
						Homepage hp=new Homepage(driver);
						hp.getAdministrtor().click();
						hp.getSingout().click();
					VadlidationofContactsAndOrganistatio0n val=new VadlidationofContactsAndOrganistatio0n(driver);
						WebElement validationcon = val.getSavelinkContact();
					driver.quit();
						
						
		
		
	}

}
