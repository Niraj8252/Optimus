package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterSourcePage;
import com.pentamount.genericUtility.BaseClass;

public class AddSourceTest extends BaseClass {
	@Test
	public void addSourceTest() {
		String sourceName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 21)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterSourcePage masterSourcePage = new MasterSourcePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSourceLink();
		masterSourcePage.enterSourceDetails(sourceName);
		logger.info("Source Created");

	}
	@Test
	public void updateSourceTest() {
		String sourceName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 21)+randomString;
		String sourceStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterSourcePage masterSourcePage = new MasterSourcePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSourceLink(); 
		masterSourcePage.clickEditSourceIcon(sourceName, driver);
		masterSourcePage.updateSource(sourceStatus);
		logger.info(" Source updated");

	}

}
