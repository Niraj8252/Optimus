package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class ItemOrderingScreenPage {
	public ItemOrderingScreenPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "ddlItems")
	private WebElement itemDropdownElement;
	@FindBy(id = "ddlBatchNumber")
	private WebElement batchNumberDropdownElement;
	@FindBy(id = "btnAddItems")
	private WebElement addButtonElement;
	@FindBy(id = "btnApprovePatientConsumption")
	private WebElement saveButtonElement;
	
	public void selectItemDetails(String itemName, String batchNumber) {
		WebDriverUtility.getInstance().selectDropdownBox(itemName, itemDropdownElement);
		WebDriverUtility.getInstance().selectDropdownBox(batchNumber, batchNumberDropdownElement);
		addButtonElement.click();
		saveButtonElement.click();
	}
 }
