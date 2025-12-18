package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersAllergyCategoryPage;
import com.pentamount.elementRepository.MastersSubstancePage;
import com.pentamount.genericUtility.BaseClass;

public class AddAllergyAndAddSubstanceTest extends BaseClass{
	@Test
	public void addAllergyTest() {
		String allergyCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 10)+randomNumber;
		String allergyName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 11)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersAllergyCategoryPage mastersAllergyCategoryPage = new MastersAllergyCategoryPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAllergyCategoryLink();
		mastersAllergyCategoryPage.enterAllergyDetails(allergyCode, allergyName);
		logger.info("Allergy category Created");

	}

	@Test
	public void addSubstanceTest() {
		String allergyCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 10)+randomNumber;
		String allergyName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 11)+randomNumber;
		String substanceName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 12)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSubstancePage mastersSubstancePage = new MastersSubstancePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickSubstanceLink();
		mastersSubstancePage.enterSubstanceDetails(allergyCode+" "+allergyName, substanceName);
		logger.info("Substance Created");

	}
}
