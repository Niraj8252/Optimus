package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersROSdetailsPage;
import com.pentamount.elementRepository.MastersROSheadPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class AddROSHeadTest extends BaseClass {
	@Test(priority = 1)
	public void addROSHeadTest() {
		String rosheadCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 17)+randomNumber;
		String rosheadName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 18)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersROSheadPage mastersROSheadPage = new MastersROSheadPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickROSheadLink();
		mastersROSheadPage.enterROSheadDetails(rosheadCode, rosheadName);
		logger.info("ROShead Created");

	}
//	@Test
//	public void updateROSHeadTest() {
//		String rosheadName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 17)+randomString;
//		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);
//
//		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
//		MastersROSheadPage mastersROSheadPage = new MastersROSheadPage(driver);
//
//		logger.info("loged in succesfully");
//		dashboardPage.clickMasterDataDashboardIcon();
//		masterDataDashboardPage.clickROSheadLink();
//		mastersROSheadPage.clickEditROSheadIcon(rosheadName, driver);
//		mastersROSheadPage.updateROShead(status);
//		logger.info("ROShead updated");
//
//	}
	@Test(priority = 2)
	public void addROSDetailsTest() {
		String rosheadCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 17)+randomNumber;
		String rosheadName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 17)+randomString;
		String rosDetailsCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 19)+randomNumber;
		String rosDetailsName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 20)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersROSdetailsPage mastersROSdetailsPage = new MastersROSdetailsPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickROSDetailsLink();
		WebDriverUtility.getInstance().refreshPage(driver);
		mastersROSdetailsPage.enterROSDetailsDetails(rosheadCode, rosheadName, rosDetailsCode, rosDetailsName);
		logger.info("ROS Details Created");

	}

}
