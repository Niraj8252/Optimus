package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterSourcePage {
	public MasterSourcePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtName")
	private WebElement sourceNameFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement sourceStatusDropDownElement;
	@FindBy(id = "btnAdd")
	private WebElement addSourceButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateSourceButtonElement;
	@FindBy(id = "btnCancel")
	private WebElement cancelSourceButtonElement;
	
	public void enterSourceDetails(String source ) {
		sourceNameFieldElement.sendKeys(source);
		addSourceButtonElement.click();
	}
	public WebElement getDynamicSourceEditElement(String source, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ source+"']/..//a[@href='#']"));
		}
	public void clickEditSourceIcon(String source, WebDriver driver ) {
		getDynamicSourceEditElement(source, driver).click();
	}
	public void selectSourceStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, sourceStatusDropDownElement);
		}
	public void updateSource(String status) {
		selectSourceStatus(status);
		updateSourceButtonElement.click();
	}

}
