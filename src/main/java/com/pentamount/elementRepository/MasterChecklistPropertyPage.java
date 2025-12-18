package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterChecklistPropertyPage {
	public MasterChecklistPropertyPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "txtName")
	private WebElement checklistPropertyNameInputFieldElement;
	@FindBy(id = "txtCaption")
	private WebElement captionInputFieldElement;
	@FindBy(id = "ddlType")
	private WebElement checklistPropertyTypeDropDownElement;
	@FindBy(id = "txtAlternativeCode")
	private WebElement alternativeCodeFieldElement;
	@FindBy(id = "txtAlertValue")
	private WebElement alertValueFieldElement;
	@FindBy(id = "txtStandardCode")
	private WebElement standardCodeFieldElement;
	@FindBy(id ="txtDescription")
	private WebElement descriptionFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement statusDropDownElement;
	@FindBy(id = "txtListName")
	private WebElement radioButtonListNameFieldElement;
	@FindBy(id = "txtListValue")
	private WebElement radioButtonValueFieldElement;
	@FindBy(id = "AddList")
	private WebElement addListButtonElement;
	@FindBy(id ="ddlStatus")
	private WebElement checklistPropertyStatusDropDownElement;
	@FindBy(id = "btnAddProperty")
	private WebElement addChecklistPropertyButtonElement;
	@FindBy(id = "btnUpdateProperty")
	private WebElement updateChecklistPropertyButtonElement;
	@FindBy(id = "btnCancelProperty")
	private WebElement cancelChecklistPropertyButtonElement;
	
	public void enterChecklistTextTypeDetails(String checklistName, String checklistType, String standardCode, String description ) {
		checklistPropertyNameInputFieldElement.sendKeys(checklistName);
		WebDriverUtility.getInstance().selectDropdownBox(checklistType, checklistPropertyTypeDropDownElement);
		standardCodeFieldElement.sendKeys(standardCode);
		descriptionFieldElement.sendKeys(description);
		addChecklistPropertyButtonElement.click();
	}
	public void enterChecklistRadioButtonListTypeDetails(String checklistName, String checklistTypeButton, String standardCode, String description, String radioButtonName, String radioButtonValue ) {
		checklistPropertyNameInputFieldElement.sendKeys(checklistName);
		WebDriverUtility.getInstance().selectDropdownBox(checklistTypeButton, checklistPropertyTypeDropDownElement);
		standardCodeFieldElement.sendKeys(standardCode);
		descriptionFieldElement.sendKeys(description);
		radioButtonListNameFieldElement.sendKeys(radioButtonName);
		radioButtonValueFieldElement.sendKeys(radioButtonValue);
		addListButtonElement.click();
		WebDriverUtility.getInstance().waitUntilElementClickable(addChecklistPropertyButtonElement);
		addChecklistPropertyButtonElement.click();
	}
	public WebElement getchecklistPropertyNameInputFieldElement() {
		return checklistPropertyNameInputFieldElement;
	}
	public WebElement getDynamicChecklistPropertyEditElement(String checklistName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ checklistName+"')]/..//a[@href='#' and @title='Edit']"));
		}
	public void clickEditChecklistPropertyIcon(String checklistName, WebDriver driver ) {
		getDynamicChecklistPropertyEditElement(checklistName, driver).click();
	}
	public void selectChecklistPropertyStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, checklistPropertyStatusDropDownElement);
		}
	public void updateChecklistProperty(String radioButtonName, String radioButtonValue ) {
		radioButtonListNameFieldElement.sendKeys(radioButtonName);
		radioButtonValueFieldElement.sendKeys(radioButtonValue);
		addListButtonElement.click();
		updateChecklistPropertyButtonElement.click();
	}

}
