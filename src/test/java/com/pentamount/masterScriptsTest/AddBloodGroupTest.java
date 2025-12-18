package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterBloodGroupPage;
import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.genericUtility.BaseClass;

public class AddBloodGroupTest extends BaseClass {

	@Test
	public void addBloodGroupTest() {
		String bloodGroupName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 6)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterBloodGroupPage masterBloodGroupPage = new MasterBloodGroupPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddBloodGroupLink();
		masterBloodGroupPage.enterBloodGroupDetails(bloodGroupName);
		logger.info("Blood Group Created");

	}
	@Test
	public void updateBloodGroupTest() {
		String bloodGroupName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 6)+randomString;
		String bloodGroupStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterBloodGroupPage masterBloodGroupPage = new MasterBloodGroupPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddBloodGroupLink ();
		masterBloodGroupPage. clickEditBloodGroupIcon(bloodGroupName, driver);
		masterBloodGroupPage.updateBloodGroup(bloodGroupStatus);
		logger.info(" Blood Group updated");
	}



}
