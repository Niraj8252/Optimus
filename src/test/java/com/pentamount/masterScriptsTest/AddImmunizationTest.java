package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersImmunizationPage;
import com.pentamount.genericUtility.BaseClass;

public class AddImmunizationTest extends BaseClass {
	@Test
	public void addImmunizationTest() {
		String immunizationCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 15)+randomNumber;
		String immunizationName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 16)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersImmunizationPage mastersImmunizationPage = new MastersImmunizationPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickImmunizationLink();
		mastersImmunizationPage.enterImmunizationDetails(immunizationCode, immunizationName);
		logger.info("Immunization Created");

	}
	@Test
	public void updateImmunizationTest() {
		String immunizationName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 16)+randomNumber;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersImmunizationPage mastersImmunizationPage = new MastersImmunizationPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickImmunizationLink();
		mastersImmunizationPage.clickEditImmunizationIcon(immunizationName, driver);
		mastersImmunizationPage.updateImmunization(status);
		logger.info("Immunization updated");

	}

}
