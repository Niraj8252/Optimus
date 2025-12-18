package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterStaffRolePage;
import com.pentamount.genericUtility.BaseClass;

public class AddStaffRoleTest extends BaseClass {

	@Test
	public void addStaffRoleTest(){
		String staffRoleCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 4)+randomNumber;
		String staffRoleName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 5)+randomString;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterStaffRolePage masterStaffRolePage = new MasterStaffRolePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddStaffRoleLink();
		masterStaffRolePage.enterStaffRoleDetails(staffRoleCode,staffRoleName);
		logger.info("Staff role created");
	}
	@Test
	public void updateStaffRoleTest() {
		String staffRoleName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 4)+randomString;
		String staffRoleStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);
		
		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterStaffRolePage masterStaffRolePage = new MasterStaffRolePage(driver);
		
		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddStaffRoleLink();
		masterStaffRolePage.clickEditStaffRole(staffRoleName, driver);
		masterStaffRolePage.updateStaffRole(staffRoleStatus);
		logger.info("Staff role updated");
	}

}
