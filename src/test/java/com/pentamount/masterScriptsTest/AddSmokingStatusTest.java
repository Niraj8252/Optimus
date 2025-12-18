package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersSmokingStatusPage;
import com.pentamount.genericUtility.BaseClass;

public class AddSmokingStatusTest extends BaseClass {
	@Test
	public void addSmokingStatusTest() {
		String smokingStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 22)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSmokingStatusPage mastersSmokingStatusPage = new MastersSmokingStatusPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSmokingStatusLink();
		mastersSmokingStatusPage.enterSmokingStatusDetails(smokingStatus);
		logger.info("Smoking status Created");

	}
	@Test
	public void updateAddSmokingStatusTest() {
		String smokingStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 22)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSmokingStatusPage mastersSmokingStatusPage = new MastersSmokingStatusPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSmokingStatusLink();
		mastersSmokingStatusPage.clickEditSmokingStatusIcon(smokingStatus, driver);
		mastersSmokingStatusPage.updateSmokingStatus(status);
		logger.info("Smoking status updated");

	}


}
