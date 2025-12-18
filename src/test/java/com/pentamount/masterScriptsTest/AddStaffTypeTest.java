package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterStaffTypePage;
import com.pentamount.genericUtility.BaseClass;

public class AddStaffTypeTest extends BaseClass {
	
	@Test
	public void addStaffTypeTest() {
		String staffTypeCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 2);
		String staffTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 3)+randomString;
		
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterStaffTypePage masterStaffTypePage = new MasterStaffTypePage(driver);
		
		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickStaffTypeLink();
		masterStaffTypePage.enterStaffTypeDetails(staffTypeCode, staffTypeName);
		logger.info("Staff type created");
	}
	
	@Test
	public void updateStaffType() {
	String staffTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 3)+randomString;
	String staffTypeStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);
	
	MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
	MasterStaffTypePage MasterStaffTypePage = new MasterStaffTypePage(driver);
	
	logger.info("loged in succesfully");
	dashboardPage.clickMasterDataDashboardIcon();
	masterDataDashboardPage.clickStaffTypeLink();
	MasterStaffTypePage.clickEditStaffType(staffTypeName, driver);
	MasterStaffTypePage.updateStaffType(staffTypeStatus);
	logger.info("Staff type updated");
   }
}
