package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersImmunizationPage {
	public MastersImmunizationPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtImmunizationCode")
	private WebElement immunizationCodeInputFieldElement;
	@FindBy(id ="txtImmunizationName")
	private WebElement immunizationNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement immunizationStatusDropDwonElement;
	@FindBy(id = "btnAddImmunization")
	private WebElement addImmunizationButtonElement;
	@FindBy(id = "btnUpdateImmunization")
	private WebElement updateImmunizationButtonElement;
	@FindBy(id = "btnCancelImmunization")
	private WebElement cancelImmunizationButtonElement;

	public void enterImmunizationDetails(String immunizationCode, String immunizationName) {
		immunizationCodeInputFieldElement.sendKeys(immunizationCode);
		immunizationNameInputFieldElement.sendKeys(immunizationName);
		addImmunizationButtonElement.click();
	}
	public WebElement getDynamicImmunizationEditElement(String immunizationName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ immunizationName+"')]/..//a[@href='#']"));
	}
	public void clickEditImmunizationIcon(String immunizationName, WebDriver driver ) {
		getDynamicImmunizationEditElement(immunizationName, driver).click();
	}
	public void selectImmunizationStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, immunizationStatusDropDwonElement);
	}
	public void updateImmunization(String status) {
		selectImmunizationStatus(status);
		cancelImmunizationButtonElement.click();
	}
}
