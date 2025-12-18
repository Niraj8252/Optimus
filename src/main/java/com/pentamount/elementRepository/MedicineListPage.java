package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MedicineListPage {
	public MedicineListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "btnNewMedicine")
	private WebElement newMedicineButtonElement;
	
	

	public void clickNewMedicineButton() {
		newMedicineButtonElement.click();
	}
	public WebElement getDynamicMedicineEditElement(String medicineName, WebDriver driver){
		return driver.findElement(By.xpath("//td[contains(text(),'"+ medicineName+"')]/..//a[@href='#']"));
	}
	public void clickEditMedicineIcon(String medicineName, WebDriver driver ) {
		getDynamicMedicineEditElement(medicineName, driver).click();
	}
}
