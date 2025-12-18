package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterStaffRolePage {
	public MasterStaffRolePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtStaffRoleCode")
	private WebElement staffRoleCodeElement;
	@FindBy(id = "txtStaffRoleName")
	private WebElement staffRoleNameElement;
	@FindBy(id = "boolStatus")
	private WebElement staffRoleStatusDropDwonElement;
	@FindBy(id = "btnAdd")
	private WebElement addButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateStaffRoleButtonElement;
	@FindBy(id = "btnCancel")
	private WebElement cancelStaffRoleButtonElement;
	
	public void enterStaffRoleDetails(String staffRoleCode, String staffRoleName) {
		staffRoleCodeElement.sendKeys(staffRoleCode);
		staffRoleNameElement.sendKeys(staffRoleName);
		addButtonElement.click();
	}
	public WebElement getDynamicStaffRoleEditElement(String staffRoleName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ staffRoleName+"')]/..//a[@href='#']"));
		}
	public void clickEditStaffRole(String staffRoleName, WebDriver driver ) {
		getDynamicStaffRoleEditElement(staffRoleName, driver).click();
	}
	public void selectStaffRoleStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, staffRoleStatusDropDwonElement);
		}
	public void updateStaffRole(String status) {
		selectStaffRoleStatus(status);
		updateStaffRoleButtonElement.click();
	}

}
