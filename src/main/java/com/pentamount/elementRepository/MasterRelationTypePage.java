package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterRelationTypePage {
	public MasterRelationTypePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtRelationType")
	private WebElement relationTypeFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement relationTypeStatusDropDownElement;
	@FindBy(id = "btnAddRelationType")
	private WebElement addRelationTypeButtonElement;
	@FindBy(id = "btnUpdateRelationType")
	private WebElement updateRelationTypeButtonElement;
	@FindBy(id = "btnCancelRelationType")
	private WebElement cancelRelationTypeButtonElement;
	
	public void enterRelationTypeDetails(String relationType ) {
		relationTypeFieldElement.sendKeys(relationType);
		addRelationTypeButtonElement.click();
	}
	public WebElement getDynamicRelationTypeEditElement(String relationType, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ relationType+"']/..//a[@href='#']"));
		}
	public void clickEditRelationTypeIcon(String relationType, WebDriver driver ) {
		getDynamicRelationTypeEditElement(relationType, driver).click();
	}
	public void selectRelationTypeStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, relationTypeStatusDropDownElement);
		}
	public void updateRelationType(String status) {
		selectRelationTypeStatus(status);
		updateRelationTypeButtonElement.click();
	}

}
