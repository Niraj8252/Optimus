package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterAssessmentScreenPage {
	public MasterAssessmentScreenPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtName")
	private WebElement assessmentNameFieldElement;
	@FindBy(id ="ddlAssessmentType")
	private WebElement assessmentTypeDropDownFieldElement;
	@FindBy(id = "ddlForms")
	private WebElement formTypeDropDownFieldElement;
	@FindBy(id ="ddlStatus")
	private WebElement assessmentStatusDropDownFieldElement;
	@FindBy(id = "btnScoringModal")
	private WebElement addAssessmentPlusIcon;
	@FindBy(id = "txtLevelName")
	private WebElement levelNameInputFieldElement;
	@FindBy(id ="txtStartScore")
	private WebElement startScoreInputFieldElement;
	@FindBy(id ="txtEndScore")
	private WebElement endScoreInputFieldElement;
	@FindBy(id= "ddlLevelIndicator")
	private WebElement levelInidicatorDropDownElement;
	@FindBy(id ="//div[@id='dvScoringModal']//div[@class='form-group']//select[@id='ddlStatus']")
	private WebElement scoringStatusDropDownElement;
	@FindBy(id ="btnSaveScoring")
	private WebElement saveScoringButtonElement;
	@FindBy(id = "btnEditIntegrationDetails")
	private WebElement editScoringIconElement;
	@FindBy(id = "btnUpdateScoring")
	private WebElement updateScoringButtonElement;
	@FindBy(id = "btnSave")
	private WebElement saveAssessmentdButtonElement;
	@FindBy(id = "btnUpdate")
	private WebElement updateAssessmentdButtonElement;
	
	
	public void enterAssessmentMethodDetails(String assessmentName, String assessmentType, String forms, String levelName, String levelStart, String levelEnd, String levelIndicator ) {
		assessmentNameFieldElement.sendKeys(assessmentName);
		WebDriverUtility.getInstance().selectDropdownBox(assessmentType, assessmentTypeDropDownFieldElement);
		WebDriverUtility.getInstance().selectDropdownBox(forms, formTypeDropDownFieldElement);
		addAssessmentPlusIcon.click();
		levelNameInputFieldElement.sendKeys(levelName);
		startScoreInputFieldElement.sendKeys(levelStart);
		endScoreInputFieldElement.sendKeys(levelEnd);
		WebDriverUtility.getInstance().selectDropdownBox(levelIndicator, levelInidicatorDropDownElement);
		saveScoringButtonElement.click();
		saveAssessmentdButtonElement.click();
	}
	
	public void updateAssessmentMethod(String levelName, String levelStart, String levelEnd) {
		editScoringIconElement.click();
		levelNameInputFieldElement.sendKeys(levelName);
		startScoreInputFieldElement.sendKeys(levelStart);
		endScoreInputFieldElement.sendKeys(levelEnd);
		updateScoringButtonElement.click();
		updateAssessmentdButtonElement.click();
	}

}
