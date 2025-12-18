package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterMaritalStatusPage {
	public MasterMaritalStatusPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "txtMaritalStatus")
	private WebElement maritalStatusFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement maritalStatusDropDwonElement;
	@FindBy(id = "btnAddMaritalStatus")
	private WebElement addMaritalButtonElement;
	@FindBy(id = "btnUpdateMaritalStatus")
	private WebElement updateMaritalButtonElement;
	@FindBy(id = "btnCancelMaritalStatus")
	private WebElement cancelMaritalButtonElement;
	
	public void enterMaritalDetails(String maritalStatus) {
		maritalStatusFieldElement.sendKeys(maritalStatus);
		addMaritalButtonElement.click();
	}
	public WebElement getDynamicMaritalStatusEditElement(String maritalStatus, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ maritalStatus+"']/..//a[@href='#']"));
		}
	public void clickEditMaritalStatusIcon(String maritalStatus, WebDriver driver ) {
		getDynamicMaritalStatusEditElement(maritalStatus, driver).click();
	}
	public void selectMaritalStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, maritalStatusDropDwonElement);
		}
	public void updateMaritalStatus(String status) {
		selectMaritalStatus(status);
		updateMaritalButtonElement.click();
	}


}
