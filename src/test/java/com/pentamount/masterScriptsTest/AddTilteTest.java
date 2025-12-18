package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterTitlePage;
import com.pentamount.genericUtility.BaseClass;

public class AddTilteTest extends BaseClass{
	
	@Test
	public void addTitleTest() {
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterTitlePage masterTitlePage = new MasterTitlePage(driver);
		String titleMaster = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 1)+randomString;
		
		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddTitleLink();
		masterTitlePage.enterTitle(titleMaster);
		logger.info("Title created");
	}

	@Test
	public void updateTitleTest() {
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterTitlePage masterTitlePage = new MasterTitlePage(driver);
		String titleMaster = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 1)+randomString;
		String titleStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);
		
		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddTitleLink();
		masterTitlePage.clickEditTitle(titleMaster, driver);
		masterTitlePage.updateTitle(titleStatus);
		logger.info("Title Updated successfully");
	}
}
