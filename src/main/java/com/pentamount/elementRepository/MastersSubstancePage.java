package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersSubstancePage {

	public MastersSubstancePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "ddlAllergyCategory")
	private WebElement allergyCategoryDropdownElement;
	@FindBy(id ="txtSubstance")
	private WebElement substanceNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement substanceStatusDropDwonElement;
	@FindBy(id = "btnAddSubstance")
	private WebElement addSubstanceButtonElement;
	@FindBy(id = "btnUpdateSubstance")
	private WebElement updateSubstanceButtonElement;
	@FindBy(id = "btnCancelSubstance")
	private WebElement cancelSubstanceButtonElement;

	public void enterSubstanceDetails(String allergyName, String substanceName) {
		WebDriverUtility.getInstance().selectDropdownBox(allergyName, allergyCategoryDropdownElement);
		substanceNameInputFieldElement.sendKeys(substanceName);
		addSubstanceButtonElement.click();
	}
	public WebElement getDynamicSubstanceEditElement(String substanceName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ substanceName+"')]/..//a[@href='#']"));
	}
	public void clickEditSubstanceIcon(String substanceName, WebDriver driver ) {
		getDynamicSubstanceEditElement(substanceName, driver).click();
	}
	public void selectSubstanceStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, substanceStatusDropDwonElement);
	}
	public void updateSubstance(String status) {
		selectSubstanceStatus(status);
		updateSubstanceButtonElement.click();
	}
}
