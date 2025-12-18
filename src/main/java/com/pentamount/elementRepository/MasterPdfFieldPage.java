package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterPdfFieldPage {
	public MasterPdfFieldPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "ddlFieldType")
	private WebElement pdfFieldTypeDropDownFieldElement;
	@FindBy(id ="txtFieldName")
	private WebElement pdfFieldNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement pdfFieldStatusDropDownElement;
	@FindBy(id ="lblIsConscentForm")
	private WebElement isConsentFormCheckboxElement;
	@FindBy(id = "btnAdd")
	private WebElement addPdfFieldButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updatePdfFieldButtonElement;
	@FindBy(id = "btnCancel")
	private WebElement cancelPdfFieldButtonElement;
	
	public void enterPdfFieldDetails(String pdfType, String pdfFieldName ) {
		WebDriverUtility.getInstance().selectDropdownBox(pdfType, pdfFieldTypeDropDownFieldElement);
		pdfFieldNameInputFieldElement.sendKeys(pdfFieldName);
		addPdfFieldButtonElement.click();
	}
	public WebElement getDynamicPdfFieldEditElement(String pdfFieldName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ pdfFieldName+"')]/..//a[@href='#']"));
		}
	public void clickEditPdfFieldIcon(String pdfFieldName, WebDriver driver ) {
		getDynamicPdfFieldEditElement(pdfFieldName, driver).click();
	}
	public void selectIsConsentFormCheckbox() {
		isConsentFormCheckboxElement.click();
	}
	public void selectPdfFieldStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, pdfFieldStatusDropDownElement);
		}
	public void updatePdfField(String status) {
		selectPdfFieldStatus(status);
		updatePdfFieldButtonElement.click();
	}

}
