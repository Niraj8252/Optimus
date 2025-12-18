package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterIngredientPage {
	public MasterIngredientPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtIngredientCode")
	private WebElement ingregientCodeInputFieldElement;
	@FindBy(id ="txtIngredientName")
	private WebElement ingredientNameInputFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement ingredientStatusDropDwonElement;
	@FindBy(id = "btnAddIngredient")
	private WebElement addIngredientButtonElement;
	@FindBy(id = "btnUpdateIngredient")
	private WebElement updateIngredientButtonElement;
	@FindBy(id = "btnCancelIngredient")
	private WebElement cancelIngredientButtonElement;
	
	public void enterIngredientDetails(String ingredientCode, String ingredientName) {
		ingregientCodeInputFieldElement.sendKeys(ingredientCode);
		ingredientNameInputFieldElement.sendKeys(ingredientName);
		addIngredientButtonElement.click();
	}
	public WebElement getDynamicIngredientEditElement(String ingredientName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ ingredientName+"')]/..//a[@href='#']"));
		}
	public void clickEditIngredientIcon(String ingredientName, WebDriver driver ) {
		getDynamicIngredientEditElement(ingredientName, driver).click();
	}
	public void selectIngredientStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, ingredientStatusDropDwonElement);
		}
	public void updateIngredient(String status) {
		selectIngredientStatus(status);
		updateIngredientButtonElement.click();
	}
}
