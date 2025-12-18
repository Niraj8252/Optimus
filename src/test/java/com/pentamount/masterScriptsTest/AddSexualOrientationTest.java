package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersSexualOrientationPage;
import com.pentamount.genericUtility.BaseClass;

public class AddSexualOrientationTest extends BaseClass{
	@Test
	public void addSexualOrientationTest() {
		String sexualOrientation = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 21)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSexualOrientationPage mastersSexualOrientationPage = new MastersSexualOrientationPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSexualOrientationLink();
		mastersSexualOrientationPage.enterSexualOrientationDetails(sexualOrientation);
		logger.info("Sexual Orientation Created");

	}
	@Test
	public void updateAddSexualOrientationTest() {
		String sexualOrientation = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 21)+randomString;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersSexualOrientationPage mastersSexualOrientationPage = new MastersSexualOrientationPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddSexualOrientationLink();
		mastersSexualOrientationPage.clickEditSexualOrientationIcon(sexualOrientation, driver);
		mastersSexualOrientationPage.updateSexualOrientation(status);
		logger.info("Sexual Orientation updated");

	}

}
