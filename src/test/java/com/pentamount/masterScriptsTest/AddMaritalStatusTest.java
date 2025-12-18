package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterMaritalStatusPage;
import com.pentamount.genericUtility.BaseClass;

public class AddMaritalStatusTest extends BaseClass {
	@Test
	public void addMaritalStatusTest() {
		String maritalStatusName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 8)+randomNumber;
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterMaritalStatusPage masterMaritalStatusPage = new MasterMaritalStatusPage(driver);
		System.out.println("status" + maritalStatusName);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddMaritalLink();
		masterMaritalStatusPage.enterMaritalDetails(maritalStatusName);
		logger.info("Marital Status created");
	}
	@Test
	public void updateMaritalStatusTest() {
		String maritalStatusName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 8)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterMaritalStatusPage masterMaritalStatusPage = new MasterMaritalStatusPage(driver);
		System.out.println(maritalStatusName);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddMaritalLink();
		masterMaritalStatusPage.clickEditMaritalStatusIcon(maritalStatusName, driver);
		masterMaritalStatusPage.updateMaritalStatus(status);
		logger.info("Marital Status updated");
		
	}

}
