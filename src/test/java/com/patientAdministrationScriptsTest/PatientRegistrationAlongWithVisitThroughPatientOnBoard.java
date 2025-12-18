package com.patientAdministrationScriptsTest;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.pentamount.elementRepository.PatientMedicalHistoryPage;
import com.pentamount.elementRepository.PatientOnBoardConsentFormPage;
import com.pentamount.elementRepository.PatientOnBoardListPage;
import com.pentamount.elementRepository.PatientOnBoardPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class PatientRegistrationAlongWithVisitThroughPatientOnBoard extends BaseClass{
	SoftAssert softAssert = new SoftAssert();
	@Test
	public void patientRegistrationAlongWithVisitThroughPatientOnBoard() throws InterruptedException  {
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
		String consentFormName = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 8);
		String chiefComplaints = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 9);


		PatientOnBoardListPage patientOnBoardListPage = new PatientOnBoardListPage(driver);
		PatientOnBoardPage patientOnBoardPage = new PatientOnBoardPage(driver);
		PatientOnBoardConsentFormPage patientOnBoardConsentFormPage = new PatientOnBoardConsentFormPage(driver);
		PatientMedicalHistoryPage patientMedicalHistoryPage = new PatientMedicalHistoryPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickPatientOnBoardIcon();
		patientOnBoardListPage.clickQuickRegistrationButtonPatientOnBoard();
		patientOnBoardListPage.enterPatientDetailsForVisitCreation(title, firstName, lastName, gender, dob, nationality,mobileNumber, idNumber, gmail);
		WebDriverUtility.getInstance().waitUntilElementVisible(patientOnBoardPage.getPatientNameElement());
		softAssert.assertEquals(patientOnBoardPage.getPatientName(), firstName+" "+lastName, "verifying the actual patient name with expected patient name");
		patientOnBoardPage.selectVisitDetails(departmentName, providerName, locationName);
		WebDriverUtility.getInstance().waitUntilElementVisible(patientOnBoardConsentFormPage.getProviderNameElement());
		softAssert.assertEquals(patientOnBoardPage.getPatientName(),providerName, "verifying the actual provider name with expected provider name");
		patientOnBoardConsentFormPage.selelctConsentForm(consentFormName);
		patientOnBoardConsentFormPage.clickOkConfirmationButton();
		patientMedicalHistoryPage.enterChiefComplaints(chiefComplaints);
		patientMedicalHistoryPage.clickHypertensionCheckbox();
		patientMedicalHistoryPage.clickConfirmationPopupOkButton();
		logger.info("Patient Registered and visit created");
	}
}
