package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterNationalityPage {
	public MasterNationalityPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtNationality")
	private WebElement nationalityTextFieldElement;
	@FindBy(id = "txtIdNumberSize")
	private WebElement idNumberSizeFieldElement;
	@FindBy(id = "txtMobileNumberSize")
	private WebElement mobileNubmberSizeFieldElement;
	@FindBy(id = "txtCountryCode")
	private WebElement countryCodeFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement nationalityStatusDropDwonElement;
	@FindBy(id = "btnAddNationality")
	private WebElement addNationalityButtonElement;
	@FindBy(id = "btnUpdateNationality")
	private WebElement updateNationalityButtonElement;
	@FindBy(id = "btnCancelNationality")
	private WebElement cancelNationalityButtonElement;
	
	public void enterNationalityDetails(String nationality, String idNumberSize, String mobileNumberSize, String countryCode) {
		nationalityTextFieldElement.sendKeys(nationality);
		idNumberSizeFieldElement.sendKeys(idNumberSize);
		mobileNubmberSizeFieldElement.sendKeys(mobileNumberSize);
		countryCodeFieldElement.sendKeys(countryCode);
		addNationalityButtonElement.click();
	}
	public WebElement getDynamicNationalityEditElement(String nationality, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ nationality+"']/..//a[@href='#']"));
		}
	public void clickEditNationalityIcon(String nationality, WebDriver driver ) {
		getDynamicNationalityEditElement(nationality, driver).click();
	}
	public void selectNationalityStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, nationalityStatusDropDwonElement);
		}
	public void updateNationality(String status) {
		selectNationalityStatus(status);
		updateNationalityButtonElement.click();
	}

}
