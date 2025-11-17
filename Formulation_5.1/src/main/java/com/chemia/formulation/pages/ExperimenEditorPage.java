package com.chemia.formulation.pages;

import java.awt.RenderingHints.Key;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class ExperimenEditorPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public ExperimenEditorPage(WebDriver driver) {

		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}
	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Summary section **************

	By BatchNumberFeild = By.xpath("//table[@id='summaryTable']//tr[1]//td/input");

	public void EnterBatchNumber(String BatchNumber) {
		WebElement ele = eutils.waitForElementPresence(BatchNumberFeild, 15);
		eutils.DoSendkeys(ele, BatchNumber);

	}

	By UnitWeightFeild = By.xpath("//table[@id='summaryTable']//tr[1]//td//p-inputnumber/input");
	By EditUnitButton = By.xpath("//mat-icon[@id='editUnitWeightexpsum']");
	By SaveUnitWeightbutton = By.xpath("//mat-icon[@id='saveUnitWeightexpsum']");

	public void EnterUnitWeight(String UnitWeight) throws Exception {

		WebElement ele = eutils.waitForElementPresence(EditUnitButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
		WebElement ele2 = eutils.waitForElementPresence(UnitWeightFeild, 15);
		eutils.DoSendkeys(ele2, UnitWeight);
		Thread.sleep(1000);
		WebElement ele3 = eutils.waitForElementPresence(SaveUnitWeightbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	By MFGMethodDropdown = By.xpath("//table[@id='summaryTable']//tr[2]//td[2]/p-select/span");
	By MFGMethod = By.xpath("(//li[@role='option'])[2]");

	public void SelectMFGMethod() throws Exception {

		WebElement ele = eutils.waitForElementPresence(MFGMethodDropdown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
		WebElement ele3 = eutils.waitForElementPresence(MFGMethod, 15);
		JsUtils.doJsClick(ele3);

	}

	By ROADropdown = By.xpath("//table[@id='summaryTable']//tr[2]//td[3]/p-select/span");
	By ROA = By.xpath("//li[@role='option']/span[text()='Oral']");

	public void SelectROA() throws Exception {

		WebElement ele = eutils.waitForElementPresence(ROADropdown, 151);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
		WebElement ele3 = eutils.waitForElementPresence(ROA, 5);
		JsUtils.doJsClick(ele3);

	}

	public void EnterAimFeild(String Aim) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='experimentAimarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Aim);
		eutils.doSwitchToDefaultContent();

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Formulation Proparties Section ***************

	By AddFormuPropButton = By.xpath("//mat-icon[@id='AddNewRowpc']");

	public void ClickAddFormulationPropButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(AddFormuPropButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By EditFormuPropButton = By.xpath("//mat-icon[@id='editPropertypc']");

	public void ClickEditFormulationPropButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(EditFormuPropButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By RemoveFormuPropButton = By.xpath("//mat-icon[@id='removePropertypc']");

	public void ClickRemoveFormulationPropButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(RemoveFormuPropButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By SaveFormuPropButton = By.xpath("//mat-icon[@id='savePropertypc']");

	public void ClickSaveFormulationPropButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveFormuPropButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By YesRemovePropartiebutton = By
			.xpath("//span[contains(text(),'Property Removal')]/parent::div/following::div//button/span[text()='Yes']");

	public void ClickYesRemovePropartieButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(YesRemovePropartiebutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public void EnterProartieName(String Name, int index) throws Exception {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//mat-table[@id='experimentPropertiesTable']//mat-row[" + index + "]//mat-cell[2]/input"),
				15);
		eutils.DoSendkeys(ele, Name);

	}

	public void EnterProartieValue(String Value, int index) throws Exception {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//mat-table[@id='experimentPropertiesTable']//mat-row[" + index + "]//mat-cell[3]/textarea"),
				15);
		eutils.DoSendkeys(ele, Value);

	}

	public void SelectFormulationProparite(int index) throws Exception {

		WebElement ele = eutils.waitForElementPresence(By.xpath(
				"//mat-table[@id='experimentPropertiesTable']//mat-row[" + index + "]//mat-cell[1]//mat-checkbox"), 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** API Details section **************

	By APIButtonInAPIdetails = By.xpath("//button[@id='showRemoveApibtn']");

	public void ClickAddAPIButtonInAPIDetails() throws Exception {

		WebElement ele = eutils.waitForElementPresence(APIButtonInAPIdetails, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By RemoveAPIButton = By.xpath("//button[@id='showRemoveApibtn']/following-sibling::button");

	public void ClickRemoveAPIButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(RemoveAPIButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By RemoveAPIYesButton = By.xpath("//button/span[contains(text(),'Yes')]");

	public void ClickYesRemoveAPIButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(RemoveAPIYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	// Add api popup
	By click = By.xpath("//th[contains(text(),'compound')]");

	By Materialcodetextfeild = By.xpath("//th[contains(text(),'Material Code')]/parent::tr//p-select/input");

	public void EnterAPIMaterialCodeInAddAPIPopup(String MaterialCode) throws Exception {

		WebElement ele = eutils.waitForElementPresence(Materialcodetextfeild, 15);
		eutils.DoSendkeys(ele, MaterialCode);
		WebElement ele2 = eutils.waitForElementPresence(click, 5);
		JsUtils.doJsClick(ele2);
		Thread.sleep(500);

	}

	By APISaltNameFeild = By.xpath("//th[contains(text(),'API Salt')]/parent::tr//p-select/input");

	public void EnterAPISaltnameInAddAPIPopup(String APISaltName) throws Exception {

		WebElement ele = eutils.waitForElementPresence(APISaltNameFeild, 15);
		eutils.DoSendkeys(ele, APISaltName);
		WebElement ele2 = eutils.waitForElementPresence(click, 5);
		JsUtils.doJsClick(ele2);
		Thread.sleep(500);

	}

	By APIBaseNameFeild = By.xpath("//th[contains(text(),'API Base')]/parent::tr//p-select/input");

	public void EnterAPIBasenameInAddAPIPopup(String APIBaseName) throws Exception {

		WebElement ele = eutils.waitForElementPresence(APISaltNameFeild, 15);
		eutils.DoSendkeys(ele, APIBaseName);
		WebElement ele2 = eutils.waitForElementPresence(click, 5);
		JsUtils.doJsClick(ele2);
		Thread.sleep(500);

	}

	By SaltMolWeightFeild = By.xpath("//th[contains(text(),'(Salt)')]/parent::tr[@class='addAPItabletr']/td[2]/input");

	public void EnterSaltMolWeightInAddAPIPopup(String SaltMolWeight) throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaltMolWeightFeild, 15);
		eutils.DoSendkeys(ele, SaltMolWeight + Keys.TAB);
//		Thread.sleep(1000);
//		WebElement ele2 = eutils.waitForElementPresence(click, 5);
//		JsUtils.doJsClick(ele2);
		Thread.sleep(1000);

	}

	By BaseMolWeightFeild = By.xpath("//th[contains(text(),'(Base)')]/parent::tr[@class='addAPItabletr']/td[2]/input");

	public void EnterBaseMolWeightInAddAPIPopup(String BaseMolWeight) throws Exception {

		WebElement ele = eutils.waitForElementPresence(BaseMolWeightFeild, 15);
		eutils.DoSendkeys(ele, BaseMolWeight + Keys.TAB);
		WebElement ele2 = eutils.waitForElementPresence(click, 5);
		JsUtils.doJsClick(ele2);
		Thread.sleep(500);

	}

	By BaseSameAsSaleCheckBox = By
			.xpath("//th[contains(text(),'compound')]/parent::tr[@class='addAPItabletr']/td[3]/mat-checkbox//input");

	public void SelectBaseSameAsSaltCheckBoxInAddAPIPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(BaseSameAsSaleCheckBox, 15);
		JsUtils.DoMouseHoverclick(ele);
		Thread.sleep(500);

	}

	By OverRideCFButton = By.xpath("//button[@id='OverRideConversionFactorbtn']");

	public void ClickOverRideCFButtonInAddAPIPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(OverRideCFButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By SaveAPIButton = By.xpath("//button[@id='saveAPIbtn']");

	public void ClickSaveAPIButtonOnAddAPIDetailsPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveAPIButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By SaveAPIButton2 = By.xpath("//button[@id='saveEditedAPIbtn']");

	public void ClickSaveAPIButtonOnEditAPIDetailsPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveAPIButton2, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By OverideCFRemarksFeild = By.xpath("//div[text()='Override Remarks']/parent::div//textarea");

	public void EnterOverrideRemarksInAddAPIPopup(String Remarks) throws Exception {

		WebElement ele = eutils.waitForElementPresence(OverideCFRemarksFeild, 15);
		eutils.DoSendkeys(ele, Remarks);
		Thread.sleep(500);

	}

	By SaveOverrideButton = By.xpath("//button[@id='saveCFOverridebtn']");

	public void ClickSaveOverrideButtonInAddAPIPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveOverrideButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By CancelOverrideButton = By.xpath("//button[@id='cancleCFOverRidebtn']");

	public void ClickCancelOverrideButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(CancelOverrideButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By CFValueFeild = By.xpath("//th[contains(text(),'Conversion')]/parent::tr//td[3]/input");

	public void EnterCFValue(String CFvalue) throws Exception {

		WebElement ele = eutils.waitForElementPresence(CFValueFeild, 15);
		eutils.DoSendkeys(ele, CFvalue);
		Thread.sleep(500);

	}

	public void ClickOnAPICodeONAPIdetailsSection(String APIName) throws Exception {

		WebElement ele = eutils.waitForElementClickable(By.xpath("//a[contains(text(),'" + APIName + "')]"), 15);
		JsUtils.DoMouseHoverclick(ele);
		Thread.sleep(1000);

	}

	public void CheckAPICheckBox(String APIName) throws Exception {

		WebElement ele = eutils.waitForElementClickable(
				By.xpath("//a[contains(text(),'" + APIName + "')]/ancestor::tr/td[1]//mat-checkbox"), 15);
		JsUtils.DoMouseHoverclick(ele);
		Thread.sleep(500);

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Stage Details section **************

	By AddStageButton = By.xpath("//button[@id='addstages']");

	public void ClickAddstageButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(AddStageButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By StageNameFeild = By.xpath("//table[@class='MatTableStyle']/tr[1]//input");

	public void EnterStageName(String StageName) throws Exception {

		WebElement ele = eutils.waitForElementPresence(StageNameFeild, 15);
		eutils.DoSendkeys(ele, StageName);
		Thread.sleep(500);

	}

	By BatchSizeFeild = By.xpath("//table[@class='MatTableStyle']/tr[2]//input");

	public void EnterBatchSize(int BatchSize) throws Exception {

		WebElement ele = eutils.waitForElementPresence(BatchSizeFeild, 15);
		eutils.DoSendkeys(ele, String.valueOf(BatchSize));
		Thread.sleep(500);

	}

	By SaveStageButton = By.xpath("//button[@id='saveStageDetails']");

	public void ClickSavestageButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveStageButton, 15);
		JsUtils.doJsClick(ele);

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Manfacturing Formula section **************

	By AddAPIButtonInMFGFormula = By.xpath("//button[@id='addAPImfss']");

	public void ClickAddAPIButtonInMFGFormula() throws Exception {

		WebElement ele = eutils.waitForElementPresence(AddAPIButtonInMFGFormula, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By AddExipientInMFGFormula = By.xpath("//button[@id='addExcipientmfss']");

	public void ClickAddExipientInMFGFormula() throws Exception {

		WebElement ele = eutils.waitForElementPresence(AddExipientInMFGFormula, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By PreviousStageButton = By.xpath("//button[@id='showPreviousStagepopupmfss']");

	public void ClickPreviousStageButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(PreviousStageButton, 15);
		JsUtils.doJsClick(ele);

	}

	By DownloadFormulaButton = By.xpath("//button[@id='generatePDFmfss']");

	public void ClickDownloadFormulaButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(DownloadFormulaButton, 15);
		JsUtils.doJsClick(ele);

	}

	By DownloadDespensingButton = By.xpath("//button[@id='generateDispensingReportmfss']");

	public void ClickDownloadDespensingButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(DownloadDespensingButton, 15);
		JsUtils.doJsClick(ele);

	}

	By AddExcelInMFGFormula = By.xpath("//em[@id='showAddDefaultExcelTemplatemfss']");

	public void ClickAddExcelButtonInMFGFormulasection() throws Exception {

		WebElement ele = eutils.waitForElementPresence(DownloadDespensingButton, 15);
		JsUtils.doJsClick(ele);

	}

	By StageDropDownAddAPIpopup = By.xpath("//table[@class='MatTableStyle']/tr[1]//td//span");

	public void SelecStageInAddAPIpopup(String Stage) throws Exception {

		WebElement ele = eutils.waitForElementPresence(StageDropDownAddAPIpopup, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils
				.waitForElementPresence(By.xpath("//li[@role='option']/span[contains(text(), '" + Stage + "')]"), 15);
		JsUtils.doJsClick(ele2);

	}

	By APIDropDownAddAPIpopup = By.xpath("//table[@class='MatTableStyle']/tr[2]//td//span");

	public void SelecAPIInAddAPIpopup(String APIName) throws Exception {

		WebElement ele = eutils.waitForElementPresence(APIDropDownAddAPIpopup, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils
				.waitForElementPresence(By.xpath("//li[@role='option']/span[contains(text(), '" + APIName + "')]"), 15);
		JsUtils.doJsClick(ele2);

	}

	By StrengthFeildInAddAPIpopup = By.xpath("//table[@class='MatTableStyle']/tr[3]/td/input");

	public void EnterStrengthInAddAPIPopup(int Strength) {

		WebElement ele = eutils.waitForElementPresence(StrengthFeildInAddAPIpopup, 15);
		eutils.DoSendkeys(ele, String.valueOf(Strength));

	}

	By StrengthUOMDrodownInAddAPIpopup = By.xpath("//table[@class='MatTableStyle']/tr[3]/td//span");
	By MGOptionInAddAPIpopup = By.xpath("//li[@role='option']/span[text()='mg']");
	By IUoptionInAddAPIpopup = By.xpath("//li[@role='option']/span[text()='IU']");

	public void SelectStrengthUOMINAddAPIPopup(String UOM) throws Exception {

		WebElement ele2 = eutils.waitForElementPresence(StrengthUOMDrodownInAddAPIpopup, 15);
		JsUtils.doJsClick(ele2);
		Thread.sleep(500);

		if (UOM.equalsIgnoreCase("mg")) {

			WebElement ele3 = eutils.waitForElementPresence(MGOptionInAddAPIpopup, 15);
			JsUtils.doJsClick(ele3);
		} else {

			WebElement ele4 = eutils.waitForElementPresence(IUoptionInAddAPIpopup, 15);
			JsUtils.doJsClick(ele4);
		}

	}

	By SpecificationFeildInAddAPIPopup = By.xpath("//table[@class='MatTableStyle']/tr[4]/td/input");

	public void EnterSpecificationInAddAPIPopup(String Specification) {

		WebElement ele = eutils.waitForElementPresence(SpecificationFeildInAddAPIPopup, 15);
		eutils.DoSendkeys(ele, Specification);

	}

	By APISaveButtonInADDAPIPopup = By.xpath("//button[@id='validateAPImfgf']");

	public void ClickSaveAPIButtonInAddAPIPopup() throws Exception {

		WebElement ele = eutils.waitForElementPresence(APISaveButtonInADDAPIPopup, 15);
		JsUtils.doJsClick(ele);

	}

	By StageDropDownInAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[1]/td[1]//span");

	public void SelectStageInAddExipientPopup(String Stage) throws Exception {

		WebElement ele = eutils.waitForElementPresence(StageDropDownInAddExipientPopup, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='" + Stage + "']"),
				15);
		JsUtils.doJsClick(ele2);

	}

	By MaterialCodeFeildAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[2]/td[1]//input");

	public void EnterMaterialCodeInAddExipientPopup(String MaterialCode) {

		WebElement ele = eutils.waitForElementPresence(MaterialCodeFeildAddExipientPopup, 15);
		eutils.DoSendkeys(ele, MaterialCode + " " + Keys.ENTER);

	}

	By IngredientNameFeildAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[2]/td[2]//input");

	public void EnterIngredientNamedAddExipientPopup(String IngredientName) {

		WebElement ele = eutils.waitForElementPresence(IngredientNameFeildAddExipientPopup, 15);
		eutils.DoSendkeys(ele, IngredientName + " " + Keys.ENTER);

	}

	By FunctionFeildAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[3]/td[1]//input");

	public void EnterFunctionInAddExipientPopup(String IngredientName) {

		WebElement ele = eutils.waitForElementPresence(IngredientNameFeildAddExipientPopup, 15);
		eutils.DoSendkeys(ele, IngredientName + " " + Keys.ENTER);

	}

	By SpecificationFeildAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[3]/td[2]//input");

	public void EnterSpecificationdAddExipientPopup(String Specification) {

		WebElement ele = eutils.waitForElementPresence(SpecificationFeildAddExipientPopup, 15);
		eutils.DoSendkeys(ele, Specification);

	}

	By THValueFeildAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[4]/td[1]//input");

	public void EnterTHValueInAddExipientPopup(int ThValue) {

		WebElement ele = eutils.waitForElementPresence(THValueFeildAddExipientPopup, 15);
		eutils.DoSendkeys(ele, String.valueOf(ThValue));

	}

	By UOMFeildOnAddExipientPopup = By.xpath("//table[@class='MatTableStyle']/tr[4]/td[1]//span");
	By MGOptionInAddExipirntPopup = By.xpath("//li[@role='option']/span[contains(text(),'mg')]");
	By IUOptionInAddExipirntPopup = By.xpath("//li[@role='option']/span[contains(text(),'IU')]");

	public void SelectUOMOnAddExipirntPopup(String UOM) {

		WebElement ele = eutils.waitForElementPresence(UOMFeildOnAddExipientPopup, 15);
		JsUtils.doJsClick(ele);

		if (UOM.equalsIgnoreCase("mg")) {

			WebElement ele1 = eutils.waitForElementPresence(MGOptionInAddExipirntPopup, 15);
			JsUtils.doJsClick(ele1);
		} else {

			WebElement ele2 = eutils.waitForElementPresence(IUOptionInAddExipirntPopup, 15);
			JsUtils.doJsClick(ele2);

		}
	}

	By ExcludeFromCalculationCheckBox = By
			.xpath("//label[contains(text(),'calculation')]/parent::div//input[@type='checkbox']");

	public void SelectexcludeFromClaculationCheckBox(String IngredientName) {

		WebElement ele = eutils.waitForElementPresence(ExcludeFromCalculationCheckBox, 15);
		JsUtils.DoMouseHover(ele);

	}

	By SaveExipientButton = By.xpath("//button[@id='saveExcipientmfgf']");

	public void ClickSaveExipientButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SaveExipientButton, 15);
		JsUtils.doJsClick(ele);

	}

	public boolean GetMaterialNameInDespensingDetails(String Material) {

		WebElement ele = eutils.waitForElementVisible(By.xpath("//div[@id='disp']//span[text()='" + Material + "']"),
				15);
		return ele.isDisplayed();

	}

	public boolean GetMaterialNameInManfacturingFormulaSection(String Material) {

		WebElement ele = eutils
				.waitForElementVisible(By.xpath("//div[@id='mfgFormula']//span[text()='" + Material + "']"), 15);
		return ele.isDisplayed();

	}

	public String GetThQuntityInManfacturingFormulaSection(String Material) {

		WebElement ele = eutils.waitForElementVisible(
				By.xpath("//div[@id='mfgFormula']//span[text()='" + Material + "']/ancestor::tr/td[7]/span[1]"), 15);
		return ele.getText().trim();

	}

	public void ClickSettingIconForMatertialInMFGFormulaSection(String Material) throws Exception {

		WebElement ele = eutils.waitForElementVisible(
				By.xpath("//div[@id='mfgFormula']//span[text()='" + Material + "']/ancestor::tr/td[11]//mat-icon"), 15);

		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By EditMaterialButton = By.xpath("//a[@role='menuitem']//span[text()='Edit']");

	public void ClickEditMaterialbutton() {
		WebElement ele = eutils.waitForElementVisible(EditMaterialButton, 15);
		JsUtils.doJsClick(ele);

	}

	By AddNoteMaterialButton = By.xpath("//a[@role='menuitem']//span[text()='Add Notes']");

	public void ClickAddNoteMaterialbutton() {
		WebElement ele = eutils.waitForElementVisible(AddNoteMaterialButton, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveMaterialButton = By.xpath("//a[@role='menuitem']//span[text()='Remove']");

	public void ClickRemoveMaterialButton() {
		WebElement ele = eutils.waitForElementVisible(RemoveMaterialButton, 15);
		JsUtils.doJsClick(ele);

	}

	By AddBatchDetailsButton = By.xpath("//a[@role='menuitem']//span[text()='Add Batch Details']");

	public void ClickAddBatchDetailsButton() {
		WebElement ele = eutils.waitForElementVisible(AddBatchDetailsButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickSettingIconInDespensingDetailsSection(String Material) throws Exception {

		WebElement ele = eutils.waitForElementVisible(
				By.xpath("//div[@id='disp']//span[text()='" + Material + "']/ancestor::tr/td[12]//mat-icon"), 15);

		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By TechnicalGradeInaddAPIBatchDetailsPopup = By
			.xpath("//span[contains(text(),'Add API Batch')]/parent::div/following::div//table/tbody/tr/td[2]/input");

	public void EnterTechnicalGreadeinAddAPIBatchDetailsPopup(String TechnicalGrade) {

		WebElement ele = eutils.waitForElementPresence(TechnicalGradeInaddAPIBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, TechnicalGrade);

	}

	By SourceInaddAPIBatchDetailsPopup = By
			.xpath("//span[contains(text(),'Add API Batch')]/parent::div/following::div//table/tbody/tr/td[2]/input");

	public void EnterSourceInAddAPIBatchDetailsPopup(String source) {

		WebElement ele = eutils.waitForElementPresence(SourceInaddAPIBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, source);

	}

	By BatchNumberInaddAPIBatchDetailsPopup = By
			.xpath("//span[contains(text(),'Add API Batch')]/parent::div/following::div//table/tbody/tr/td[3]/input");

	public void EnterBatchNumberInAddAPIBatchDetailsPopup(String BatchNumber) {

		WebElement ele = eutils.waitForElementPresence(BatchNumberInaddAPIBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, BatchNumber);

	}

	By PotencyCorrectionEditbuttonInaddAPIBatchDetailsPopup = By
			.xpath("//button[@id='showCalculatePotencyForBatchmfgf']");

	public void ClickPotenceyCorrectionButton() {

		WebElement ele = eutils.waitForElementPresence(PotencyCorrectionEditbuttonInaddAPIBatchDetailsPopup, 15);
		JsUtils.doJsClick(ele);

	}

	By AssayFeild = By.xpath("//th[contains(text(),'Assay')]/parent::tr/td[1]/input");

	public void EnterAssayValue(String AssayValue) {

		WebElement ele = eutils.waitForElementPresence(AssayFeild, 15);
		eutils.DoSendkeys(ele, AssayValue);

	}

	By LODFeild = By.xpath("//th[contains(text(),'LOD')]/parent::tr/td[1]/input");

	public void EnterLODValue(String LODValue) {

		WebElement ele = eutils.waitForElementPresence(LODFeild, 15);
		eutils.DoSendkeys(ele, LODValue);

	}

	By ClaculatePCvalueButton = By.xpath("//button[@id='calculatedPCmfgf']");

	public void ClickCaluclatePCvalueButton() {

		WebElement ele = eutils.waitForElementPresence(ClaculatePCvalueButton, 15);
		JsUtils.doJsClick(ele);

	}

	By CalculatedPCValue = By.xpath("//th[contains(text(),'Calculated Potency')]/parent::tr//td]");

	public String GetCalculatedPCvalue() {

		WebElement ele = eutils.waitForElementVisible(CalculatedPCValue, 15);
		String elem = ele.getText().trim();

		return elem;

	}

	By SavePotencyButton = By.xpath("//button//span[contains(text(),'Save Potency')]");

	public void ClickSavePotencyButton() {

		WebElement ele = eutils.waitForElementPresence(SavePotencyButton, 15);
		JsUtils.doJsClick(ele);

	}

	By ReqBatchQTYFeild = By
			.xpath("//span[contains(text(),'Add API Batch')]/parent::div/following::div//table/tbody/tr/td[7]/span");

	public String GetReqQTY() {

		WebElement ele = eutils.waitForElementVisible(ReqBatchQTYFeild, 15);
		String elem = ele.getText().trim();

		return elem;

	}

	By AvailableQTYFeild = By
			.xpath("//span[contains(text(),'Add API Batch')]/parent::div/following::div//table/tbody/tr/td[8]/input");

	public void EnterAvailableQTYValueInAddAPIBatchDeatils(String AvailableQTY) {

		WebElement ele = eutils.waitForElementPresence(AvailableQTYFeild, 15);
		eutils.DoSendkeys(ele, AvailableQTY);

	}

	By SaveBatchDeatialsButton = By.xpath("//button[@id='saveAPIBatchDetailsmfgfexp']");

	public void ClickSaveBatchDeatialsButton() {

		WebElement ele = eutils.waitForElementPresence(SaveBatchDeatialsButton, 15);
		JsUtils.doJsClick(ele);

	}

	By TobeDispensedQTYvalue = By.xpath("//div[@id='disp']//span[text()='ertet']/ancestor::tr/td[9]/span");

	public String GetTobeDispensedQTY(String Material) {

		WebElement ele = eutils.waitForElementVisible(
				By.xpath("//div[@id='disp']//span[text()='" + Material + "']/ancestor::tr/td[9]/span"), 15);
		String elem = ele.getText().trim();

		return elem;

	}

	By TechnicalGradeInAddExiBatchDetailsPopup = By.xpath(
			"//span[contains(text(),'Add Excipient Batch')]/parent::div/following::div//table/tbody/tr/td[2]/input");

	public void EnterTechnicalGreadeinAddEXPBatchDetailsPopup(String TechnicalGrade) {

		WebElement ele = eutils.waitForElementPresence(TechnicalGradeInAddExiBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, TechnicalGrade);

	}

	By SourceInAddExiBatchDetailsPopup = By.xpath(
			"//span[contains(text(),'Add Excipient Batch')]/parent::div/following::div//table/tbody/tr/td[3]/input");

	public void EnterSourceinAddEXPBatchDetailsPopup(String Source) {

		WebElement ele = eutils.waitForElementPresence(SourceInAddExiBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, Source);

	}

	By BatchnumberInAddExiBatchDetailsPopup = By.xpath(
			"//span[contains(text(),'Add Excipient Batch')]/parent::div/following::div//table/tbody/tr/td[4]/input");

	public void EnterBatchNumberInAddEXPBatchDetailsPopup(String BatchNumber) {

		WebElement ele = eutils.waitForElementPresence(BatchnumberInAddExiBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, BatchNumber);

	}

	By AvailableQTYInAddExiBatchDetailsPopup = By.xpath(
			"//span[contains(text(),'Add Excipient Batch')]/parent::div/following::div//table/tbody/tr/td[8]/input");

	public void EnterAvailableQTYInAddEXPBatchDetailsPopup(String AvailableQTY) {

		WebElement ele = eutils.waitForElementPresence(AvailableQTYInAddExiBatchDetailsPopup, 15);
		eutils.DoSendkeys(ele, AvailableQTY);

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Manfacturing Procedure section **************

	@FindBy(xpath = "//table[contains(@id,'experimentEquipTable')]/tr")
	WebElement totalSteps;

	By MFGStepSettingButton = By.xpath(
			"//table[contains(@id,'experimentEquipTable')]/tr[1]//table[contains(@class,'procedureTable')]/tr[1]/th[5]//mat-icon[@mattooltip='Settings']");

	public void clickOnStepsettingIcon(int index) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//table[contains(@id,'experimentEquipTable')]/tr[" + index
						+ "]//table[contains(@class,'procedureTable')]/tr[1]/th[5]//mat-icon[@mattooltip='Settings']"),
				15);
		JsUtils.doJsClick(ele);
	}

	By InsertStepButton = By.xpath("//a[@role='menuitem']//span[contains(text(),'Insert')]");

	public void clickInsertStepButton() {

		WebElement ele = eutils.waitForElementPresence(InsertStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By EditStepButton = By.xpath("//a[@role='menuitem']//span[contains(text(),'Edit Step')]");

	public void clickEditStepButton() {

		WebElement ele = eutils.waitForElementPresence(EditStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By RemoveStepButtonOnStep = By.xpath("//a[@role='menuitem']//span[contains(text(),'Remove Step')]");

	public void ClickRemoveStepButtonOnStep() {

		WebElement ele = eutils.waitForElementPresence(RemoveStepButtonOnStep, 15);
		JsUtils.doJsClick(ele);
	}

	By AddNotesButton = By.xpath("//a[@role='menuitem']//span[contains(text(),'Add Notes')]");

	public void ClickAddNotesButton() {

		WebElement ele = eutils.waitForElementPresence(AddNotesButton, 15);
		JsUtils.doJsClick(ele);
	}

	By EditObservationButton = By.xpath("//a[@role='menuitem']//span[contains(text(),'Observation')]");

	public void clickEditObservationButton() {

		WebElement ele = eutils.waitForElementPresence(EditObservationButton, 15);
		JsUtils.doJsClick(ele);
	}

	By AddExcelButtonOnStep = By.xpath("//a[@role='menuitem']//span[contains(text(),'Add Excel')]");

	public void clickAddExcelButtonOnStep() {

		WebElement ele = eutils.waitForElementPresence(AddExcelButtonOnStep, 15);
		JsUtils.doJsClick(ele);
	}

	By StepNameFeildOnEditStepPopup = By.xpath("//strong[contains(text(),'Step Name')]/parent::th/following::td/input");

	public void EnterStepNameInEditStepPopup(String StepName) {

		WebElement ele = eutils.waitForElementPresence(StepNameFeildOnEditStepPopup, 15);
		eutils.DoSendkeys(ele, StepName);
	}

	public String GetStepName() {

		WebElement ele = eutils.waitForElementPresence(StepNameFeildOnEditStepPopup, 15);
		return ele.getText().trim();

	}

	public void EnterStepProcedure(String Procedure) {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='mfgstepprocedurearea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Procedure);
		eutils.doSwitchToDefaultContent();

	}

	By SaveStepButtoninEditStepPopup = By.xpath("//button[@id='saveStepmfg']");

	public void ClickSaveStepButtoninEditStepPopup() {

		WebElement ele = eutils.waitForElementPresence(SaveStepButtoninEditStepPopup, 15);
		JsUtils.doJsClick(ele);
	}

	By SaveStepButtoninInseartStepPopup = By.xpath("//button[@id='saveInsertStepAbovemfg']");

	public void ClickSaveStepButtoninInseartStepPopup() {

		WebElement ele = eutils.waitForElementPresence(SaveStepButtoninInseartStepPopup, 15);
		JsUtils.doJsClick(ele);
	}

	public void EnterStepObservation(String observation) {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='mfgprocedureobservation_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, observation);
		eutils.doSwitchToDefaultContent();

	}

	By AddParameterButtonInEditObservationPopup = By.xpath("//button[@id='addParametersmfg']");

	public void ClickAddParameterButtonInEditObservationPopup() {

		WebElement ele = eutils.waitForElementPresence(AddParameterButtonInEditObservationPopup, 15);
		JsUtils.doJsClick(ele);
	}

	By SaveObservationButtonInEditObservationPopup = By.xpath("//button[@id='saveObservationmfg']");

	public void ClickSaveObservationButtonInEditObservationPopup() {

		WebElement ele = eutils.waitForElementPresence(SaveObservationButtonInEditObservationPopup, 15);
		JsUtils.doJsClick(ele);
	}

	By AddStepButton = By.xpath("//button[@id='mgfaddStep']");

	public void ClickAddStepButton() {

		WebElement ele = eutils.waitForElementPresence(AddStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By RemoveStepButton = By.xpath("//button[@id='mfgremoveAllSteps']");

	public void ClickRemoveStepButton() {

		WebElement ele = eutils.waitForElementPresence(RemoveStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By AdjustPredecessorButton = By.xpath("//button[@id='addPredecessormfg']");

	public void ClickAdjustPredecessorButton() {

		WebElement ele = eutils.waitForElementPresence(AdjustPredecessorButton, 15);
		JsUtils.doJsClick(ele);
	}

	public String GetStepUpdatedB(int Index) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//table[contains(@id,'experimentEquipTable')]/tr["
				+ Index + "]//table[contains(@class,'procedureTable')]/tr[1]/th[2]/span"), 15);

		String elem = ele.getText().trim();

		return elem;
	}

	public String GetStep(int index, String StepName) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//table[contains(@id,'experimentEquipTable')]/tr["
				+ index + "]//table[contains(@class,'procedureTable')]/tr[1]/th[1]//span[contains(text(),'" + StepName
				+ "')]"), 15);

		String elem = ele.getText().trim();

		return elem;

	}

	By YesRemoveStepButton = By
			.xpath("//span[contains(text(),'Step Removal')]/parent::div/following::div[2]//button/span[text()='Yes']");

	public void ClickYesRemoveStepbutton() {

		WebElement ele = eutils.waitForElementPresence(YesRemoveStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ProcedureSectionCommentsButton = By
			.xpath("//span[contains(text(),'Procedure')]/following-sibling::mat-icon[@mattooltip='Comment']");

	public void ClickProcedureCommetsButton() {

		WebElement ele = eutils.waitForElementPresence(ProcedureSectionCommentsButton, 15);
		JsUtils.scrollIntoViewCenter(ele);
		JsUtils.doJsClick(ele);
	}

	By ProcedureSectionPrevoiusCommentsButton = By
			.xpath("//span[contains(text(),'Procedure')]/following-sibling::mat-icon[@mattooltip='Previous Comment']");

	public void ClickProcedurePriviousCommetsButton() throws Exception {

		WebElement ele = eutils.waitForElementPresence(ProcedureSectionPrevoiusCommentsButton, 15);
		JsUtils.scrollIntoView(ele);
		Thread.sleep(500);
		JsUtils.doJsClick(ele);
	}

	public void EnterCommentsForProcedureSection(String Comments) {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='mgfcomments_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	public String GetProcedurePreviousComments() {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='mgfcomments_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']/p"), 15);
		String ele = element.getText().trim();
		eutils.doSwitchToDefaultContent();
		return ele;

	}

	public String GetCommentsFormProcedureSection() {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='experimentcomments_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']/p"), 15);
		String ele = element.getText().trim();
		eutils.doSwitchToDefaultContent();
		return ele;
	}

	By ProcedureAddCommentButton = By.xpath("//button[@id='savemfv']");

	public void ClickAddProcedureButton() {

		WebElement ele = eutils.waitForElementPresence(ProcedureAddCommentButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ProcedureCommentsCancelButton = By.xpath("//button//span[contains(text(),'Cancel')]");

	public void ClickCancelButton() {

		WebElement ele = eutils.waitForElementPresence(ProcedureCommentsCancelButton, 15);
		JsUtils.doJsClick(ele);
	}

	/*
	* 
	* 
	* 
	*/
	// ***************** Attachemts section **************

	By AttachemntUploadButton = By.xpath("//mat-icon[@id='reauthAttachementbtn']");

	public void ClickUploadAttchemntbutton() {
		WebElement ele = eutils.waitForElementPresence(AttachemntUploadButton, 15);
		JsUtils.doJsClick(ele);

	}

	By AttachemntUploadFile = By.xpath("//span[text()='Upload File']/parent::div/following::div//input[@type='file']");

	public void UploadFileToAttachemnt(String path) {

		WebElement ele = eutils.waitForElementPresence(AttachemntUploadFile, 15);
		eutils.uploadfiles(ele, path);

	}

	By AttachemntNameFeild = By.xpath("//input[@id='inputtext']");

	public void EnterAttachmentName(String Attachemntname) {

		WebElement ele = eutils.waitForElementPresence(AttachemntNameFeild, 15);
		eutils.DoSendkeys(ele, Attachemntname);

	}

	By AttachemntSaveButton = By.xpath("//button[@id='saveAttachmentexpbtn']");

	public void ClickSaveAttchemntbutton() {
		WebElement ele = eutils.waitForElementPresence(AttachemntSaveButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickEditAttachemntButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tr[" + i + "]//mat-icon[@id='editUploadFileDialogbtn']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickRemoveAttachemntButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tr[" + i + "]//mat-icon[@id='removeAttachattachmentbtn']"), 15);
		JsUtils.doJsClick(ele);

	}

	By AttachementDesriptionfeild = By
			.xpath("//span[contains(text(),'Attachment Editor')]/parent::div/following::div[1]//textarea");

	public void EnterAttachmentDescription(String Description) {
		WebElement ele = eutils.waitForElementPresence(AttachementDesriptionfeild, 15);
		eutils.DoSendkeys(ele, Description);

	}

	By YesRemoveAttachemntButton = By
			.xpath("//span[contains(text(),'File Removal')]/parent::div/following::div[2]//button/span[text()='Yes']");

	public void ClickYesRemoveAttachemntButton() {
		WebElement ele = eutils.waitForElementPresence(YesRemoveAttachemntButton, 15);
		JsUtils.doJsClick(ele);

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Quantitative Results section **************

	By AddQuantitativrParameterButton = By.xpath("//mat-icon[@id='AddNewRowqr']");

	public void ClickAddQuntutativeParameterButton() {
		WebElement ele = eutils.waitForElementPresence(AddQuantitativrParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SaveQuantitativrParameterButton = By.xpath("//mat-icon[@id='saveResultqr']");

	public void ClickSaveQuntutativeParameterButton() {
		WebElement ele = eutils.waitForElementPresence(SaveQuantitativrParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By EditQuantitativrParameterButton = By.xpath("//mat-icon[@id='editResultqr']");

	public void ClickEditQuntutativeParameterButton() {
		WebElement ele = eutils.waitForElementPresence(EditQuantitativrParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveQuantitativrParameterButton = By.xpath("//mat-icon[@id='removeResultqr']");

	public void ClickRemoveQuntutativeParameterButton() {
		WebElement ele = eutils.waitForElementPresence(RemoveQuantitativrParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void SelectParameterCheckBox(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[1]//input"),
				15);
		JsUtils.DoMouseHoverclick(ele);

	}

	public void EnterParameterCode(int i, String ParameterCode) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[2]//input"),
				15);
		eutils.DoSendkeys(ele, ParameterCode);

	}

	public void EnterParameterName(int i, String ParameterName) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[3]//input"),
				15);
		eutils.DoSendkeys(ele, ParameterName);

	}

	public void SelectInputOrOutPut(int i, String InputOrOutput) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[4]//span"),
				15);
		JsUtils.doJsClick(ele);

		if (InputOrOutput.equalsIgnoreCase("INPUT")) {

			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='INPUT']"), 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='OUTPUT']"), 15);
			JsUtils.doJsClick(ele3);
		}
	}

	public void SelectUserEnterdOrFormula(int i, String UserEnterdOrFormula) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[5]//span"),
				15);
		JsUtils.doJsClick(ele);

		if (UserEnterdOrFormula.equalsIgnoreCase("FORMULA")) {

			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='FORMULA']"),
					15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils
					.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='USER ENTERED']"), 15);
			JsUtils.doJsClick(ele3);
		}
	}

	public void SelectType(int i, String IntegerOrText) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[6]//span"),
				15);
		JsUtils.doJsClick(ele);

		if (IntegerOrText.equalsIgnoreCase("TEXT")) {

			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='TEXT']"), 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils.waitForElementPresence(By.xpath("//li[@role='option']/span[text()='NUMBER']"), 15);
			JsUtils.doJsClick(ele3);
		}
	}

	public void EnterNumaricTextValue(int i, int number) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[7]//input"),
				15);
		eutils.DoSendkeys(ele, String.valueOf(number));

	}

	public void EnterTextValue(int i, String text) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[7]/input"),
				15);
		eutils.DoSendkeys(ele, text);

	}

	public void SelectUOM(int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[8]//span"),
				15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(By.xpath("(//li[@role='option'])[2]"), 15);
		JsUtils.doJsClick(ele2);

	}

	public void EnterParameterRemarks(int i, String Remarks) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//app-quantitative-result//mat-table[@id='experimentResultsTable']//mat-row[" + i
						+ "]//mat-cell[9]/input"),
				15);
		eutils.DoSendkeys(ele, Remarks);

	}

	By YesRemoveParameterButton = By
			.xpath("//span[contains(text(),'Result Remove')]/parent::div/following::div[2]//button/span[text()='Yes']");

	public void ClickYesRemoveParameterButton() {
		WebElement ele = eutils.waitForElementPresence(YesRemoveParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By FurtherActionData = By.xpath("//app-further-actions//mat-table[@id='experimentResultsTable']//mat-row[1]");

	public boolean FurtherActionCreated() {
		WebElement ele = eutils.waitForElementPresence(FurtherActionData, 15);

		return ele.isDisplayed();

	}

	/*
	 * 
	 * 
	 * 
	 */
	// ***************** Disscussion ,Conclusion & Further actions section

	public void EnterDisscussions(String Disscussion) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='discussionRemarkarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Disscussion);
		eutils.doSwitchToDefaultContent();

	}

	public void EnterConclusion(String Conclusion) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='conclusionDataarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Conclusion);
		eutils.doSwitchToDefaultContent();

	}

	By AddFurtherActionsButton = By.xpath("//mat-icon[@id='addFurtherActionbtn']");

	public void ClickAddFurtheracetionButton() {
		WebElement ele = eutils.waitForElementPresence(AddFurtherActionsButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void EnterFurtherActions(String FurtherActions) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='furthuractionsarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, FurtherActions);
		eutils.doSwitchToDefaultContent();

	}

	By SaveFurtherActionsButton = By.xpath("//button[@id='saveObservationfurthuraction']");

	public void ClickSaveFurtherActionButton() {
		WebElement ele = eutils.waitForElementPresence(SaveFurtherActionsButton, 15);
		JsUtils.doJsClick(ele);

	}

	// All buttons

	By SaveExperimentButton = By.xpath("//button[@id='saveExpDialogee']");

	public void ClickSaveExperiemntButton() {

		WebElement ele = eutils.waitForElementPresence(SaveExperimentButton, 15);
		JsUtils.doJsClick(ele);
	}

	public void EnterSaveExperimetnComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='savecommentstextarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By SaveButtonOnExperimentsaveCommentsPopup = By.xpath("//button[@id='saveExperiment']");

	public void ClickSaveExperimentcommentsSaveButton() {

		WebElement ele = eutils.waitForElementPresence(SaveButtonOnExperimentsaveCommentsPopup, 15);
		JsUtils.doJsClick(ele);
	}

	By PreApproveExperimentButton = By.xpath("//button[@id='checkFormulapreApprovalee']");

	public void ClickPreApproveExperimentButton() {

		WebElement ele = eutils.waitForElementPresence(PreApproveExperimentButton, 15);
		JsUtils.doJsClick(ele);

	}

	By preApproveUserDropdown = By.xpath("//p-select[@id='verList']/span[@role='combobox']");
	By PreApProveUsersearchFeild = By.xpath("//input[@role='searchbox']");
	By PreApproveUser = By.xpath("//li[@role='option']");

	public void SelectPreApproveUser(String user) throws Exception {

		WebElement ele = eutils.waitForElementPresence(preApproveUserDropdown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
		WebElement ele2 = eutils.waitForElementPresence(PreApProveUsersearchFeild, 15);
		eutils.DoSendkeys(ele2, user);

		WebElement ele3 = eutils.waitForElementPresence(PreApproveUser, 15);
		JsUtils.doJsClick(ele3);

	}

	public void EnterExperimetnPreApprovalSubmitComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='savecommentsarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By PreApproveConfrimButton = By.xpath("//button[@id='sendFormulaPreApprovalreq']");

	public void ClickPreApproveConfrimButton() {

		WebElement ele = eutils.waitForElementPresence(PreApproveConfrimButton, 15);
		JsUtils.doJsClick(ele);
	}

	By PreApprovalApproveButton = By
			.xpath("//table[@id='dispensingSheetDataTable']/following-sibling::button[@id='approvedispe']");

	public void ClickPreApprovalApproveButton() {

		WebElement ele = eutils.waitForElementPresence(PreApprovalApproveButton, 15);
		JsUtils.doJsClick(ele);
	}

	By PreApprovalReworkButton = By
			.xpath("//table[@id='dispensingSheetDataTable']/following-sibling::button[@id='reworkdisp']");

	public void ClickPreApprovalReworkButton() {

		WebElement ele = eutils.waitForElementPresence(PreApprovalReworkButton, 15);
		JsUtils.doJsClick(ele);
	}

	public void EnterPreApprovalReworkComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='Dispensingdetailsarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By PasswordFeild = By.xpath("//input[@type='password']");

	public void EnterPassword(String Password) {

		WebElement ele = eutils.waitForElementPresence(PasswordFeild, 30);
		eutils.DoSendkeys(ele, Password);

	}

	By PreApprovalConfrimApproveButton = By.xpath("//button[@id='approvePreFormuladisp']");

	public void ClickPreApprovalConfrimApproveButton() {

		WebElement ele = eutils.waitForElementPresence(PreApprovalConfrimApproveButton, 15);
		JsUtils.doJsClick(ele);
	}

	By PreApprovalConfrimReworkButton = By.xpath("//button[@id='reworkPreFormula']");

	public void ClickPreApprovalConfrimReworkButton() {

		WebElement ele = eutils.waitForElementPresence(PreApprovalConfrimReworkButton, 15);
		JsUtils.doJsClick(ele);
	}

	By submitForVerificationButton = By.xpath("//button[@id='validateBeforeVerificationSubmitee']");

	public void ClickSubmitForVerificationButton() {
		WebElement ele = eutils.waitForElementPresence(submitForVerificationButton, 15);
		JsUtils.doJsClick(ele);

	}

	By YesButtonOnAlertPopup = By
			.xpath("//span[text()='Alert']/parent::div/following-sibling::div//span[text()='Yes']");

	public void ClickYesButtonOnAlertPopup() {
		WebElement ele = eutils.waitForElementPresence(YesButtonOnAlertPopup, 15);
		JsUtils.doJsClick(ele);

	}

	public void SelectVerificationUser(String user) {

		WebElement ele = eutils.waitForElementPresence(preApproveUserDropdown, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(PreApProveUsersearchFeild, 15);
		eutils.DoSendkeys(ele2, user);

		WebElement ele3 = eutils.waitForElementPresence(PreApproveUser, 15);
		JsUtils.doJsClick(ele3);

	}

	public void EnterExperimetnSubmitVerificationComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='savecommentsarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By ConfrimSubmitverificationbutton = By.xpath("//button[@id='sendForApproval']");

	public void ClickOnConfrimSubmitVerification() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimSubmitverificationbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	By SuggestImprovementbutton = By.xpath("//button[@id='reworkexpev']");

	public void ClickOnSuggestImprovementbutton() throws Exception {

		WebElement ele3 = eutils.waitForElementPresence(SuggestImprovementbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	public void EnterExperimetnVerificationreworkComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='commentsreject_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By ConfrimSuggestImprovementbutton = By.xpath("//button[@id='suggestImprovementexpev']");

	public void ClickOnConfrimSuggestImprovementbutton() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimSuggestImprovementbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	By VerifyExperimentButton = By.xpath("//button[@id='verifyexpev']");

	public void ClickOnVerifyExperimentButton() {

		WebElement ele3 = eutils.waitForElementPresence(VerifyExperimentButton, 15);
		JsUtils.doJsClick(ele3);

	}

	By ConfrimVerificationbutton = By.xpath("//button[@id='verifyExperimentexpev']");

	public void ClickOnConfrimVerificationbutton() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimVerificationbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	By SubmitForReviewButton = By.xpath("//button[@id='validateBeforeApproveSubmitee']");

	public void ClickOnSubmitForReviewButtonbutton() {

		WebElement ele3 = eutils.waitForElementPresence(SubmitForReviewButton, 15);
		JsUtils.doJsClick(ele3);

	}

	public void SelectReviewerUser(String user) {

		WebElement ele = eutils.waitForElementPresence(preApproveUserDropdown, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(PreApProveUsersearchFeild, 15);
		eutils.DoSendkeys(ele2, user);

		WebElement ele3 = eutils.waitForElementPresence(PreApproveUser, 15);
		JsUtils.doJsClick(ele3);

	}

	public void EnterExperimetnSubmitReviewComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='savecommentsarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By ConfrimSubmitReviewbutton = By.xpath("//button[@id='sendForApproval']");

	public void ClickOnConfrimSubmitReviewbutton() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimSubmitReviewbutton, 15);
		JsUtils.doJsClick(ele3);

	}

	By SubmitForReviewReworkButton = By.xpath("//button[@id='reworkexpev']");

	public void ClickReviewSuggestImprovemnetButton() {

		WebElement ele3 = eutils.waitForElementPresence(SubmitForReviewReworkButton, 15);
		JsUtils.doJsClick(ele3);

	}

	public void EnterExperimetnReviewReworkComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='commentsreject_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By ApproveButton = By.xpath("//button[@id='approveexpev']");

	public void ClickApproveExperimentButton() {

		WebElement ele3 = eutils.waitForElementPresence(ApproveButton, 15);
		JsUtils.doJsClick(ele3);

	}

	By AimAchivedDropdown = By
			.xpath("//strong[contains(text(),'Aim')]/parent::div/following-sibling::div//span[@role='combobox']");
	By AimYesOption = By.xpath("//li/span[text()='Yes']");
	By AimNoOption = By.xpath("//li/span[text()='No']");

	public void SelectAim(String Aim) {

		WebElement ele = eutils.waitForElementPresence(AimAchivedDropdown, 15);
		JsUtils.doJsClick(ele);

		if (Aim.equalsIgnoreCase("Yes")) {
			WebElement ele2 = eutils.waitForElementPresence(AimYesOption, 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele2 = eutils.waitForElementPresence(AimNoOption, 15);
			JsUtils.doJsClick(ele2);
		}

	}

	public void EnterExperimetnApproveComments(String Comments) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='approvecommentsone_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Comments);
		eutils.doSwitchToDefaultContent();

	}

	By ConfrimApproveButton = By.xpath("//button[@id='saveexpev']");

	public void ClickConfrimApproveButton() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimApproveButton, 15);
		JsUtils.doJsClick(ele3);

	}

	public void SaveExperiment(String Comments) throws Exception {

		ClickSaveExperiemntButton();
		Thread.sleep(3000);
		EnterSaveExperimetnComments(Comments);
		ClickSaveExperimentcommentsSaveButton();

	}

	By CloneButton = By.xpath("//button[@id='cloneBtnId']");

	public void ClickCloneButton() {

		WebElement ele3 = eutils.waitForElementPresence(CloneButton, 15);
		JsUtils.doJsClick(ele3);

	}

	By CloneBatchSizeFeild = By.xpath("//strong[text()='Batch Size']/parent::div/following-sibling::div/input");

	public void EnterCloneBatchSize(String BatchSize) {

		WebElement ele3 = eutils.waitForElementPresence(CloneBatchSizeFeild, 15);
		eutils.DoSendkeys(ele3, BatchSize);

	}

	By CloneUOMDropdown = By.xpath("//strong[text()='Batch Size']/parent::div/following-sibling::div//span");

	public void ClickCloneUOMDropdown() {

		WebElement ele3 = eutils.waitForElementPresence(CloneUOMDropdown, 15);
		JsUtils.doJsClick(ele3);

	}

	public void SelectUOM(String UOM) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//li[@aria-label='" + UOM + "']"), 15);
		JsUtils.doJsClick(ele);

	}

	By CloneUnitWeightFeild = By.xpath("//strong[text()='Unit Weight']/parent::div/following-sibling::div/input");

	public void EnterCloneUnitWeigth(String UnitWeight) {

		WebElement ele3 = eutils.waitForElementPresence(CloneUnitWeightFeild, 15);
		eutils.DoSendkeys(ele3, UnitWeight);

	}

	By ConfrimCloneButton = By.xpath("//button[@id='saveCloneId']");

	public void ClickConfrimCloneButton() {

		WebElement ele3 = eutils.waitForElementPresence(ConfrimCloneButton, 15);
		JsUtils.doJsClick(ele3);

	}

}
/*
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
