package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterNationalityPage;
import com.pentamount.genericUtility.BaseClass;

public class AddNationalityTest extends BaseClass {
	@Test
	public void addNamtionalityTest() {
		String nationality = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 9)+randomNumber;
		String idNumberSize = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 10);
		String mobileNumberSize = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 11);
		String countryCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 12);


		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterNationalityPage masterNationalityPage = new MasterNationalityPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddNationalityLink();
		masterNationalityPage.enterNationalityDetails(nationality, idNumberSize, mobileNumberSize, countryCode);
		logger.info("Nationality created");
	}
	
//	@Test
//	public void updateNationalityTest() {
//		String nationality = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 9)+randomNumber;
//		String nationalityStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);
//		
//		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
//		MasterNationalityPage masterNationalityPage = new MasterNationalityPage(driver);
//
//		logger.info("loged in succesfully");
//		dashboardPage.clickMasterDataDashboardIcon();
//		masterDataDashboardPage.clickAddNationalityLink();
//		masterNationalityPage.clickEditNationalityIcon(nationality, driver);
//		masterNationalityPage.updateNationality(nationalityStatus);
//		logger.info("Nationality updated");
//	}

}
