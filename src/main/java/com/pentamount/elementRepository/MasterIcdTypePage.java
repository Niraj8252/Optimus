package com.pentamount.elementRepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterIcdTypePage {
	public MasterIcdTypePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtIcdTypeName")
	private WebElement icdTypeNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement icdTypeStatusDropDwonElement;
	@FindBy(id = "btnAddIcdType")
	private WebElement addIcdTypeButtonElement;
	@FindBy(id = "btnUpdateIcdType")
	private WebElement updateIcdTypeButtonElement;
	@FindBy(id = "btnCancelIcdType")
	private WebElement cancelIcdTypeButtonElement;
	@FindBy(xpath ="//table[@id='tblIcdType']//tbody[@id='tblIcdTypeBody']//tr//td[2]")
	private List<WebElement> icdTypeListElement;

	public List<WebElement> list() {
		return icdTypeListElement;
	}
	public void enterIcdTypeDetails(String icdTypeName, WebDriver driver) {
//		List<WebElement> list = list();
		List<WebElement> list = driver.findElements(By.xpath("//table[@id='tblIcdType']//tbody[@id='tblIcdTypeBody']//tr//td[2]"));
		for(WebElement icdTypeElement : list) {
			System.out.println(icdTypeElement.getText() );
			if(!icdTypeElement.getText().equalsIgnoreCase(icdTypeName) || icdTypeElement.getText().isEmpty() /*|| !icdTypeElement.getText().equalsIgnoreCase(icdTypeName)*/) {
				icdTypeNameInputFieldElement.sendKeys(icdTypeName);
				addIcdTypeButtonElement.click();
			}
		}
	}
	public WebElement getDynamicIcdTypeEditElement(String icdTypeName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ icdTypeName+"')]/..//a[@href='#']"));
	}
	public void clickEditIcdTypeIcon(String icdTypeName, WebDriver driver ) {
		getDynamicIcdTypeEditElement(icdTypeName, driver).click();
	}
	public void selectIcdTypeStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, icdTypeStatusDropDwonElement);
	}
	public void updateIcdType(String status) {
		selectIcdTypeStatus(status);
		updateIcdTypeButtonElement.click();
	}
}
