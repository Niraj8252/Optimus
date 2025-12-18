package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class PatientOnBoardConsentFormPage {
	public PatientOnBoardConsentFormPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@id='main']//div[@class='box-body']//ul//li//span[@id='lblProvider']")
	private WebElement providerNameTextElement;
	@FindBy(id = "ddlConsentForm")
	private WebElement consentFormDropdownElement;
	@FindBy(id ="btnRefillSave")
	private WebElement refillSaveButtonElement;
	@FindBy(id = "btnSaveSubmit")
	private WebElement saveButtonElement;
	@FindBy(xpath = "//span[@class='jconfirm-title']/../following-sibling::div[@class='jconfirm-buttons']//button[text()='Ok']")
	private WebElement confirmationPopupOkButtonElement;
	@FindBy(id = "btnPatientSignature")
	private WebElement patientSignatureButtonElement;
	

	
	public void selelctConsentForm(String name) throws InterruptedException {
		WebDriverUtility.getInstance().waitUntilElementVisible(consentFormDropdownElement);
		WebDriverUtility.getInstance().selectDropdownBox(name, consentFormDropdownElement);
		Thread.sleep(2000);
		WebDriverUtility.getInstance().scrollTillElement(patientSignatureButtonElement);
		saveButtonElement.click();
	}
	public void clickOkConfirmationButton() {
		WebDriverUtility.getInstance().waitUntilElementVisible(confirmationPopupOkButtonElement);
		confirmationPopupOkButtonElement.click();
	}
	public WebElement getConsentFormDropdownBoxElement() {
		return consentFormDropdownElement;
	}
	public String getProviderName() {
		return providerNameTextElement.getText();
	}
	public WebElement getProviderNameElement() {
		return providerNameTextElement;
	}
}
