package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersSmokingTypePage {
	public MastersSmokingTypePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="txtSmokingType")
	private WebElement smokingTypeNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement smokingTypeStatusDropDwonElement;
	@FindBy(id = "btnAddSmokingType")
	private WebElement addSmokingTypeButtonElement;
	@FindBy(id = "btnUpdateSmokingType")
	private WebElement updateSmokingTypeButtonElement;
	@FindBy(id = "btnCancelSmokingType")
	private WebElement cancelSmokingTypeButtonElement;

	public void enterSmokingTypeDetails(String smokingType) {
		smokingTypeNameInputFieldElement.sendKeys(smokingType);
		addSmokingTypeButtonElement.click();
	}
	public WebElement getDynamicSmokingTypeEditElement(String smokingType, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ smokingType+"')]/..//a[@href='#']"));
	}
	public void clickEditSmokingTypeIcon(String smokingType, WebDriver driver ) {
		getDynamicSmokingTypeEditElement(smokingType, driver).click();
	}
	public void selectSmokingTypeStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, smokingTypeStatusDropDwonElement);
	}
	public void updateSmokingType(String status) {
		selectSmokingTypeStatus(status);
		updateSmokingTypeButtonElement.click();
	}
}
