package com.pentamount.elementRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterFallRiskScreenPage {
	public MasterFallRiskScreenPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtQuestion")
	private WebElement fallRiskQuestionInputFieldElement;
	@FindBy(id ="ddlAssessmentMethod")
	private WebElement assessmentMethodDropDownFieldElement;
	@FindBy(id = "ddlQuesStatus")
	private WebElement fallRiskStatusDropDownFieldElement;
	@FindBy(id = "btnAnswerModal")
	private WebElement addFallRiskAnswerPlusIcon;
	@FindBy(id = "txtAnswerText")
	private WebElement answerNameInputFieldElement;
	@FindBy(id ="txtScore")
	private WebElement scoreInputFieldElement;
	@FindBy(id ="//div[@id='dvAnswersModal']//div[@class='form-group']//select[@id='ddlStatus']")
	private WebElement answerStatusInputFieldElement;
	@FindBy(id= "btnSaveAnswer")
	private WebElement saveAnswerButtonElelemnt;
	@FindBy(id = "btnEditIntegrationDetails")
	private WebElement editAnswerIconElement;
	@FindBy(id = "btnUpdateAnswer")
	private WebElement updateAnswerButtonElement;
	@FindBy(id = "btnSave")
	private WebElement saveFallRiskButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateFallRiskButtonElement;
	
	
	public void enterFallRiskDetails(String question, String assessmentMethod, String answer, String score ) {
		fallRiskQuestionInputFieldElement.sendKeys(question);
		WebDriverUtility.getInstance().selectDropdownBox(assessmentMethod, assessmentMethodDropDownFieldElement);
		addFallRiskAnswerPlusIcon.click();
		answerNameInputFieldElement.sendKeys(answer);
		scoreInputFieldElement.sendKeys(score);
		saveAnswerButtonElelemnt.click();
		saveFallRiskButtonElement.click();
	}
	public WebElement getDynamicAnswerEditElement(String answer, WebDriver driver){
		 return driver.findElement(By.xpath("//td[contains(text(),'"+ answer +"')]/..//td//a[@id='btnEditIntegrationDetails']"));
		}
	
	public void updateFallRisk(String answer, String score) {
		addFallRiskAnswerPlusIcon.click();
		answerNameInputFieldElement.sendKeys(answer);
		scoreInputFieldElement.sendKeys(score);
		updateAnswerButtonElement.click();
		updateFallRiskButtonElement.click();
	}

}
