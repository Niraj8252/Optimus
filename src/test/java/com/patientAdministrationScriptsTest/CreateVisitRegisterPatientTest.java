package com.patientAdministrationScriptsTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.PatientMedicalHistoryPage;
import com.pentamount.elementRepository.PatientOnBoardConsentFormPage;
import com.pentamount.elementRepository.PatientOnBoardListPage;
import com.pentamount.elementRepository.PatientOnBoardPage;
import com.pentamount.genericUtility.BaseClass;
import com.pentamount.genericUtility.WebDriverUtility;

public class CreateVisitRegisterPatientTest extends BaseClass{
	@Test
	public void createVisitTest() throws InterruptedException {
		String patientName = excelFileUtility.getDataFromExcelFile("Patient Administration", 12, 1);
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
		patientOnBoardListPage.clickNewVisitButton();
		patientOnBoardListPage.searchPatient(patientName);
//		System.out.println(patientName);
		WebDriverUtility.getInstance().waitUntilElementVisible(patientOnBoardPage.getPatientNameElement());
//		System.out.println(patientOnBoardPage.getPatientName());
//		Assert.assertEquals(patientName, patientOnBoardPage.getPatientName());
		patientOnBoardPage.selectVisitDetails(departmentName, providerName, locationName);
		WebDriverUtility.getInstance().waitUntilElementVisible(patientOnBoardConsentFormPage.getConsentFormDropdownBoxElement());
		patientOnBoardConsentFormPage.selelctConsentForm(consentFormName);
		patientOnBoardConsentFormPage.clickOkConfirmationButton();
		patientMedicalHistoryPage.enterChiefComplaints(chiefComplaints);
		logger.info("Patient visit Created");
	}

}
