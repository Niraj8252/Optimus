package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersAllergyCategoryPage {
	public MastersAllergyCategoryPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtAllergyCategoryCode")
	private WebElement allergyCodeInputFieldElement;
	@FindBy(id ="txtAllergyCategoryName")
	private WebElement allergyNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement allergyStatusDropDwonElement;
	@FindBy(id = "btnAddAllergyCategory")
	private WebElement addAllergyButtonElement;
	@FindBy(id = "btnUpdateAllergyCategory")
	private WebElement updateAllergyButtonElement;
	@FindBy(id = "btnCancelAllergyCategory")
	private WebElement cancelAllergyButtonElement;

	public void enterAllergyDetails(String allergyCode, String allergyName) {
		allergyCodeInputFieldElement.sendKeys(allergyCode);
		allergyNameInputFieldElement.sendKeys(allergyName);
		addAllergyButtonElement.click();
	}
	public WebElement getDynamicAllergyEditElement(String allergyName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ allergyName+"')]/..//a[@href='#']"));
	}
	public void clickEditAllergyIcon(String allergyName, WebDriver driver ) {
		getDynamicAllergyEditElement(allergyName, driver).click();
	}
	public void selectAllergyStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, allergyStatusDropDwonElement);
	}
	public void updateAllergy(String status) {
		selectAllergyStatus(status);
		updateAllergyButtonElement.click();
	}
}
