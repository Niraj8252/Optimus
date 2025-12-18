package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterReligionPage {
	public MasterReligionPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "txtReligion")
	private WebElement religionFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement religionStatusDropDownElement;
	@FindBy(id = "btnAddReligion")
	private WebElement addReligionButtonElement;
	@FindBy(id = "btnUpdateReligion")
	private WebElement updateReligionButtonElement;
	@FindBy(id = "btnCancelReligion")
	private WebElement cancelReligionButtonElement;
	
	public void enterReligionDetails(String religion ) {
		religionFieldElement.sendKeys(religion);
		addReligionButtonElement.click();
	}
	public WebElement getDynamicReligionEditElement(String religion, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ religion+"']/..//a[@href='#']"));
		}
	public void clickEditReligionIcon(String religion, WebDriver driver ) {
		getDynamicReligionEditElement(religion, driver).click();
	}
	public void selectReligionStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, religionStatusDropDownElement);
		}
	public void updateReligion(String status) {
		selectReligionStatus(status);
		updateReligionButtonElement.click();
	}

}
