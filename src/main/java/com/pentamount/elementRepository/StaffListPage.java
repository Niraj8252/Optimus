package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StaffListPage {
	public StaffListPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "btnNew")
	private WebElement newButtonElement;
	
	public void clickNewButton() {
		newButtonElement.click();
	}

}
