package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterDenialCodePage {
	public MasterDenialCodePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "txtDenialCode")
	private WebElement denialCodeFieldElement;
	@FindBy(id = "txtDenialName")
	private WebElement denialCodeNameFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement denialCodeStatusDropDownElement;
	@FindBy(id = "btnAddDenialCode")
	private WebElement addDenialCodeButtonElement;
	@FindBy(id = "btnUpdateDenialCode")
	private WebElement updateDenialCodeButtonElement;
	@FindBy(id = "btnCancelDenialCode")
	private WebElement cancelDenialCodeButtonElement;
	
	public void enterDenialCodeDetails(String denialCode, String denialCodeName ) {
		denialCodeFieldElement.sendKeys(denialCode);
		denialCodeNameFieldElement.sendKeys(denialCodeName);
		addDenialCodeButtonElement.click();
	}
	public WebElement getDynamicDenialCodeEditElement(String denialCodeName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ denialCodeName+"']/..//a[@href='#']"));
		}
	public void clickEditDenialCodeIcon(String denialCodeName, WebDriver driver ) {
		getDynamicDenialCodeEditElement(denialCodeName, driver).click();
	}
	public void selectDenialCodeStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, denialCodeStatusDropDownElement);
		}
	public void updateDenialCode(String status) {
		selectDenialCodeStatus(status);
		updateDenialCodeButtonElement.click();
	}


}
