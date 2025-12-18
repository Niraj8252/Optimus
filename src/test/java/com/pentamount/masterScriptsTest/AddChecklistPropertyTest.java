package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterChecklistPropertyPage;
import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class AddChecklistPropertyTest extends BaseClass {
	@Test
	public void addChecklistPropertyTest() {
		String checklistPropertyName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 34)+randomNumber;
		String checklistPropertyRadioButtonTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 34)+randomNumber;
		String checklistType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 35);
		String checklistTypeRadio = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 35);
		String standardCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 36);
		String radioButtonListName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 37);
		String radioButtonValue = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 38);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterChecklistPropertyPage masterChecklistPropertyPage = new MasterChecklistPropertyPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddChecklistPropertyLink();
		masterChecklistPropertyPage.enterChecklistTextTypeDetails(checklistPropertyName, checklistType, standardCode, checklistPropertyName);
		WebDriverUtility.getInstance().waitUntilElementVisible(masterChecklistPropertyPage.getchecklistPropertyNameInputFieldElement());
		masterChecklistPropertyPage.enterChecklistRadioButtonListTypeDetails(checklistPropertyRadioButtonTypeName, checklistTypeRadio, standardCode, checklistPropertyRadioButtonTypeName, radioButtonListName, radioButtonValue);
		logger.info("Checklist Property Created");
		
	}
	@Test
	public void updateChecklistPropertyTest() {
		String checklistPropertyRadioButtonTypeName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 34)+randomNumber;
		String radioButtonListName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 37)+randomNumber;
		String radioButtonValue = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 3, 38)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterChecklistPropertyPage masterChecklistPropertyPage = new MasterChecklistPropertyPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddChecklistPropertyLink();
		masterChecklistPropertyPage.clickEditChecklistPropertyIcon(checklistPropertyRadioButtonTypeName, driver);
		masterChecklistPropertyPage.updateChecklistProperty( radioButtonListName, radioButtonValue);
		logger.info("Checklist Property Updated");

	}
}
