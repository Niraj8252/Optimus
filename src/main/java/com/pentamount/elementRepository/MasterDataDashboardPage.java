package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class MasterDataDashboardPage {
	
	// Constructor
	public MasterDataDashboardPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Elements
	@FindBy(xpath = "//a[@href='MastersTitle.html']")
	private WebElement addTitleLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersStaffType.html']")
	private WebElement addStaffTypeLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersStaffRole.html']")
	private WebElement addStaffRoleLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersGender.html']")
	private WebElement addGenderLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersNationality.html']")
	private WebElement addNationalityLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersMaritalStatus.html']")
	private WebElement addMaritalStatusLinkElemnt;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersEmploymentStatus.html']")
	private WebElement addEmployementStatusLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersDenialCode.html']")
	private WebElement addDenialCodeLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersBloodGroup.html']")
	private WebElement addBloodGroupLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersPatientType.html']")
	private WebElement addPatientTypeLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersReligion.html']")
	private WebElement addReligionLinkElement;
	@FindBy(xpath = "//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersRelationType.html']")
	private WebElement addRelationTypeLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MastersLanguage.html']")
	private WebElement addLanguageLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MasterSource.html']")
	private WebElement addSourceLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MasterPdfField.html']")
	private WebElement addPdfFieldLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='AssessmentMaster.html']")
	private WebElement addAssessmentMethodLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='FallRiskMaster.html']")
	private WebElement addFallRiskLinkElement;
	@FindBy(xpath ="//h3[text()='General Masters']/../following-sibling::div[@class='box-body']//a[@href='MasterChecklistProperty.html']")
	private WebElement addChecklistPropertyLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersIngredient.html']")
	private WebElement addIngredientLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersFrequency.html']")
	private WebElement addFrequencyLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MedicineList.html']")
	private WebElement addMedicineListLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersChapter.html']")
	private WebElement addChapterLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersBlock.html']")
	private WebElement addBlockLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersIcdType.html']")
	private WebElement addIcdTypeLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersICD.html']")
	private WebElement addICDLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersAllergyCategory.html']")
	private WebElement addAllergyCategoryLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersSubstance.html']")
	private WebElement addSubstanceLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersComplaints.html']")
	private WebElement addComplaintsLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersImmunization.html']")
	private WebElement addImmunizationLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersROShead.html']")
	private WebElement addROSheadLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersROSdetails.html']")
	private WebElement addROSDetailsLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersSexualOrientation.html']")
	private WebElement addSexualOrientationLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersSmokingStatus.html']")
	private WebElement addSmokingStatusLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersSmokingType.html']")
	private WebElement addSmokingTypeLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersForm.html']")
	private WebElement addFormLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersFunctions.html']")
	private WebElement addFunctionsLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersQuality.html']")
	private WebElement addQualityLinkElement;
	@FindBy(xpath ="//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MasterBrand.html']")
	private WebElement addBrandLinkElement;
	
	//Business Library
	public void clickAddTitleLink() {
		addTitleLinkElement.click();
	}
	public void clickStaffTypeLink() {
		addStaffTypeLinkElement.click();
	}
	public void clickAddStaffRoleLink() {
		addStaffRoleLinkElement.click();
	}
	public void clickAddGenderLink() {
		addGenderLinkElement.click();
	}
	public void clickAddNationalityLink() {
		addNationalityLinkElement.click();
	}
	public void clickAddMaritalLink() {
		addMaritalStatusLinkElemnt.click();
	}
	public void clickAddEmploymentLink() {
		addEmployementStatusLinkElement.click();
	}
	public void clickAddDenialCodeLink() {
		addDenialCodeLinkElement.click();
	}
	public void clickAddBloodGroupLink() {
		addBloodGroupLinkElement.click();
	}
	public void clickAddPatientTypeLink() {
		addPatientTypeLinkElement.click();
	}
	public void clickAddReligionLink() {
		addReligionLinkElement.click();
	}
	public void clickAddRelationTypeLink() {
		addRelationTypeLinkElement.click();
	}
	public void clickAddLanguageLink() {
		addLanguageLinkElement.click();
	}
	public void clickAddSourceLink() {
		addSourceLinkElement.click();
	}
	public void clickAddPdfFieldLink() {
		addPdfFieldLinkElement.click();
	}
	public void clickAddAssessmentMethodLink() {
		addAssessmentMethodLinkElement.click();
	}
	public void clickAddFallRiskLink() {
		addFallRiskLinkElement.click();
	}
	public void clickAddChecklistPropertyLink() {
		addChecklistPropertyLinkElement.click();
	}
	public void clickAddIngredientLink() {
		addIngredientLinkElement.click();
	}
	public void clickAddFrequencyLink() {
		addFrequencyLinkElement.click();
	}
	public void clickAddMedicineListLink() {
		addMedicineListLinkElement.click();
	}
	public void clickAddChapterLink() {
		addChapterLinkElement.click();
	}
	public void clickAddBlockLink() {
		addBlockLinkElement.click();
	}
	public void clickIcdTypeLink() {
		addIcdTypeLinkElement.click();
	}
	public void clickICDLink() {
		addICDLinkElement.click();
	}
	public void clickAllergyCategoryLink() {
		addAllergyCategoryLinkElement.click();
	}
	public void clickSubstanceLink() {
		addSubstanceLinkElement.click();
	}
	public void clickComplaintsLink() {
		addComplaintsLinkElement.click();
	}
	public void clickImmunizationLink() {
		addImmunizationLinkElement.click();
	}
	public void clickROSheadLink() {
		addROSheadLinkElement.click();
	}
	public void clickROSDetailsLink() {
		addROSDetailsLinkElement.click();
	}
	public void clickAddSexualOrientationLink() {
		addSexualOrientationLinkElement.click();
	}
	public void clickAddSmokingStatusLink() {
		addSmokingStatusLinkElement.click();
	}
	public void clickAddSmokingTypeLink() {
		addSmokingTypeLinkElement.click();
	}
	public void clickAddFormLink() {
		WebDriverUtility.getInstance().waitUntilElementVisible(addFormLinkElement);
		addFormLinkElement.click();
	}
	public void clickAddFunctionsLink() {
		addFunctionsLinkElement.click();
	}
	public void clickAddQualityLink() {
		addQualityLinkElement.click();
	}
	public void clickAddBrandLink() {
		addBrandLinkElement.click();
	}
}
