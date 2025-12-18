package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class PatientOnBoardListPage {
	public PatientOnBoardListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "btnQuickReg")
	private WebElement quickRegistrationButton;
	@FindBy(id = "ddlTitle")
	private WebElement titleDropDownElement;
	@FindBy(id = "txtQRFirstName")
	private WebElement firstNameInputFieldElement;
	@FindBy(id = "txtQRLastName")
	private WebElement lastNameInputFieldElement;
	@FindBy(id = "ddlGender")
	private WebElement genderDropDownElement;
	@FindBy(id = "txtQRDOB")
	private WebElement dobInputFieldElement;
	@FindBy(id = "ddlNationality")
	private WebElement nationalityDropdownElement;
	@FindBy(id = "txtQRMobileNumber")
	private WebElement mobileNumberInputFieldElement;
	@FindBy(id = "txtQRNationalityIdNumber")
	private WebElement idNumberInputFieldElement;
	@FindBy(id= "txtEmail")
	private WebElement gmailInputFieldElement;
	@FindBy(id = "btnSave")
	private WebElement saveButtonElement;
	@FindBy(id = "AddVisitPatient")
	private WebElement saveAndVisitElement;
	@FindBy(id = "btnClose")
	private WebElement closeButtonElement;
	
	@FindBy(id ="btnNewVisit")
	private WebElement newVisitButtonElement;
	@FindBy(id ="txtptsrchMRN")
	private WebElement searchPmrnInputFieldElement;
	@FindBy(id ="txtptsrchfirstName")
	private WebElement searchNameInputFieldElement;
	@FindBy(id ="btnsrchpatient")
	private WebElement searchPatientButtonElement;
	@FindBy(xpath = "//tbody[@id='tblResults']//tr//td//a")
	private WebElement goIconButtonElement;

	
	public void clickQuickRegistrationButtonPatientOnBoard() {
		quickRegistrationButton.click();
	}
	public void enterPatientDetails(String title, String firstName, String lastName, String gender, String dob, String nationality, String mobileNumber, String idNumber, String gmail) {
		WebDriverUtility.getInstance().selectDropdownBox(title, titleDropDownElement);
		firstNameInputFieldElement.sendKeys(firstName);
		lastNameInputFieldElement.sendKeys(lastName);
		WebDriverUtility.getInstance().selectDropdownBox(gender, genderDropDownElement);
		dobInputFieldElement.sendKeys(dob);
//		nationalityDropdownElement.sendKeys(nationality);
		mobileNumberInputFieldElement.sendKeys(mobileNumber);
		idNumberInputFieldElement.sendKeys(idNumber);
		gmailInputFieldElement.sendKeys(gmail);
		saveButtonElement.click();
	}
	public void enterPatientDetailsForVisitCreation(String title, String firstName, String lastName, String gender, String dob, String nationality, String mobileNumber, String idNumber, String gmail) {
		WebDriverUtility.getInstance().selectDropdownBox(title, titleDropDownElement);
		firstNameInputFieldElement.sendKeys(firstName);
		lastNameInputFieldElement.sendKeys(lastName);
		WebDriverUtility.getInstance().selectDropdownBox(gender, genderDropDownElement);
		dobInputFieldElement.sendKeys(dob);
//		nationalityDropdownElement.sendKeys(nationality);
		mobileNumberInputFieldElement.sendKeys(mobileNumber);
		idNumberInputFieldElement.sendKeys(idNumber);
		gmailInputFieldElement.sendKeys(gmail);
		saveAndVisitElement.click();
	}
	public void clickNewVisitButton() {
		newVisitButtonElement.click();
	}
	public void searchPatient(String patientDetail) {
//		searchPmrnInputFieldElement.sendKeys(patientDetail);
		searchNameInputFieldElement.sendKeys(patientDetail);
		searchPatientButtonElement.click();
		goIconButtonElement.click();
	}
}
