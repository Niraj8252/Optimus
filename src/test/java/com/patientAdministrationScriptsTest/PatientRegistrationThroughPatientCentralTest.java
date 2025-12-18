package com.patientAdministrationScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.PatientListPage;
import com.pentamount.genericUtility.BaseClass;

public class PatientRegistrationThroughPatientCentralTest extends BaseClass{
	@Test
	public void patientRegistrationThroughPatientCentralTest() {
		String title = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 0);
		String firstName = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 1)+randomString;
		String lastName = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 2)+randomString;
		String gender = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 3);
		String dob = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 4);
		String nationality = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 5);
		String mobileNumber = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 6)+randomNumber;
		String idNumber = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 7)+randomNumber;
		String gmail = excelFileUtility.getDataFromExcelFile("Patient Administration", 2, 8);
		System.out.println(dob);

		PatientListPage patientListPage = new PatientListPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickPatientOnBoardIcon();
		patientListPage.clickQuickRegistrationButton();
		patientListPage.enterPatientDetails(title, firstName, lastName, gender, dob, nationality,mobileNumber, idNumber, gmail);
		logger.info("Patient Registered");
	}
}
