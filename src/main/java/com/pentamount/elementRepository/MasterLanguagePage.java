package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterLanguagePage {
	public MasterLanguagePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtLanguageCode")
	private WebElement languageCodeFieldElement;
	@FindBy(id = "txtLanguage")
	private WebElement languageNameFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement languageStatusDropDownElement;
	@FindBy(id = "btnAddLanguage")
	private WebElement addLanguageButtonElement;
	@FindBy(id = "btnUpdateLanguage")
	private WebElement updateLanguageButtonElement;
	@FindBy(id = "btnCancelLanguage")
	private WebElement cancelLanguageButtonElement;
	@FindBy(xpath = "//div[@id='tblLanguage_length']//select[@name='tblLanguage_length']")
	private WebElement showEntriesDropdownElement;
	
	public void enterLanguageDetails(String languageCode, String languageName ) {
		languageCodeFieldElement.sendKeys(languageCode);
		languageNameFieldElement.sendKeys(languageName);
		addLanguageButtonElement.click();
	}
	public WebElement getDynamicLanguageEditElement(String languageName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ languageName+"']/..//a[@href='#']"));
		}
	public void clickEditLanguageIcon(String languageName, WebDriver driver ) {
		WebDriverUtility.getInstance().selectDropdownBox(showEntriesDropdownElement, "150");
		getDynamicLanguageEditElement(languageName, driver).click();
	}
	public void selectLanguageStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, languageStatusDropDownElement);
		}
	public void updateLanguage(String status) {
		selectLanguageStatus(status);
		updateLanguageButtonElement.click();
	}

}
