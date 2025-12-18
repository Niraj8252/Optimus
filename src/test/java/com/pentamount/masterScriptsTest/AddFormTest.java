package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersFormPage;
import com.pentamount.genericUtility.BaseClass;

public class AddFormTest extends BaseClass {
	@Test
	public void addFormTest() {
		String formCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 24)+randomNumber;
		String formName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 25)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersFormPage mastersFormPage = new MastersFormPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFormLink();
		mastersFormPage.enterFormDetails(formCode, formName);
		logger.info("Form Created");

	}
	@Test
	public void updateAddFormTest() {
		String formName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 25)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersFormPage mastersFormPage = new MastersFormPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFormLink();
		mastersFormPage.clickEditFormIcon(formName, driver);
		mastersFormPage.updateForm(status);
		logger.info("Form updated");

	}

}
