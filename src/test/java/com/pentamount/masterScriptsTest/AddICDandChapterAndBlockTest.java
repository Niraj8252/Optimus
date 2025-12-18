package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterBlockPage;
import com.pentamount.elementRepository.MasterChapterPage;
import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterICDPage;
import com.pentamount.genericUtility.BaseClass;

public class AddICDandChapterAndBlockTest extends BaseClass {
	@Test(priority = 1)
	public void addChapterTest() {
		String chapterName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 5)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterChapterPage masterChapterPage = new MasterChapterPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddChapterLink();
		masterChapterPage.enterChapterDetails(chapterName);
		logger.info("Chapter Created");

	}
//	@Test(priority = 2)
//	public void updateChapterTest() {
//		String chapterName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 5)+randomNumber;
//		String chapterStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);
//
//		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
//		MasterChapterPage masterChapterPage = new MasterChapterPage(driver);
//
//		logger.info("loged in succesfully");
//		dashboardPage.clickMasterDataDashboardIcon();
//		masterDataDashboardPage.clickAddChapterLink(); 
//		masterChapterPage.clickEditChapterIcon(chapterName, driver);
//		masterChapterPage.updateChapter(chapterStatus);
//		logger.info("Chapter updated");
//	}
	@Test(priority = 3)
	public void addBlockTest() {
		String chapterName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 5)+randomNumber;
		String blockName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 6)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterBlockPage masterBlockPage = new MasterBlockPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddBlockLink();
		masterBlockPage.enterBlockDetails(chapterName, blockName);
		logger.info("Block Created");

	}
//	@Test(priority = 4)
//	public void updateBlockTest() {
//		String blockName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 6)+randomNumber;
//		String blockStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 0);
//
//		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
//		MasterBlockPage masterBlockPage = new MasterBlockPage(driver);
//
//		logger.info("loged in succesfully");
//		dashboardPage.clickMasterDataDashboardIcon();
//		masterDataDashboardPage.clickAddBlockLink(); 
//		masterBlockPage.clickEditBlockIcon(blockName, driver);
//		masterBlockPage.updateBlock(blockStatus);
//		logger.info("Block updated");
//	}

	@Test(priority = 5)
	public void addICD() {
		String icdTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 7);
		String chapterName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 5)+randomNumber;
		String blockName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 6)+randomNumber;
		String icdCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 8);
		String icdName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 9);
		
				MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
				MasterICDPage masterICDPage = new MasterICDPage(driver);
		
				logger.info("loged in succesfully");
				dashboardPage.clickMasterDataDashboardIcon();
				masterDataDashboardPage.clickICDLink();
				masterICDPage.enterICDDetails(icdTypeName, chapterName, blockName, icdCode, icdName);
				logger.info("Icd  Created");
	}
	
}
