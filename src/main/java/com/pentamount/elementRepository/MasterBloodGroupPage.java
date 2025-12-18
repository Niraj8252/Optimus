package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterBloodGroupPage {
	public MasterBloodGroupPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtBloodgroup")
	private WebElement bloodGroupFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement bloodGroupStatusDropDownElement;
	@FindBy(id = "btnAddBloodGroup")
	private WebElement addBloodGroupButtonElement;
	@FindBy(id = "btnUpdateBloodGroup")
	private WebElement updateBloodGroupButtonElement;
	@FindBy(id = "btnCancelBloodGroup")
	private WebElement cancelBloodGroupButtonElement;
	
	public void enterBloodGroupDetails(String bloodGroup ) {
		bloodGroupFieldElement.sendKeys(bloodGroup);
		addBloodGroupButtonElement.click();
	}
	public WebElement getDynamicBloodGroupEditElement(String bloodGroup, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ bloodGroup+"']/..//a[@href='#']"));
		}
	public void clickEditBloodGroupIcon(String bloodGroup, WebDriver driver ) {
		getDynamicBloodGroupEditElement(bloodGroup, driver).click();
	}
	public void selectBloodGroupStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, bloodGroupStatusDropDownElement);
		}
	public void updateBloodGroup(String status) {
		selectBloodGroupStatus(status);
		updateBloodGroupButtonElement.click();
	}

}
