package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterEmployemntPage;
import com.pentamount.genericUtility.BaseClass;

public class AddEmploymentStatusTest extends BaseClass{
	@Test
	public void addEmploymentStatusTest() {
		String employmentStatusName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 18)+randomNumber;
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterEmployemntPage masterEmployemntPage = new MasterEmployemntPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddEmploymentLink();
		masterEmployemntPage.enterEmploymentStatusDetails(employmentStatusName);
		logger.info("Emplyment Status created");

	}
	@Test
	public void updateEmploymentStatusTest() {
		String employmentStatusName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 18)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterEmployemntPage masterEmployemntPage = new MasterEmployemntPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddEmploymentLink();
		masterEmployemntPage. clickEditEmploymentStatusIcon(employmentStatusName, driver);
		masterEmployemntPage.updateEmploymentStatus(status);
		logger.info("Emplyment Status updated");

	}

}
