package com.pentamount.staffTest;

import org.testng.annotations.Test;

import com.pentamount.elementRepository.StaffListPage;
import com.pentamount.elementRepository.StaffRegistrationPage;
import com.pentamount.genericUtility.BaseClass;

public class StaffCreationTest extends BaseClass {
	@Test
	public void createVisitTest() throws InterruptedException {
		String staffType = excelFileUtility.getDataFromExcelFile("Staff", 2, 0);
		String staffRole = excelFileUtility.getDataFromExcelFile("Staff", 2, 1);
		String firstName = excelFileUtility.getDataFromExcelFile("Staff", 2, 2)+randomString;
		String lastName = excelFileUtility.getDataFromExcelFile("Staff", 2, 3)+randomString;
		String gender = excelFileUtility.getDataFromExcelFile("Staff", 2, 4);
		String residency = excelFileUtility.getDataFromExcelFile("Staff", 2, 5);
		String country = excelFileUtility.getDataFromExcelFile("Staff", 2, 6);
		String mobileNumber = excelFileUtility.getDataFromExcelFile("Staff", 2, 7);
		String idNumber = excelFileUtility.getDataFromExcelFile("Staff", 2, 8);
		String associateDepartment = excelFileUtility.getDataFromExcelFile("Staff", 2, 9);
		String address = excelFileUtility.getDataFromExcelFile("Staff", 11, 0);
		String street1 = excelFileUtility.getDataFromExcelFile("Staff", 11, 1);
		String street2 = excelFileUtility.getDataFromExcelFile("Staff", 11, 2);
		String email = excelFileUtility.getDataFromExcelFile("Staff", 11, 3);
		String city = excelFileUtility.getDataFromExcelFile("Staff", 11, 4);
		String state = excelFileUtility.getDataFromExcelFile("Staff", 11, 5);
		String zipcode = excelFileUtility.getDataFromExcelFile("Staff", 11, 6);
		String phoneNumber = excelFileUtility.getDataFromExcelFile("Staff", 11, 7);
		String qualification = excelFileUtility.getDataFromExcelFile("Staff", 17, 0);
		String doj = excelFileUtility.getDataFromExcelFile("Staff", 17, 1);
		String licenceNumber = excelFileUtility.getDataFromExcelFile("Staff", 17, 2);
		String relationType = excelFileUtility.getDataFromExcelFile("Staff", 22, 0);
		String relationName = excelFileUtility.getDataFromExcelFile("Staff", 22, 1);
		String relationMobileNumber = excelFileUtility.getDataFromExcelFile("Staff", 22, 2);
		String relationEmail = excelFileUtility.getDataFromExcelFile("Staff", 22, 3);
		String userRole = excelFileUtility.getDataFromExcelFile("Staff", 28, 0);
		String userEmail = excelFileUtility.getDataFromExcelFile("Staff", 28, 1);
		String userName = excelFileUtility.getDataFromExcelFile("Staff", 28, 2)+randomString;
		String userPassword = excelFileUtility.getDataFromExcelFile("Staff", 28, 3);

		StaffListPage staffListPage = new StaffListPage(driver);
		StaffRegistrationPage staffRegistrationPage = new StaffRegistrationPage(driver);

		logger.info("loged in succesfully");
		dashboardPage.clickStaffIcon();
		staffListPage.clickNewButton();
		staffRegistrationPage.enterStaffBasicDetais(staffType, staffRole, firstName, lastName,  gender, residency, country, mobileNumber, idNumber, associateDepartment);
		staffRegistrationPage.enterAddressDetails(address, street1, street2, email, city, state, zipcode, phoneNumber);
		staffRegistrationPage.enterHrInformationDetails(qualification, doj, licenceNumber);
		staffRegistrationPage.enterEmergencyContactDetails(relationType, relationName, relationMobileNumber, relationEmail);
		staffRegistrationPage.enterUserDetails(userRole, userEmail, userName, userPassword);
		logger.info("Staff Created");
	}

}
