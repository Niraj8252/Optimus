package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterGenderPage {
	public MasterGenderPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtGender")
	private WebElement masterGenderFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement genderStatusDropDwonElement;
	@FindBy(id = "btnAddGender")
	private WebElement addGenderButtonElement;
	@FindBy(id = "btnUpdateGender")
	private WebElement updateGenderButtonElement;
	@FindBy(id = "btnCancelGender")
	private WebElement cancelGenderButtonElement;
	
	public void enterGenderDetails(String gender) {
		masterGenderFieldElement.sendKeys(gender);
		addGenderButtonElement.click();
	}
	public WebElement getDynamicGenderEditElement(String gender, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ gender+"')]/..//a[@href='#']"));
		}
	public void clickEditgenderIcon(String gender, WebDriver driver ) {
		getDynamicGenderEditElement(gender, driver).click();
	}
	public void selectGenderStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, genderStatusDropDwonElement);
		}
	public void updateGender(String status) {
		selectGenderStatus(status);
		updateGenderButtonElement.click();
	}
	

}
