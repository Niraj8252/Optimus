package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class StaffRegistrationPage {
	public StaffRegistrationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "ddlStaffType")
	private WebElement staffTypeDropDownElement;
	@FindBy(id = "ddlStaffRole")
	private WebElement staffRoleDropDownElement;
	@FindBy(id = "txtFirstName")
	private WebElement firstNameInputElement;
	@FindBy(id = "txtMiddleName")
	private WebElement middleNameInputElement;
	@FindBy(id = "txtLastName")
	private WebElement lastNameInputElement;
	@FindBy(id = "ddlGender")
	private WebElement genderDropDownElement;
	@FindBy(id = "ddlResidencyType")
	private WebElement residencyTypeDropDownElement;
	@FindBy(id = "ddlCountry")
	private WebElement countryDropDownElement;
	@FindBy(id = "txtMobileNumber")
	private WebElement mobileNumberInputFieldElement;
	@FindBy(id = "txtIdNumber")
	private WebElement idNumberInputFieldElement;
	@FindBy(id = "ddlDepartment")
	private WebElement associateDepartmentDropdownElement;
	@FindBy(xpath = "//div[@class='col-md-10']//ul//li//button[@class='btn primary-btn bas-det']")
	private WebElement basicDetailsNextButtonElement;
	@FindBy(id = "txtAddress")
	private WebElement addressInputFieldElement;
	@FindBy(id = "txtStreet1")
	private WebElement street1InputFieldElement;
	@FindBy(id = "txtStreet2")
	private WebElement street2InputFieldElement;
	@FindBy(id = "txtEmail")
	private WebElement emailInputFieldElement;
	@FindBy(xpath="//span[@class='jconfirm-title']/../following-sibling::div[@class='jconfirm-buttons']//button[text()='confirm']")
	private WebElement emailconfirmationPopUpElement;
	@FindBy(xpath="//span[@class='jconfirm-title']/../following-sibling::div[@class='jconfirm-buttons']//button[text()='confirm']")
	private WebElement emailconfirmationPopUpConfirmElement;
	@FindBy(id = "txtCity")
	private WebElement cityInputFieldElement;
	@FindBy(id = "txtState")
	private WebElement stateInputFieldElement;
	@FindBy(id = "txtZipCode")
	private WebElement zipcodeInputFieldElement;
	@FindBy(id = "txtPhoneNo")
	private WebElement phoneNumberInputFieldElement;
	@FindBy(id = "btnAddress")
	private WebElement addressTabNextButtonElement;
	@FindBy(id = "txtQualification")
	private WebElement qualificationInputFieldElement;
	@FindBy(id = "txtDOJ")
	private WebElement dateOfJoiningFieldElement;
	@FindBy(id = "txtLicenseNo")
	private WebElement licenseNumberInputFieldElement;
	@FindBy(xpath = "//div[@class='col-md-10']//ul//li//button[@class='btn primary-btn bas-det']")
	private WebElement hrInformationTabNextButtonElement;
	@FindBy(id = "ddlRelationType")
	private WebElement relationTypeDropDownElement;
	@FindBy(id = "txtRelationName")
	private WebElement relationNameInputFieldElement;
	@FindBy(id = "txtRelationPhoneNo")
	private WebElement relationPhoneNumberInputFieldElement;
	@FindBy(id = "txtRelationEmail")
	private WebElement relationEmailInputFieldElement;
	@FindBy(xpath = "//div[@class='input-group ']//a[@href='#']")
	private WebElement emergencyContactAddButtonElement;
	@FindBy(xpath = "//div[@class='col-md-10']//ul//li//button[@class='btn primary-btn hr-info']")
	private WebElement emergencyContactTabNextButtonElement;
	@FindBy(xpath = "//div[@class='col-md-10']//ul//li//button[@class='btn primary-btn doc-info']")
	private WebElement documentNextButtonElement;
	@FindBy(id = "ddlUserRole")
	private WebElement userRoleDropDownElement;
	@FindBy(id = "txtEmailConfirm")
	private WebElement userEmailInputFieldElement;
	@FindBy(id = "txtUserName")
	private WebElement userNameInputFieldElement;
	@FindBy(id = "txtPassword")
	private WebElement userPasswordInputFieldElement;
	@FindBy(id = "btnUserSave")
	private WebElement userSaveButtonElement;
	

	public void enterStaffBasicDetais(String staffType, String staffRole, String firstName, String LastName, String gender, String residencyType, String country, String mobileNumber, String idNumber, String associateDepartment) {
		WebDriverUtility.getInstance().selectDropdownBox(staffType, staffTypeDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(staffRole, staffRoleDropDownElement);
		firstNameInputElement.sendKeys(firstName);
		lastNameInputElement.sendKeys(LastName);
		WebDriverUtility.getInstance().selectDropdownBox(gender, genderDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(residencyType, residencyTypeDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(country, countryDropDownElement);
		mobileNumberInputFieldElement.sendKeys(mobileNumber);
		idNumberInputFieldElement.sendKeys(idNumber);
		WebDriverUtility.getInstance().selectDropdownBox(associateDepartment, associateDepartmentDropdownElement);
		basicDetailsNextButtonElement.click();
	}
	public void enterAddressDetails(String address, String street1, String street2, String email, String city, String state, String zipCode, String phoneNumber) {
		addressInputFieldElement.sendKeys(address);
		street1InputFieldElement.sendKeys(street1);
		street2InputFieldElement.sendKeys(street2);
		emailInputFieldElement.sendKeys(email);
		cityInputFieldElement.click();
		WebDriverUtility.getInstance().waitUntilElementVisible(emailconfirmationPopUpElement);
		emailconfirmationPopUpElement.click();
		WebDriverUtility.getInstance().waitUntilElementVisible(emailconfirmationPopUpConfirmElement);
		emailconfirmationPopUpConfirmElement.click();
		cityInputFieldElement.sendKeys(city);
		stateInputFieldElement.sendKeys(state);
		zipcodeInputFieldElement.sendKeys(zipCode);
		phoneNumberInputFieldElement.sendKeys(phoneNumber);
		addressTabNextButtonElement.click();
	}
	public void enterHrInformationDetails(String qualification, String doj, String licenseNumber) {
		qualificationInputFieldElement.sendKeys(qualification);
		dateOfJoiningFieldElement.sendKeys(doj);
		licenseNumberInputFieldElement.sendKeys(licenseNumber);
		hrInformationTabNextButtonElement.click();
	}
	public void enterEmergencyContactDetails(String relationType, String relationTypeName, String relationTypeMobileNumber, String relationTypeEmail) {
		WebDriverUtility.getInstance().selectDropdownBox(relationType, relationTypeDropDownElement);
		relationNameInputFieldElement.sendKeys(relationTypeName);
		relationPhoneNumberInputFieldElement.sendKeys(relationTypeMobileNumber);
		relationEmailInputFieldElement.sendKeys(relationTypeEmail);
		emergencyContactTabNextButtonElement.click();
	}
	public void enterUserDetails(String userRole, String email, String userName, String password) {
		WebDriverUtility.getInstance().waitUntilElementVisible(documentNextButtonElement);
		documentNextButtonElement.click();
		WebDriverUtility.getInstance().selectDropdownBox(userRole, addressInputFieldElement);
		userEmailInputFieldElement.sendKeys(email);
		userNameInputFieldElement.sendKeys(userName);
		userPasswordInputFieldElement.sendKeys(password);
		userSaveButtonElement.click();
	}
}
