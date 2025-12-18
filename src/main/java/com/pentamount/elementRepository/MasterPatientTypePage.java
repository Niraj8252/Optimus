package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterPatientTypePage {
	public MasterPatientTypePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtPatientType")
	private WebElement patientTypeFieldElement;
	@FindBy(id = "ddlStatus")
	private WebElement patientTypeStatusDropDownElement;
	@FindBy(id = "btnAddPatientType")
	private WebElement addPatientTypeButtonElement;
	@FindBy(id = "btnUpdatePatientType")
	private WebElement updatePatientTypeButtonElement;
	@FindBy(id = "btnCancelPatientType")
	private WebElement cancelPatientTypeButtonElement;
	
	public void enterPatientTypeDetails(String patientType ) {
		patientTypeFieldElement.sendKeys(patientType);
		addPatientTypeButtonElement.click();
	}
	public WebElement getDynamicPatientTypeEditElement(String patientType, WebDriver driver){
		 return driver.findElement(By.xpath("//td[text()='"+ patientType+"']/..//a[@href='#']"));
		}
	public void clickEditPatientTypeIcon(String patientType, WebDriver driver ) {
		getDynamicPatientTypeEditElement(patientType, driver).click();
	}
	public void selectPatientTypeStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, patientTypeStatusDropDownElement);
		}
	public void updatePatientType(String status) {
		selectPatientTypeStatus(status);
		updatePatientTypeButtonElement.click();
	}

}
