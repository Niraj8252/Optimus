package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersSexualOrientationPage {
	public MastersSexualOrientationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="txtSexualOrientation")
	private WebElement sexualOrientationNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement sexualOrientationStatusDropDwonElement;
	@FindBy(id = "btnAddSexualOrientation")
	private WebElement addSexualOrientationButtonElement;
	@FindBy(id = "btnUpdateSexualOrientation")
	private WebElement updateSexualOrientationButtonElement;
	@FindBy(id = "btnCancelSexualOrientation")
	private WebElement cancelSexualOrientationButtonElement;

	public void enterSexualOrientationDetails(String sexualOrientation) {
		sexualOrientationNameInputFieldElement.sendKeys(sexualOrientation);
		addSexualOrientationButtonElement.click();
	}
	public WebElement getDynamicSexualOrientationEditElement(String sexualOrientation, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ sexualOrientation+"')]/..//a[@href='#']"));
	}
	public void clickEditSexualOrientationIcon(String sexualOrientation, WebDriver driver ) {
		getDynamicSexualOrientationEditElement(sexualOrientation, driver).click();
	}
	public void selectSexualOrientationStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, sexualOrientationStatusDropDwonElement);
	}
	public void updateSexualOrientation(String status) {
		selectSexualOrientationStatus(status);
		updateSexualOrientationButtonElement.click();
	}
}
