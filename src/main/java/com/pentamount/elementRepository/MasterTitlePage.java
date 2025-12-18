package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterTitlePage {
	
	//Constructor
	public MasterTitlePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Elements
	@FindBy(id = "txtTitle")
	private WebElement titleMasterInputField;
	@FindBy(id="btnAddTitle")
	private WebElement addButtonElement;
//	@FindBy(xpath = "//td[text()='Miss']/..//a[@href='#']")
//	public WebElement editButtonElement;
	@FindBy(id = "btnUpdatetitle")
	private WebElement updateTitleButtonElement;
	@FindBy(id = "btnCancelTitle")
	private WebElement cancelTileButtonElement;
	@FindBy(id = "ddlStatus")
	 private WebElement statusDropDownElement;
	
	//Business LIbrary
	public void enterTitle(String title) {
		titleMasterInputField.sendKeys(title);
		addButtonElement.click();
	}
	public WebElement getDynamicTitleEmement(String title, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ title+"']/..//a[@href='#']"));
		}
	public void clickEditTitle(String title, WebDriver driver ) {
		getDynamicTitleEmement(title, driver).click();
	}
	public void selectTitleStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, statusDropDownElement);
		}
	public void updateTitle(String status) {
		selectTitleStatus(status);
		updateTitleButtonElement.click();
	}
	
}
