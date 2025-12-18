package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class PatientOnBoardPage {
	public PatientOnBoardPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='box-body']//h4[@id='lblPatientName']")
	private WebElement patientNameTextElement;
	@FindBy(id = "ddlDepartment")
	private WebElement departmentDropDownElement;
	@FindBy(id = "ddlProvider")
	private WebElement providerDropdownElement;
	@FindBy(id = "ddlLocations")
	private WebElement locationDrpDownElement;
	@FindBy(id = "SaveOnlyVisit")
	private WebElement saveVisitButtonElement;
	
	public void selectVisitDetails(String department, String provider, String location)  {
		WebDriverUtility.getInstance().waitUntilElementVisible(departmentDropDownElement);
		WebDriverUtility.getInstance().selectDropdownBox(department, departmentDropDownElement);
		WebDriverUtility.getInstance().waitUntilElementVisible(providerDropdownElement);
		WebDriverUtility.getInstance().selectDropdownBox(provider, providerDropdownElement);
		WebDriverUtility.getInstance().waitUntilElementVisible(locationDrpDownElement);
//		WebDriverUtility.getInstance().selectDropdownBox(location, locationDrpDownElement);
		WebDriverUtility.getInstance().waitUntilElementVisible(saveVisitButtonElement);
		saveVisitButtonElement.click();
	}
	public WebElement getDepartmentDropDownElement() {
		return departmentDropDownElement;
	}
	public String getPatientName() {
		return patientNameTextElement.getText();
	}
	public WebElement getPatientNameElement() {
		return patientNameTextElement;
	}
	
}
