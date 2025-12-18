package com.pentamount.elementRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class PatientListPage {
	public PatientListPage(WebDriver driver) {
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
	private WebElement saveAndVisitButtonElement;
	@FindBy(id = "btnClose")
	private WebElement closeButtonElement;
	@FindBy(xpath = "//table[@id='tblVisit']//tbody//tr//td[2]")
	private List<WebElement> listElement;
	
	
	public void clickQuickRegistrationButton() {
		quickRegistrationButton.click();
	}
	public void enterPatientDetails(String title, String firstName, String lastName, String gender, String dob, String nationality, String mobileNumber, String idNumber, String gmail) {
		WebDriverUtility.getInstance().selectDropdownBox(title, titleDropDownElement);
		firstNameInputFieldElement.sendKeys(firstName);
		lastNameInputFieldElement.sendKeys(lastName);
		WebDriverUtility.getInstance().selectDropdownBox(gender, genderDropDownElement);
		dobInputFieldElement.sendKeys(dob);
		//nationalityDropdownElement.sendKeys(nationality);
		mobileNumberInputFieldElement.sendKeys(mobileNumber);
		idNumberInputFieldElement.sendKeys(idNumber);
		gmailInputFieldElement.sendKeys(gmail);
		saveButtonElement.click();
	}
	public void enterPatientAndVisitDetails(String title, String firstName, String lastName, String gender, String dob, String nationality, String mobileNumber, String idNumber, String gmail) {
		WebDriverUtility.getInstance().selectDropdownBox(title, titleDropDownElement);
		firstNameInputFieldElement.sendKeys(firstName);
		lastNameInputFieldElement.sendKeys(lastName);
		WebDriverUtility.getInstance().selectDropdownBox(gender, genderDropDownElement);
		dobInputFieldElement.sendKeys(dob);
		//nationalityDropdownElement.sendKeys(nationality);
		mobileNumberInputFieldElement.sendKeys(mobileNumber);
		idNumberInputFieldElement.sendKeys(idNumber);
		gmailInputFieldElement.sendKeys(gmail);
		saveAndVisitButtonElement.click();
	}
	public List<WebElement> getListElement() {
		return listElement;
	}
}
