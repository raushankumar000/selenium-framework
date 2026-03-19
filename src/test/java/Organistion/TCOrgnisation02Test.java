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

public class TCOrgnisation02Test extends BaseClass{
	@Test
	public void NavigateOrgnization() throws EncryptedDocumentException, IOException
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
		ExcelUtility excel=new ExcelUtility();
		String Orgname = excel.toreadTheDataFromExcel("Organisation", 1, 2);
		CreateOrgPage org=new CreateOrgPage(driver);
		org.getAccountName().sendKeys(Orgname+rando);
		org.getSaveorg().click();
		VadlidationofContactsAndOrganistatio0n orgn=new VadlidationofContactsAndOrganistatio0n(driver);
		 String orgnam = orgn.getSavelinkvalorga().getText();
		Assert.assertTrue(orgnam.contains(Orgname));
		}
		
	}


