package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;


public class DashboardPage {
	public WebDriverUtility webDriverUtility;

	//Constructor
	public DashboardPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//Elements
//	@FindBy(id="profile")
	@FindBy(xpath = "//li[@class='dropdown user user-menu']//a[@href='#']//img[@alt='User Image']")
	private WebElement profileElement;
	@FindBy(id = "btnLogout")
	private WebElement logoutElement;
	@FindBy(xpath = "//span[@class='custom-logo']")
	private WebElement homeLogoElement;
	@FindBy(xpath="//div[@id='DashboardIconList']//div[@class='col-md-2']//h5[text()='Master data dashboard']")
	private WebElement masterDataDashboardElement;
	@FindBy(xpath = "//div[@id='DashboardIconList']//div[@class='col-md-2']//h5[text()='Patients central']")
	private WebElement patientCentralDashboardIconElement;
	@FindBy(xpath = "//div[@id='DashboardIconList']//div[@class='col-md-2']//h5[text()='Patient on board']")
	private WebElement patientOnBoardDashboardIconElement;
	@FindBy(xpath= "//div[@id='DashboardIconList']//div[@class='col-md-2']//h5[text()='Staff']")
	private WebElement staffDashboardIconElement;


	//Business library/Methods
	public void clickLogoutButton() {
		WebDriverUtility.getInstance().waitUntilElementVisible(profileElement);
		profileElement.click();
		//		WebDriverUtility.getInstance().waitUntilElementVisible(logoutElement);
		logoutElement.click();
	}
	public void clickMasterDataDashboardIcon() {
		masterDataDashboardElement.click();
	}
	public void clickhomeLogo() {
		homeLogoElement.click();
	}
	public void clickPatientCentralIcon() {
		patientCentralDashboardIconElement.click();
	}
	public void clickPatientOnBoardIcon() {
		patientOnBoardDashboardIconElement.click();
	}
	public void clickStaffIcon() {
		staffDashboardIconElement.click();
	}
}
