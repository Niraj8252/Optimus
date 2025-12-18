package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterStaffTypePage {
	
	public MasterStaffTypePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
@FindBy(id = "txtStaffTypeCode")
private WebElement staffTypeCodeElement;
@FindBy(id = "txtStaffTypeName")
private WebElement staffTypeNameElement;
@FindBy(id = "boolStatus")
private WebElement statusDropDownElement;
@FindBy(id = "btnAdd")
private WebElement addButtonElemnt;
@FindBy(id = "btnUpdate")
private WebElement updateButtonElement;
@FindBy(id = "btnCancel")
private WebElement cancelButtonElement;
//@FindBy(xpath = "//td[text()='string']/..//a[@href='#']")
//public WebElement editStatffTypeButtonElement;

public void enterStaffTypeDetails(String staffTypeCode, String staffTypeName) {
	staffTypeCodeElement.sendKeys(staffTypeCode);
	staffTypeNameElement.sendKeys(staffTypeName);
	addButtonElemnt.click();
}
public WebElement getDynamicStaffTypeEmement(String staffTypeName, WebDriver driver){
	 return driver.findElement(By.xpath("//td[text()='"+ staffTypeName+"']/..//a[@href='#']"));
	}
public void clickEditStaffType(String staffTypeName, WebDriver driver) {
	getDynamicStaffTypeEmement(staffTypeName, driver).click();
}
public void selectStaffTypeStatus(String staffTypestatus) {
	WebDriverUtility.getInstance().selectDropdownBox(staffTypestatus, statusDropDownElement);
	}
public void updateStaffType(String staffTypestatus) {
	selectStaffTypeStatus(staffTypestatus);
	updateButtonElement.click();
}


}
