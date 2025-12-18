package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersQualityPage {
	public MastersQualityPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtQuality")
	private WebElement qualityNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement qualityStatusDropDwonElement;
	@FindBy(id = "btnAddQuality")
	private WebElement addQualityButtonElement;
	@FindBy(id = "btnUpdateQuality")
	private WebElement updateQualityButtonElement;
	@FindBy(id = "btnCancelQuality")
	private WebElement cancelQualityButtonElement;

	public void enterQualityDetails( String qualityName) {
		qualityNameInputFieldElement.sendKeys(qualityName);
		addQualityButtonElement.click();
	}
	public WebElement getDynamicQualityEditElement(String qualityName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ qualityName+"')]/..//a[@href='#']"));
	}
	public void clickEditQualityIcon(String qualityName, WebDriver driver ) {
		getDynamicQualityEditElement(qualityName, driver).click();
	}
	public void selectQualityStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, qualityStatusDropDwonElement);
	}
	public void updateQuality(String status) {
		selectQualityStatus(status);
		updateQualityButtonElement.click();
	}
}
