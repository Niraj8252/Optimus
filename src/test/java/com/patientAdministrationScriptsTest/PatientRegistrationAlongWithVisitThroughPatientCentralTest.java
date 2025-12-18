package com.patientAdministrationScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.PatientListPage;
import com.pentamount.elementRepository.VisitScreenPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class PatientRegistrationAlongWithVisitThroughPatientCentralTest extends BaseClass{
	@Test
	public void patientRegistrationAlongWithVisitThroughPatientCentralTest() throws InterruptedException {
		String title = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 0);
		String firstName = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 1)+randomString;
		String lastName = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 2)+randomString;
		String gender = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 3);
		String dob = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 4);
		String nationality = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 5);
		String mobileNumber = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 6)+randomNumber;
		String idNumber = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 7)+randomNumber;
		String gmail = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 8);
		
		String departmentName = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 5);
		String providerName = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 6);
		String locationName = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 7);

		PatientListPage patientListPage = new PatientListPage(driver);
		VisitScreenPage visitScreenPage = new VisitScreenPage(driver);
	
		logger.info("loged in succesfully");
		dashboardPage.clickPatientCentralIcon();
		patientListPage.clickQuickRegistrationButton();
		patientListPage.enterPatientAndVisitDetails(title, firstName, lastName, gender, dob, nationality,mobileNumber, idNumber, gmail);
		WebDriverUtility.getInstance().waitUntilElementVisible(visitScreenPage.getPatientNameElement());
		visitScreenPage.selectVisitDetails(departmentName, providerName, locationName);
		logger.info("Patient Registered and visit created");
		
	}
}
