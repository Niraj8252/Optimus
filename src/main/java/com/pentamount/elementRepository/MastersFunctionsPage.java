package com.pentamount.elementRepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MastersFunctionsPage {
	public MastersFunctionsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id ="txtFunctionCode")
	private WebElement functionsCodeInputFieldElement;
	@FindBy(id = "txtFunctionName")
	private WebElement functionsNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement functionsStatusDropDwonElement;
	@FindBy(id = "btnAddFunction")
	private WebElement addFunctionsButtonElement;
	@FindBy(id = "btnUpdateFunction")
	private WebElement updateFunctionsButtonElement;
	@FindBy(id = "btnCancelFunction")
	private WebElement cancelFunctionsButtonElement;
	@FindBy(xpath ="//tbody[@id='tblFunctionBody']//tr//td[3]")
	private List<WebElement> functionListElement;
	@FindBy(xpath = "//div[@id='tblFunction_paginate']//ul//li[@id='tblFunction_next']//a[text()='Next']")
	private WebElement nextpageButtonElement;
	@FindBy(xpath = "//div[@id='tblFunction_length']//select[@name='tblFunction_length']")
	private WebElement showEntriesDropdownElement;

	public void enterFunctionsDetails(String functionsCode, String functionsName) {
		functionsCodeInputFieldElement.sendKeys(functionsCode);
		functionsNameInputFieldElement.sendKeys(functionsName);
		addFunctionsButtonElement.click();
	}
	public WebElement getDynamicFunctionsEditElement(String functionsString, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']"));
	}
//	public void clickEdit(String functionsString, WebDriver driver)  {
//		List<WebElement> list = driver.findElements(By.xpath("//tbody[@id='tblFunctionBody']//tr//td[3]"));
//		for(WebElement s : list) {
//			String text = s.getText();
//			if( text.equals(functionsString))  {
//				driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']")).click();
//				break; 
//			} 
//			else {
//				driver.findElement(By.xpath("//div[@id='tblFunction_paginate']//ul//li[@id='tblFunction_next']//a[text()='Next']")).click();
//				WebDriverUtility.getInstance().scrollTopToBottom();
//				driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']")).click();
//			}
//		}
//	}
	
	public void clickEditFunctionsIcon(String functionsString, WebDriver driver ) {
		WebDriverUtility.getInstance().selectDropdownBox(showEntriesDropdownElement, "150");
		getDynamicFunctionsEditElement(functionsString, driver).click();
	}
	public void selectFunctionsStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, functionsStatusDropDwonElement);
	}
	public void updateFunctions(String status) {
		selectFunctionsStatus(status);
		updateFunctionsButtonElement.click();
	}
}
