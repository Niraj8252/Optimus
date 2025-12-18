package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterBrandPage {
	public MasterBrandPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtBrandCode")
	private WebElement brandCodeInputFieldElement;
	@FindBy(id = "txtBrandName")
	private WebElement brandNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement brandStatusDropDwonElement;
	@FindBy(id = "btnAddBrand")
	private WebElement addBrandButtonElement;
	@FindBy(id = "btnUpdateBrand")
	private WebElement updateBrandButtonElement;
	@FindBy(id = "btnCancelBrand")
	private WebElement cancelBrandButtonElement;

	public void enterBrandDetails( String brandCode, String brandName) {
		brandCodeInputFieldElement.sendKeys(brandCode);
		brandNameInputFieldElement.sendKeys(brandName);
		addBrandButtonElement.click();
	}
	public WebElement getDynamicBrandEditElement(String brandName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ brandName+"')]/..//a[@href='#']"));
	}
	public void clickEditBrandIcon(String brandName, WebDriver driver ) {
		getDynamicBrandEditElement(brandName, driver).click();
	}
	public void selectBrandStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, brandStatusDropDwonElement);
	}
	public void updateBrand(String status) {
		selectBrandStatus(status);
		updateBrandButtonElement.click();
	}
}
