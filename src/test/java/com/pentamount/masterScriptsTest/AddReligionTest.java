package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterReligionPage;
import com.pentamount.genericUtility.BaseClass;

public class AddReligionTest extends BaseClass {
	@Test
	public void addReligionTest() {
		String religionName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 14)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterReligionPage masterReligionPage = new MasterReligionPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddReligionLink();
		masterReligionPage.enterReligionDetails(religionName);
		logger.info("Religion Created");

	}
	@Test
	public void updateReligionTest() {
		String religionName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 14)+randomNumber;
		String religionStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterReligionPage masterReligionPage = new MasterReligionPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddReligionLink(); 
		masterReligionPage. clickEditReligionIcon(religionName, driver);
		masterReligionPage.updateReligion(religionStatus);
		logger.info(" Religion updated");

	}
}
