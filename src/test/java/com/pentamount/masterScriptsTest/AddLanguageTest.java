package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterLanguagePage;
import com.pentamount.genericUtility.BaseClass;

public class AddLanguageTest extends BaseClass { 
	@Test
	public void addLanguageTest() {
		String languageCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 16);
		String languageName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 17)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterLanguagePage masterLanguagePage = new MasterLanguagePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddLanguageLink();
		masterLanguagePage.enterLanguageDetails(languageCode, languageName);
		logger.info("Language Created");
	}
	@Test
	public void updateLanguageTest() {
		String languageName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 17)+randomNumber;
		String languageStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterLanguagePage masterLanguagePage = new MasterLanguagePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddLanguageLink();
		masterLanguagePage. clickEditLanguageIcon(languageName, driver);
		masterLanguagePage.updateLanguage(languageStatus);
		logger.info("  Language updated");

	}

}
