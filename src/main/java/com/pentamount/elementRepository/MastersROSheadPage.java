package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersROSheadPage {
	public MastersROSheadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "txtROSheadCode")
	private WebElement rosheadCodeInputFieldElement;
	@FindBy(id ="txtROSheadName")
	private WebElement rosheadNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement rosheadStatusDropDwonElement;
	@FindBy(id = "btnAddROShead")
	private WebElement addROSheadButtonElement;
	@FindBy(id = "btnUpdateROShead")
	private WebElement updateROSheadButtonElement;
	@FindBy(id = "btnCancelROShead")
	private WebElement cancelROSheadButtonElement;

	public void enterROSheadDetails(String rosheadCode, String rosheadName) {
		rosheadCodeInputFieldElement.sendKeys(rosheadCode);
		rosheadNameInputFieldElement.sendKeys(rosheadName);
		addROSheadButtonElement.click();
	}
	public WebElement getDynamicROSheadEditElement(String rosheadName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ rosheadName+"')]/..//a[@href='#']"));
	}
	public void clickEditROSheadIcon(String rosheadName, WebDriver driver ) {
		getDynamicROSheadEditElement(rosheadName, driver).click();
	}
	public void selectROSheadStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, rosheadStatusDropDwonElement);
	}
	public void updateROShead(String status) {
		selectROSheadStatus(status);
		updateROSheadButtonElement.click();
	}

}
