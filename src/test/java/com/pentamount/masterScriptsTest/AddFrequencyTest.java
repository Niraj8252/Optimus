package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterFrequencyPage;
import com.pentamount.genericUtility.BaseClass;

public class AddFrequencyTest extends BaseClass{
	@Test
	public void addFrequencyTest() {
		String frequencyName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 0)+randomString;
		String dailyNoOfTimes = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 1);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterFrequencyPage masterFrequencyPage = new MasterFrequencyPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFrequencyLink();
		masterFrequencyPage.enterFrequencyDetails(frequencyName, dailyNoOfTimes);
		logger.info("Frequency Created");

	}
	@Test
	public void updateFrequencyTest() {
		String frequencyName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 1)+randomString;
		String frequencyStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterFrequencyPage masterFrequencyPage = new MasterFrequencyPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddFrequencyLink(); 
		masterFrequencyPage.clickEditFrequencyIcon(frequencyName, driver);
		masterFrequencyPage.updateFrequency(frequencyStatus);
		logger.info("Frequency updated");
	}
}
