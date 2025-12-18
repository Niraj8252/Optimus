package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersComplaintsPage {
	public MastersComplaintsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtComplaintsCode")
	private WebElement complaintsCodeInputFieldElement;
	@FindBy(id ="txtComplaintsName")
	private WebElement complaintsNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement complaintsStatusDropDwonElement;
	@FindBy(id = "btnAddComplaints")
	private WebElement addcomplaintsButtonElement;
	@FindBy(id = "btnUpdateComplaints")
	private WebElement updateComplaintsButtonElement;
	@FindBy(id = "btnCancelComplaints")
	private WebElement cancelComplaintsButtonElement;

	public void enterComplaintsDetails(String complaintsCode, String complaintsName) {
		complaintsCodeInputFieldElement.sendKeys(complaintsCode);
		complaintsNameInputFieldElement.sendKeys(complaintsName);
		addcomplaintsButtonElement.click();
	}
	public WebElement getDynamicComplaintsEditElement(String complaintsName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ complaintsName+"')]/..//a[@href='#']"));
	}
	public void clickEditComplaintsIcon(String complaintsName, WebDriver driver ) {
		getDynamicComplaintsEditElement(complaintsName, driver).click();
	}
	public void selectComplaintsStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, complaintsStatusDropDwonElement);
	}
	public void updateComplaints(String status) {
		selectComplaintsStatus(status);
		updateComplaintsButtonElement.click();
	}
}
