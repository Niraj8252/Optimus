package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PatientMedicalHistoryPage {
	public PatientMedicalHistoryPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtCC")
	private WebElement chiefComplaintsInputFieltElement;
	@FindBy(xpath = "//div[@class='check-list']//label//span[text()='Hypertension']")
	private WebElement hypertensionCheckBoxElement;
	@FindBy(id = "btnSaveHistory")
	private WebElement saveHistoryButton;
	@FindBy(xpath = "//span[@class='jconfirm-title']/../following-sibling::div[@class='jconfirm-buttons']//button[text()='Ok']")
	private WebElement confirmationPopupOkButtonElement;
	
	public void clickHypertensionCheckbox() {
		hypertensionCheckBoxElement.click();
	}
	public void enterChiefComplaints(String compalints) {
		chiefComplaintsInputFieltElement.sendKeys(compalints);
		clickHypertensionCheckbox();
		saveHistoryButton.click();
	}
	public void clickConfirmationPopupOkButton() {
		confirmationPopupOkButtonElement.click();
	}

}
