package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterICDPage {
	public MasterICDPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "ddlIcdType")
	private WebElement icdTypeDropDownElement;
	@FindBy(id ="ddlChapter")
	private WebElement chapterDropDownElement;
	@FindBy(id = "ddlBlock")
	private WebElement blockDropDownElement;
	@FindBy(id = "txtIcdCode")
	private WebElement icdCodeInputFieldElement;
	@FindBy(id = "txtIcdName")
	private WebElement icdDescriptionInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement icdStatusDropDwonElement;
	@FindBy(id = "btnAdd")
	private WebElement addICDButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateICDButtonElement;
	@FindBy(id = "btnCancel")
	private WebElement cancelICDButtonElement;

	public void enterICDDetails(String icdType, String chapter, String blockName, String icdCode, String icdName) {
		WebDriverUtility.getInstance().selectDropdownBox(icdType, icdTypeDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(chapter, chapterDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(blockName, blockDropDownElement);
		icdCodeInputFieldElement.sendKeys(icdCode);
		icdDescriptionInputFieldElement.sendKeys(icdName);
		addICDButtonElement.click();
	}
	public WebElement getDynamicICDEditElement(String icdName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ icdName+"')]/..//a[@href='#']"));
	}
	public void clickEditICDIcon(String icdName, WebDriver driver ) {
		getDynamicICDEditElement(icdName, driver).click();
	}
	public void selectICDStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, icdStatusDropDwonElement);
	}
	public void updateICD(String status) {
		selectICDStatus(status);
		updateICDButtonElement.click();
	}
}
