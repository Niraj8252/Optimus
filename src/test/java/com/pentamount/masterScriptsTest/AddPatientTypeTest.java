package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterPatientTypePage;
import com.pentamount.genericUtility.BaseClass;

public class AddPatientTypeTest extends BaseClass{
	@Test
	public void addPatientTypeTest() {
		String patientTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 13)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterPatientTypePage masterPatientTypePage = new MasterPatientTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddPatientTypeLink();
		masterPatientTypePage.enterPatientTypeDetails(patientTypeName);
		logger.info("Patient type Created");

	}
	@Test
	public void updatePatientTypeTest() {
		String patientTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 13)+randomString;
		String patientTypeStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterPatientTypePage masterPatientTypePage = new MasterPatientTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddPatientTypeLink(); 
		masterPatientTypePage. clickEditPatientTypeIcon(patientTypeName, driver);
		masterPatientTypePage.updatePatientType(patientTypeStatus);
		logger.info(" Patient type updated");

	}


}
