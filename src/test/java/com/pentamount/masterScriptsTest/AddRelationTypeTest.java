package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterRelationTypePage;
import com.pentamount.genericUtility.BaseClass;

public class AddRelationTypeTest extends BaseClass {
	@Test
	public void addRelationTypeTest() {
		String relationTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 15)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterRelationTypePage masterRelationTypePage = new MasterRelationTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddRelationTypeLink();
		masterRelationTypePage.enterRelationTypeDetails(relationTypeName);
		logger.info("Relation type Created");

	}
	@Test
	public void updateRelationTypeTest() {
		String relationTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 15)+randomString;
		String relationTypeStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterRelationTypePage masterRelationTypePage = new MasterRelationTypePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddRelationTypeLink(); 
		masterRelationTypePage. clickEditRelationTypeIcon(relationTypeName, driver);
		masterRelationTypePage.updateRelationType(relationTypeStatus);
		logger.info(" Relation type updated");

	}


}
