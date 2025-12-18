package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersSmokingTypePage;
import com.pentamount.genericUtility.BaseClass;

public class AddSmokingTypeTest extends BaseClass{
	@Test
	public void addSmokingTypeTest() {
		String smokingType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 23)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSmokingTypePage mastersSmokingTypePage = new MastersSmokingTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSmokingTypeLink();
		mastersSmokingTypePage.enterSmokingTypeDetails(smokingType);
		logger.info("Smoking type Created");

	}
	@Test
	public void updateAddSmokingTypeTest() {
		String smokingType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 23)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSmokingTypePage mastersSmokingTypePage = new MastersSmokingTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSmokingTypeLink();
		mastersSmokingTypePage.clickEditSmokingTypeIcon(smokingType, driver);
		mastersSmokingTypePage.updateSmokingType(status);
		logger.info("Smoking type updated");

	}

}
