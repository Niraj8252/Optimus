package com.pentamount.masterScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.MasterDataDashboardPage;
import com.pentamount.elementRepository.MasterMedicinePage;
import com.pentamount.elementRepository.MedicineListPage;
import com.pentamount.genericUtility.BaseClass;

public class AddMedicineTest extends BaseClass {
	@Test
	public void addMedicineTest() {
		String medicineCode = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 2)+randomNumber;
		String medicineName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 3)+randomNumber;
		String medicineType = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 4);


		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MedicineListPage medicineListPage = new MedicineListPage(driver);
		MasterMedicinePage masterMedicinePage = new MasterMedicinePage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddMedicineListLink();
		medicineListPage.clickNewMedicineButton();
		masterMedicinePage.enterMedicineDetails(medicineCode, medicineName, medicineType);
		logger.info("Medicine Created");

	}
	@Test
	public void updateMedicineTest() {
		String medicineName = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 19, 3)+randomNumber;
		String medicineStatus = excelFileUtility.getDataFromExcelFile("Master Data Dashboard", 4, 0);

		MasterDataDashboardPage masterDataDashboardPage = new MasterDataDashboardPage(driver);
		MedicineListPage medicineListPage = new MedicineListPage(driver);
		MasterMedicinePage masterMedicinePage = new MasterMedicinePage(driver);
		
		logger.info("loged in succesfully");
		dashboardPage.clickMasterDataDashboardIcon();
		masterDataDashboardPage.clickAddMedicineListLink(); 
		medicineListPage.clickEditMedicineIcon(medicineName, driver);
		masterMedicinePage.updateMedicine(medicineStatus);
		logger.info("Medicine updated");
	}

}
