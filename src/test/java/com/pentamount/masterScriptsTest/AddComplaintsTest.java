package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersComplaintsPage;
import com.pentamount.genericUtility.BaseClass;

public class AddComplaintsTest extends BaseClass{
	@Test
	public void addComplaintsTest() {
		String complaintsCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 13)+randomNumber;
		String complaintsName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 14)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersComplaintsPage mastersComplaintsPage = new MastersComplaintsPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickComplaintsLink();
		mastersComplaintsPage.enterComplaintsDetails(complaintsCode, complaintsName);
		logger.info("Complaints Created");

	}
	@Test
	public void updateComplaintsTest() {
		String complaintsName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 14)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersComplaintsPage mastersComplaintsPage = new MastersComplaintsPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickComplaintsLink();
		mastersComplaintsPage.clickEditComplaintsIcon(complaintsName, driver);
		mastersComplaintsPage.updateComplaints(status);
		logger.info("Complaints updated");

	}

}
