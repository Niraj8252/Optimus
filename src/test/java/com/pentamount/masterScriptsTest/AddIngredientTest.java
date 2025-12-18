package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterIngredientPage;
import com.pentamount.genericUtility.BaseClass;

public class AddIngredientTest extends BaseClass{
	@Test
	public void addIngredientTest() {
		String ingredientCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 0)+randomNumber;
		String ingredientName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 1)+randomNumber;

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterIngredientPage masterIngredientPage = new MasterIngredientPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddIngredientLink();
		masterIngredientPage.enterIngredientDetails(ingredientCode, ingredientName);
		logger.info("Ingredient Created");

	}
	@Test
	public void updateIngredientTest() {
		String IngredientName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 1)+randomNumber;
		String ingredientStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MasterIngredientPage masterIngredientPage = new MasterIngredientPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddIngredientLink(); 
		masterIngredientPage.clickEditIngredientIcon(IngredientName, driver);
		masterIngredientPage.updateIngredient(ingredientStatus);
		logger.info("Ingredient updated");
	}

}
