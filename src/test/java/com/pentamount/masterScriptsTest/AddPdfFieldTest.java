package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterPdfFieldPage;
import com.pentamount.genericUtility.BaseClass;

public class AddPdfFieldTest extends BaseClass{
	@Test
	public void addPdfFieldTest() {
		String pdfFieldType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 22);
		String pdfFieldName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 23)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterPdfFieldPage masterPdfFieldPage = new MasterPdfFieldPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddPdfFieldLink();
		masterPdfFieldPage.enterPdfFieldDetails(pdfFieldType, pdfFieldName);
		logger.info("Pdf Field Created");

	}
	@Test
	public void updatePdfFieldTest() {
		String pdfFieldName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 23 )+randomString;
		String pdfFieldStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterPdfFieldPage masterPdfFieldPage = new MasterPdfFieldPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddPdfFieldLink(); 
		masterPdfFieldPage.clickEditPdfFieldIcon(pdfFieldName, driver);
		masterPdfFieldPage.updatePdfField(pdfFieldStatus);
		logger.info(" Pdf Field updated");

	}

}
