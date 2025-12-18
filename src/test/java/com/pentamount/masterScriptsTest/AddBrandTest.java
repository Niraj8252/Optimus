package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterBrandPage;
import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.genericUtility.BaseClass;

public class AddBrandTest extends BaseClass {
	@Test
	public void addBrandTest() {
		String brandCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 29)+randomNumber;
	String brandName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 30)+randomNumber;

	MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
	MasterBrandPage masterBrandPage = new MasterBrandPage(driver);

	logger.info("loged in succesfully");
	dashboardPage.clickMasterDataDashboardIcon();
	masterDataDashboardPage.clickAddBrandLink();
	masterBrandPage.enterBrandDetails( brandCode, brandName);
	dashboardPage.clickhomeLogo();
	logger.info("Brand Created");

}
@Test
public void updateAddBrandTest() {
	String brandName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 30)+randomNumber;
	String status = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);

	MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
	MasterBrandPage masterBrandPage = new MasterBrandPage(driver);

	logger.info("loged in succesfully");
	dashboardPage.clickMasterDataDashboardIcon();
	masterDataDashboardPage.clickAddBrandLink();
	masterBrandPage.clickEditBrandIcon(brandName, driver);
	masterBrandPage.updateBrand(status);
	dashboardPage.clickhomeLogo();
	logger.info("Brand updated");

}

}
