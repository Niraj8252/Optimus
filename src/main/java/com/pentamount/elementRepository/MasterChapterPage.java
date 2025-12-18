package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterChapterPage {
	public MasterChapterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtChapter")
	private WebElement chapterNameInputFieldElement;
	
	@FindBy(id = "ddlStatus")
	private WebElement chapterStatusDropDwonElement;
	@FindBy(id = "btnAddChapter")
	private WebElement addChapterButtonElement;
	@FindBy(id = "btnUpdateChapter")
	private WebElement updateChapterButtonElement;
	@FindBy(id = "btnCancelChapter")
	private WebElement cancelChapterButtonElement;

	public void enterChapterDetails(String chapterName) {
		chapterNameInputFieldElement.sendKeys(chapterName);
		addChapterButtonElement.click();
	}
	public WebElement getDynamicChapterEditElement(String chapterName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ chapterName+"')]/..//a[@href='#']"));
	}
	public void clickEditChapterIcon(String chapterName, WebDriver driver ) {
		getDynamicChapterEditElement(chapterName, driver).click();
	}
	public void selectChapterStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, chapterStatusDropDwonElement);
	}
	public void updateChapter(String status) {
		selectChapterStatus(status);
		updateChapterButtonElement.click();
	}

}
