package Organistion;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import ElementRepository.CreateOrgPage;
import ElementRepository.HeaderInfoPage;
import ElementRepository.OrgpagePlus;
import ElementRepository.VadlidationofContactsAndOrganistatio0n;
import GenericUtility.BaseClass;
import GenericUtility.ExcelUtility;
import GenericUtility.WebDriverUtility;

public class TC00Organisation3Test extends BaseClass{
@Test
public void ToselectTheOrgan() throws EncryptedDocumentException, IOException
{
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
	//To read the data from excel
	ExcelUtility excel=new ExcelUtility();
	String Orgname = excel.toreadTheDataFromExcel("Organisation", 1, 2);
	org.getAccountName().sendKeys(Orgname+rando);
	CreateOrgPage orna=new CreateOrgPage(driver);
	//Call the method from webdriver
	WebDriverUtility wbd=new WebDriverUtility();
WebElement industry = orna.getIndustrydropdown();
wbd.toHandleDropDown("Chemicals", industry);
//save and verify
org.getSaveorg().click();
VadlidationofContactsAndOrganistatio0n orgn=new VadlidationofContactsAndOrganistatio0n(driver);
String ornvalid = orgn.getSavelinkvalorga().getText();
Assert.assertTrue(ornvalid.contains(Orgname));

}

}
