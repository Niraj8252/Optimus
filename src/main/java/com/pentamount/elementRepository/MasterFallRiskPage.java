package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MasterFallRiskPage {
		public MasterFallRiskPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(id = "btnNew")
		private WebElement newFallRiskButtonFieldElement;
		
		public void clickNewFallRiskButton( ) {
			newFallRiskButtonFieldElement.click();
		}
		public WebElement getDynamicFallRiskEditElement(String fallRiskName, WebDriver driver){
			 return driver.findElement(By.xpath("//td[contains(text(),'"+ fallRiskName+"')]/..//a[@href='#']"));
			}
		public void clickEditFallRiskIcon(String fallRiskName, WebDriver driver ) {
			getDynamicFallRiskEditElement(fallRiskName, driver).click();
		}
}
