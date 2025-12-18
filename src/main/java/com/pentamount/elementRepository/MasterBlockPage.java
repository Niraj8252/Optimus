package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterBlockPage {
	public MasterBlockPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "ddlChapter")
	private WebElement chapterDropDownElement;
	@FindBy(id ="txtBlock")
	private WebElement blockNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement blockStatusDropDwonElement;
	@FindBy(id = "btnAddBlock")
	private WebElement addBlockButtonElement;
	@FindBy(id = "btnUpdateBlock")
	private WebElement updateBlockButtonElement;
	@FindBy(id = "btnCancelBlock")
	private WebElement cancelBlockButtonElement;

	public void enterBlockDetails(String chapter, String blockName) {
		WebDriverUtility.getInstance().selectDropdownBox(chapter, chapterDropDownElement);
		blockNameInputFieldElement.sendKeys(blockName);
		addBlockButtonElement.click();
	}
	public WebElement getDynamicBlockEditElement(String blockName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ blockName+"')]/..//a[@href='#']"));
	}
	public void clickEditBlockIcon(String blockName, WebDriver driver ) {
		getDynamicBlockEditElement(blockName, driver).click();
	}
	public void selectBlockStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, blockStatusDropDwonElement);
	}
	public void updateBlock(String status) {
		selectBlockStatus(status);
		updateBlockButtonElement.click();
	}
}
