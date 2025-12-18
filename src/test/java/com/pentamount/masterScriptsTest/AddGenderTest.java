package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterGenderPage;
import com.pentamount.genericUtility.BaseClass;

public class AddGenderTest extends BaseClass {
	@Test
	public void addGenderTest() {
		String gender = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 7)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterGenderPage masterGenderPage = new MasterGenderPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddGenderLink();
		masterGenderPage.enterGenderDetails(gender);
		logger.info("Gender created");
	}
	@Test
	public void updateGenderTest() {
		String gender = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 7)+randomString;
		String genderStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterGenderPage masterGenderPage = new MasterGenderPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddGenderLink();
		masterGenderPage.clickEditgenderIcon(gender, driver);
		masterGenderPage.updateGender(genderStatus);
		logger.info("Gender updated");
	}

}
