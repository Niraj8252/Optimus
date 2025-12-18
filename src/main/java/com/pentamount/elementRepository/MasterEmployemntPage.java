package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterEmployemntPage {
	public MasterEmployemntPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtEmploymentStatus")
	private WebElement employmentStatusFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement employmentStatusDropDwonElement;
	@FindBy(id = "btnAddEmploymentStatus")
	private WebElement addEmploymentStatusButtonElement;
	@FindBy(id = "btnUpdateEmploymentStatus")
	private WebElement updateEmploymentStatusButtonElement;
	@FindBy(id = "btnCancelEmploymentStatus")
	private WebElement cancelEmploymentStatusButtonElement;
	
	public void enterEmploymentStatusDetails(String employmentStatus ) {
		employmentStatusFieldElement.sendKeys(employmentStatus);
		addEmploymentStatusButtonElement.click();
	}
	public WebElement getDynamicEmploymentStatusEditElement(String employmentStatus, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ employmentStatus+"']/..//a[@href='#']"));
		}
	public void clickEditEmploymentStatusIcon(String employmentStatus, WebDriver driver ) {
		getDynamicEmploymentStatusEditElement(employmentStatus, driver).click();
	}
	public void selectEmploymentStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, employmentStatusDropDwonElement);
		}
	public void updateEmploymentStatus(String status) {
		selectEmploymentStatus(status);
		updateEmploymentStatusButtonElement.click();
	}

	

}
