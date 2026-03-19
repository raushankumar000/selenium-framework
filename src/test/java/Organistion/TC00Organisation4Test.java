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

public class TC00Organisation4Test extends BaseClass{
	@Test
	public void organisation4() throws EncryptedDocumentException, IOException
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
		ExcelUtility excel=new ExcelUtility();
		String orgname = excel.toreadTheDataFromExcel("Organisation", 1, 2);
		org.getAccountName().sendKeys(orgname+rando);
		CreateOrgPage orna=new CreateOrgPage(driver);
		WebElement industry = orna.getIndustrydropdown();
		WebDriverUtility  webdu=new WebDriverUtility();
		WebElement Type = orna.getTypeDrop();
		webdu.toHandleDropDown("Chemicals", industry);
		webdu.toHandleDropDown("Customer",Type);
		//save and verify
		org.getSaveorg().click();
		VadlidationofContactsAndOrganistatio0n orgn=new VadlidationofContactsAndOrganistatio0n(driver);
		String orgnamee = orgn.getSavelinkvalorga().getText();
		Assert.assertTrue(orgnamee.contains(orgname+rando));
		
	}

}
