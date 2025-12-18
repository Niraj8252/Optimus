package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersFormPage {
	public MastersFormPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="txtFormCode")
	private WebElement formCodeInputFieldElement;
	@FindBy(id = "txtForm")
	private WebElement formNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement formStatusDropDwonElement;
	@FindBy(id = "btnAddForm")
	private WebElement addFormButtonElement;
	@FindBy(id = "btnUpdateForm")
	private WebElement updateFormButtonElement;
	@FindBy(id = "btnCancelForm")
	private WebElement cancelFormButtonElement;

	public void enterFormDetails(String formCode, String formName) {
		formCodeInputFieldElement.sendKeys(formCode);
		formNameInputFieldElement.sendKeys(formName);
		addFormButtonElement.click();
	}
	public WebElement getDynamicFormEditElement(String formString, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ formString+"')]/ancestor::tbody[@id='tblFormBody']//a[@href='#']"));
	}
	public void clickEditFormIcon(String formString, WebDriver driver ) {
		getDynamicFormEditElement(formString, driver).click();
	}
	public void selectFormStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, formStatusDropDwonElement);
	}
	public void updateForm(String status) {
		selectFormStatus(status);
		updateFormButtonElement.click();
	}
}
