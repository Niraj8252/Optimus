package com.pentamount.elementRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterMedicinePage {
	
	public MasterMedicinePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "txtMedicineCode")
	private WebElement medicineCodeInputFieldElement;
	@FindBy(id = "txtMedicineName")
	private WebElement medicineNameFieldElement;
	@FindBy(id ="ddlMedicationType")
	private WebElement medicineTypeDropdownElement;
	@FindBy(id = "ddlStatus")
	private WebElement medicineStatusDropDwonElement;
	@FindBy(id = "btnAdd")
	private WebElement addMedicineButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateMedicineButtonElement;
	
	public void enterMedicineDetails(String medicineCode, String medicineName, String medicineType) {
		medicineCodeInputFieldElement.sendKeys(medicineCode);
		medicineNameFieldElement.sendKeys(medicineName);
		WebDriverUtility.getInstance().selectDropdownBox(medicineType, medicineTypeDropdownElement);
		addMedicineButtonElement.click();
	}
	public void selectMedicineStatus(String status) {
		WebDriverUtility.getInstance().selectDropdownBox(status, medicineStatusDropDwonElement);
	}
	public void updateMedicine(String status) {
		selectMedicineStatus(status);
		updateMedicineButtonElement.click();
	}
}
