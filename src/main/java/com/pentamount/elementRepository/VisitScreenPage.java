package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class VisitScreenPage {
	public VisitScreenPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='box-body']//h4[@id='lblPatientName']")
	private WebElement patientNameTextElement;
	@FindBy(id = "ddlDepartment")
	private WebElement departmentDropdownElement;
	@FindBy(id = "ddlProvider")
	private WebElement providerDropdownElement;
	@FindBy(id = "ddlLocations")
	private WebElement locationDropdownElement;
	@FindBy(id = "OrderTab")
	private WebElement nextButtonElement;
	@FindBy(id = "ddlServiceType")
	private WebElement serviceTypeDropdownElement;
	@FindBy(id = "ddlServices")
	private WebElement servicesDropdownElement;
	@FindBy(id = "SaveServices")
	private WebElement addServiceDetailsButtonElement;
	@FindBy(id = "SaveOnlyVisit")
	private WebElement saveVisitButtonElement;
	@FindBy(id = "SaveVisitOrder")
	private WebElement saveVisitAndOrderButtonElement;
	@FindBy(id = "SaveVisitBill")
	private WebElement saveVisitAndBillButtonElement;

	
	public WebElement getPatientNameElement() {
		return patientNameTextElement;
	}
	public void selectVisitDetails(String department, String provider, String location) {
		WebDriverUtility.getInstance().waitUntilElementVisible(patientNameTextElement);
		WebDriverUtility.getInstance().selectDropdownBox(department, departmentDropdownElement);
		WebDriverUtility.getInstance().waitUntilElementVisible(providerDropdownElement);
		WebDriverUtility.getInstance().selectDropdownBox(provider, providerDropdownElement);
		WebDriverUtility.getInstance().waitUntilElementVisible(locationDropdownElement);
//		WebDriverUtility.getInstance().selectDropdownBox(location, locationDropdownElement);
		nextButtonElement.click();
		saveVisitButtonElement.click();
	}
	
}
