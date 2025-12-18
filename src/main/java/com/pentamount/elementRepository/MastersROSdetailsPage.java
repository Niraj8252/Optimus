package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersROSdetailsPage {
	public MastersROSdetailsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="ddlRosHead")
	private WebElement rosHeadDropDownElement;
	@FindBy(id = "txtDetailCode")
	private WebElement rosDetailsCodeInputFieldElement;
	@FindBy(id ="txtDetailName")
	private WebElement rosDetailsNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement rosDetailsStatusDropDwonElement;
	@FindBy(id = "btnAddROSdetails")
	private WebElement addROSDetailsButtonElement;
	@FindBy(id = "btnUpdateROSdetails")
	private WebElement updateROSDetailsButtonElement;
	@FindBy(id = "btnCancelROSdetails")
	private WebElement cancelROSDetailsButtonElement;

	public void enterROSDetailsDetails(String rosHeadCode, String roshead, String rosDetailsCode, String rosDetailsName) {
		WebDriverUtility.getInstance().waitUntilElementVisible(rosHeadDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(rosHeadCode+" "+ roshead, rosHeadDropDownElement);
		rosDetailsCodeInputFieldElement.sendKeys(rosDetailsCode);
		rosDetailsNameInputFieldElement.sendKeys(rosDetailsName);
		addROSDetailsButtonElement.click();
	}
	public WebElement getDynamicROSDetailsEditElement(String rosDetailsName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ rosDetailsName+"')]/..//a[@href='#']"));
	}
	public void clickEditROSDetailsIcon(String rosDetailsName, WebDriver driver ) {
		getDynamicROSDetailsEditElement(rosDetailsName, driver).click();
	}
	public void selectROSDetailsStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, rosDetailsStatusDropDwonElement);
	}
	public void updateROSDetails(String status) {
		selectROSDetailsStatus(status);
		updateROSDetailsButtonElement.click();
	}
}
