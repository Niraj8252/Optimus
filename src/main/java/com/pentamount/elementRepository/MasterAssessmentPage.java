package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MasterAssessmentPage {
	public MasterAssessmentPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "btnNew")
	private WebElement newAssessmentButtonFieldElement;
	
	public void clickNewAssessmentButton( ) {
		newAssessmentButtonFieldElement.click();
	}
	public WebElement getDynamicAssessmentMethodEditElement(String assessmentName, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ assessmentName+"')]/..//a[@href='#']"));
		}
	public void clickEditAssessmentMethodIcon(String assessmentName, WebDriver driver ) {
		getDynamicAssessmentMethodEditElement(assessmentName, driver).click();
	}

}
