package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterAssessmentPage;
import com.pentamount.elementRepository.MasterAssessmentScreenPage;
import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterFallRiskPage;
import com.pentamount.elementRepository.MasterFallRiskScreenPage;
import com.pentamount.genericUtility.BaseClass;

public class AddAssessmentMethodTest extends BaseClass{
	@Test
	public void addAssessmentMethodTest() {
		String assessmentName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 24)+randomNumber;
		String assessmentType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 25);
		String forms = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 26);
		String levelName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 27);
		String levelStart = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 28);
		String levelEnd = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 29);
		String levelIndicator = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 30);


		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterAssessmentPage masterAssessmentPage = new MasterAssessmentPage(driver);
		MasterAssessmentScreenPage masterAssessmentScreenPage = new MasterAssessmentScreenPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddAssessmentMethodLink();
		masterAssessmentPage.clickNewAssessmentButton();
		masterAssessmentScreenPage.enterAssessmentMethodDetails(assessmentName, assessmentType, forms, levelName, levelStart, levelEnd, levelIndicator);
		logger.info("Assessment Method Created");

	}
//	@Test
//	public void updateAssessmentMethodTest() {
//		String assessmentName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 24)+randomNumber;
//		String levelName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 27)+randomNumber;
//		String levelStart = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 28)+randomNumber;
//		String levelEnd = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 29)+randomNumber;
//
//		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
//		MasterAssessmentPage masterAssessmentPage = new MasterAssessmentPage(driver);
//		MasterAssessmentScreenPage masterAssessmentScreenPage = new MasterAssessmentScreenPage(driver);
//
//		logger.info("loged in succesfully");
//		dashboardPage.clickMasterDataDashboardIcon();
//		masterDataDashboardPage.clickAddAssessmentMethodLink(); 
//		masterAssessmentPage.clickEditAssessmentMethodIcon(assessmentName, driver);
//		masterAssessmentScreenPage.updateAssessmentMethod(levelName, levelStart, levelEnd);
//		logger.info("Assessment method updated");
//	}
	@Test/*(dependsOnMethods = "addAssessmentMethodTest")*/
	public void addFallRiskTest() {
	String fallRiskName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 31)+randomString;
	String assessmentMethod = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 24)+randomNumber;
	String answer = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 32);
	String score = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 33);

	MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
	MasterFallRiskPage masterFallRiskPage = new MasterFallRiskPage(driver);
	MasterFallRiskScreenPage masterFallRiskScreenPage = new MasterFallRiskScreenPage(driver);

	logger.info("loged in succesfully");
	dashboardPage.clickMasterDataDashboardIcon();
	masterDataDashboardPage.clickAddFallRiskLink();
	masterFallRiskPage.clickNewFallRiskButton();
	masterFallRiskScreenPage.enterFallRiskDetails(fallRiskName, assessmentMethod, answer, score);
	logger.info("Fall risk Created");
}
@Test
public void updateFallRiskTest() {
	String fallRiskName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 31)+randomString;
	String answer = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 32)+randomNumber;
	String score = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 33)+randomNumber;

	MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
	MasterFallRiskPage masterFallRiskPage = new MasterFallRiskPage(driver);
	MasterFallRiskScreenPage masterFallRiskScreenPage = new MasterFallRiskScreenPage(driver);

	logger.info("loged in succesfully");
	dashboardPage.clickMasterDataDashboardIcon();
	masterDataDashboardPage.clickAddFallRiskLink(); 
	masterFallRiskPage.clickEditFallRiskIcon(fallRiskName, driver);
	masterFallRiskScreenPage.updateFallRisk(answer, score);
	logger.info("Fall risk updated");
}

}
