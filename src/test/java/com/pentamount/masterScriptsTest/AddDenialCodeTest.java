package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterDenialCodePage;
import com.pentamount.genericUtility.BaseClass;

public class AddDenialCodeTest extends BaseClass{
	@Test
	public void addDenialCodeTest() {
		String denialCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 19);
		String denialCodeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 20)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterDenialCodePage masterDenialCodePage = new MasterDenialCodePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddDenialCodeLink();
		masterDenialCodePage.enterDenialCodeDetails(denialCode, denialCodeName);
		logger.info("Denial Code Created");

	}
	@Test
	public void updateDenialCodeTest() {
		String denialCodeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 20)+randomNumber;
		String denialCodeStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterDenialCodePage masterDenialCodePage = new MasterDenialCodePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddDenialCodeLink();
		masterDenialCodePage. clickEditDenialCodeIcon(denialCodeName, driver);
		masterDenialCodePage.updateDenialCode(denialCodeStatus);
		logger.info(" Denial Code updated");

	}

}
