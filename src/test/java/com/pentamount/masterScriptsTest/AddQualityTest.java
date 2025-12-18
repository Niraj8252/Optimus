package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersQualityPage;
import com.pentamount.genericUtility.BaseClass;

public class AddQualityTest extends BaseClass {
	@Test
	public void addQualityTest() {
		String qualityName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 28)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersQualityPage mastersQualityPage = new MastersQualityPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddQualityLink();
		mastersQualityPage.enterQualityDetails( qualityName);
		logger.info("Quality Created");

	}
	@Test
	public void updateAddQualityTest() {
		String qualityName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 28)+randomString;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersQualityPage mastersQualityPage = new MastersQualityPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddQualityLink();
		mastersQualityPage.clickEditQualityIcon(qualityName, driver);
		mastersQualityPage.updateQuality(status);
		logger.info("Quality updated");

	}

}
