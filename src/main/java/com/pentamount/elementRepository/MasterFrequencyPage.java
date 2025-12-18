package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterFrequencyPage {
	public MasterFrequencyPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtHowFrequent")
	private WebElement frequencyNameInputFieldElement;
	@FindBy(id ="txtAbbreviation")
	private WebElement abbreviationInputFieldElement;
	@FindBy(id ="txtDailyNoOfTimes")
	private WebElement dailyNoOfTimesInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement frequencyStatusDropDwonElement;
	@FindBy(id = "btnAddHowFrequent")
	private WebElement addFrequencyButtonElement;
	@FindBy(id = "btnUpdateHowFrequent")
	private WebElement updateFrequencyButtonElement;
	@FindBy(id = "btnCancelHowFrequent")
	private WebElement cancelFrequencyButtonElement;
	@FindBy(xpath = "//div[@class='jconfirm-buttons']//button[text()='No']")
	private WebElement configurationPopUpElement;

	public void enterFrequencyDetails(String frequencyName, String dailyNoOfTimes) {
		frequencyNameInputFieldElement.sendKeys(frequencyName);
		dailyNoOfTimesInputFieldElement.sendKeys(dailyNoOfTimes);
		addFrequencyButtonElement.click();
		WebDriverUtility.getInstance().waitUntilElementVisible(configurationPopUpElement);
		configurationPopUpElement.click();
	}
	public WebElement getDynamicFrequencyEditElement(String frequencyName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ frequencyName+"')]/..//a[@href='#']"));
	}
	public void clickEditFrequencyIcon(String frequencyName, WebDriver driver ) {
		getDynamicFrequencyEditElement(frequencyName, driver).click();
	}
	public void selectFrequencyStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, frequencyStatusDropDwonElement);
	}
	public void updateFrequency(String status) {
		selectFrequencyStatus(status);
		updateFrequencyButtonElement.click();
	}
}
