package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MastersFunctionsPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class AddFunctionsTest extends BaseClass{
	@Test
	public void addFunctionsTest() {
		String functionCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 26)+randomNumber;
		String functionName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 27)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersFunctionsPage mastersFunctionsPage = new MastersFunctionsPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFunctionsLink();
		mastersFunctionsPage.enterFunctionsDetails(functionCode, functionName);
		dashboardPage.clickhomeLogo();
		logger.info("Function Created");

	}
	@Test
	public void updateAddFunctionsTest() {
		String functionName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 27)+randomString;
		String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MastersFunctionsPage mastersFunctionsPage = new MastersFunctionsPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFunctionsLink();
		WebDriverUtility.getInstance().scrollToSpecificHeight("500");
		mastersFunctionsPage.clickEditFunctionsIcon(functionName, driver);
//		mastersFunctionsPage.clickEdit(functionName, driver);
		mastersFunctionsPage.updateFunctions(status);
		dashboardPage.clickhomeLogo();
		logger.info("Function updated");

	}

}
