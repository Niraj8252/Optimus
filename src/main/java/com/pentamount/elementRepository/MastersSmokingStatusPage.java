package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersSmokingStatusPage {
	public MastersSmokingStatusPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="txtSmokingStatus")
	private WebElement smokingStatusNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement smokingStatusStatusDropDwonElement;
	@FindBy(id = "btnAddSmokingStatus")
	private WebElement addSmokingStatusButtonElement;
	@FindBy(id = "btnUpdateSmokingStatus")
	private WebElement updateSmokingStatusButtonElement;
	@FindBy(id = "btnCancelSmokingStatus")
	private WebElement cancelSmokingStatusButtonElement;

	public void enterSmokingStatusDetails(String smokingStatus) {
		smokingStatusNameInputFieldElement.sendKeys(smokingStatus);
		addSmokingStatusButtonElement.click();
	}
	public WebElement getDynamicSmokingStatusEditElement(String smokingStatus, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ smokingStatus+"')]/..//a[@href='#']"));
	}
	public void clickEditSmokingStatusIcon(String smokingStatus, WebDriver driver ) {
		getDynamicSmokingStatusEditElement(smokingStatus, driver).click();
	}
	public void selectSmokingStatusStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, smokingStatusStatusDropDwonElement);
	}
	public void updateSmokingStatus(String status) {
		selectSmokingStatusStatus(status);
		updateSmokingStatusButtonElement.click();
	}
}
