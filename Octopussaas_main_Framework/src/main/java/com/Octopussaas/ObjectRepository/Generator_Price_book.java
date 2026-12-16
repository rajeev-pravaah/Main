package com.Octopussaas.ObjectRepository;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Generator_Price_book {
	WebDriver driver;

	public Generator_Price_book(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	@FindBy(xpath = "//h6[text()='Generator Management']")
	private WebElement generatorManagementDropdown;
	
	
	public WebElement getGeneratorManagement() {
		return generatorManagementDropdown;
	}
		
		
	@FindBy(xpath = "//h6[text()='Generator Locations']")
	private WebElement generatorLocation;
	
	public WebElement getGeneratorLocation() {
		return generatorLocation;
		
	}
	
	@FindBy(xpath = "//input[@type='text']")
	private WebElement searchBox;
	
	public WebElement getSearchBox() {
		return searchBox;
	}
	
	@FindBy(xpath = "//div[@class='w-40 h-full text-cardTextBlue text-wrap flex items-center']")
	private WebElement firstoptionfromsearchbox;
	
	public WebElement getFirstoptionfromsearchbox() {
		return firstoptionfromsearchbox;
	}
	
	@FindBy(xpath = "//a[text()='Price Book']")
	private WebElement priceBookpage;
	
	public WebElement getPriceBookpage() {
		return priceBookpage;
	}
	
	@FindBy(xpath = "//div[@class='flex items-center border-b']/descendant::button")
	private List<WebElement> menuoptions;
	
	
	public List<WebElement> getMenuoptions() {
		return menuoptions;
	}
	
	@FindBy(xpath = "//button[text()='SOW']")
	private WebElement scopeofworkbtn;
	
	
	public WebElement getScopeofworkBtn() {
		return scopeofworkbtn;
	}
	
	@FindBy(xpath = "//h3[text()='Scope Of Work (SOW)']")
	private WebElement scopeofworkpopup;
	
	public WebElement getScopeofworkpopup() {
		return scopeofworkpopup;
	}
	
	@FindBy(xpath = "//button[text()='SOW']/../descendant::div")
	private WebElement flatmontly;
	
	public WebElement getFlatmontly() {
		return flatmontly;
	}
	
	@FindBy(xpath = "//span[text()='View']/../descendant::button")
	private WebElement viewtoggledbutton;
	
	public WebElement getViewtoggledbutton() {
		return viewtoggledbutton;
	}
	@FindBy(xpath = "//span[text()='Edit']/../descendant::button")
	private WebElement edittoggledbutton;
	
	public WebElement getEdittoggledbutton() {
		return edittoggledbutton;
	}
	
	@FindBy(xpath = "(//button[@aria-label='Close'])[2]")
	private WebElement sowclosepopupbutton;
	
	public WebElement getSowClosePopupbutton() {
		return sowclosepopupbutton;
	
	}
	@FindBy(xpath = "//span[text()='Inactive']/../descendant::button")
	private WebElement inactivetoggledbutton;
	
	public WebElement getInactivetoggledbutton() {
		return inactivetoggledbutton;
	}
	
	@FindBy(xpath = "//p[text()='Selected Template']/../descendant::input")
	private WebElement selectedtemplatedropdown;
	
	public WebElement getSelectedtemplateDropdown() {
		return selectedtemplatedropdown;
	}
	@FindBy(xpath = "//li[@role='option']")
	private List<WebElement> selectedtemplatedropdownoptions;
	
	public List<WebElement> getSelectedtemplateDropdownOptions() {
		return selectedtemplatedropdownoptions;
	}
	@FindBy(xpath = "//div[text()='Template applied successfully!']")
	private WebElement templateappliedsuccessmessage;
	
	public WebElement getTemplateAppliedSuccessMessage() {
		return templateappliedsuccessmessage;
	}
	
	
	@FindBy(xpath = "//div[@class='flex items-center border-b']/descendant::button")
	private WebElement servicecategorybutton;
	
	public WebElement getServiceCategoryButton() {
		return servicecategorybutton;
	}
	
	@FindBy(xpath = "//div[@class='flex flex-wrap gap-2']/descendant::button")
	private List<WebElement> servicecategoryoptions;
	
	public List<WebElement> getServiceCategoryOptions() {
		return servicecategoryoptions;
	}
	
	@FindBy(xpath = "//h3[text()='Bio/Sharps']")
	private WebElement biosharpheader;
	
	public WebElement getBioSharpHeader() {
		return biosharpheader;
	}
	
	@FindBy(xpath = "//h3[@class='text-m font-bold']/../descendant::div")
	private WebElement biosharpoctoinfoicon;
	
	
	public WebElement getBioSharpOctoInfoIcon() {
		return biosharpoctoinfoicon;
	}
	
	@FindBy(xpath = "//h3[@class='text-m font-bold']/../descendant::p")
	private WebElement numberofcontainerbesideservices;
	
	public WebElement getNumberOfContainerBesideServices() {
		return numberofcontainerbesideservices;
	}
	
	@FindBy(xpath = "//button[text()='Non-RCRA Pharmaceutical']")
	private WebElement nonrcrapharmaceuticalbutton;
	
	public WebElement getNonRCRAPharmaceuticalButton() {
		return nonrcrapharmaceuticalbutton;
	}
	
	@FindBy(xpath = "//p[@class='text-sm text-gray-500']")
	private WebElement containerscount;
	
	public WebElement getContainersCount() {
		return containerscount;
	}
	
	@FindBy(xpath = "//div[@class='flex min-w-0 items-start gap-2']")
	private List<WebElement> containerslist;
	
	public List<WebElement> getContainerslist() {
		return containerslist;
	}
	
	@FindBy(xpath = "//button[text()='RCRA Pharmaceutical']")
	private WebElement rcrapharmaceuticalbutton;
	
	
	public WebElement getRCRAPharmaceuticalButton() {
		return rcrapharmaceuticalbutton;
	}
	
	@FindBy(xpath = "//button[text()='Chemotherapy']")
	private WebElement chemotherapybutton;
	
	public WebElement getChemotherapyButton() {
		return chemotherapybutton;
	}
	
	@FindBy(xpath = "//button[text()='Paper Shredding']")
	private WebElement papershreddingbutton;
	
	public WebElement getPaperShreddingButton() {
		return papershreddingbutton;
	}
	
	@FindBy(xpath = "//button[text()='APHIS Waste']")
	private WebElement aphiswastebutton;
	
	public WebElement getAPHISWasteButton() {
		return aphiswastebutton;
	}
	
	@FindBy(xpath = "//button[text()='Product Destruction']")
	private WebElement productdestructionbutton;
	
	public WebElement getProductDestructionButton() {
		return productdestructionbutton;
	}
	
	@FindBy(xpath = "//button[text()='Universal Waste']")
	private WebElement universalwastebutton;
	
	public WebElement getUniversalWasteButton() {
		return universalwastebutton;
	}
	
	@FindBy(xpath = "//button[text()='Pathology']")
	private WebElement pathologybutton;
	
	public WebElement getPathologyButton() {
		return pathologybutton;
	}
	
	@FindBy(xpath = "//button[text()='Cannabis Waste']")
	private WebElement cannabiswastebutton;
	
	public WebElement getCannabisWasteButton() {
		return cannabiswastebutton;
	}
	
	@FindBy(xpath = "//div[@class='w-[3rem] flex-none overflow-hidden px-1 leading-tight']")
	private List<WebElement> servicecontainerscount;
	
	public List<WebElement> getServiceContainersCount() {
		return servicecontainerscount;
	}
	
	
	@FindBy(xpath = "//div[@class='w-[3rem] flex-none overflow-hidden px-1 leading-tight']")
	private WebElement copyfrommastercolumn;
	
	public WebElement getCopyFromMasterColumn() {
		return copyfrommastercolumn;
	}
	
	
	@FindBy(xpath = "//div[@class='flex w-[3rem] flex-none items-start justify-center pt-1']/descendant::button")
	private List<WebElement> copyfrommasterbuttons;
	
	public List<WebElement> getCopyFromMasterButtons() {
		return copyfrommasterbuttons;
	}
	
	@FindBy(xpath = "//p[text()='Selected Template']/../descendant::input")
	private WebElement selectedtemplatefield;
	
	public WebElement getSelectedTemplateField() {
		return selectedtemplatefield;
	}
	
	@FindBy(xpath = "//span[@class='line-clamp-3']")
	private WebElement suggestedtemplate;
	
	public WebElement getSuggestedTemplate() {
		return suggestedtemplate;
	}
	
	
	@FindBy(xpath = "//div[@class='w-[12rem] flex-none overflow-hidden pr-1 leading-tight']")
	private WebElement masteritemnamecolumn;
	
	public WebElement getMasterItemNameColumn() {
		return masteritemnamecolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class, 'w-[12rem]')]//div[contains(@class, 'font-semibold') and contains(@class, 'text-slate-800')]")
	private List<WebElement> masteritemnameslists;
	
	public List<WebElement> getMasterItemNamesLists() {
		return masteritemnameslists;
	}
	
	@FindBy(xpath = "//input[@type='number']")
	private WebElement  servicepriceinputfield;
	
	public WebElement getServicePriceInputField() {
		return servicepriceinputfield;
	}
	
	@FindBy(xpath = "//span[@class='mt-0.5 inline-flex h-3.5 w-3.5 flex-none rounded-full border border-amber-400 bg-amber-300']")
	private WebElement  yellowdotbesidemasteritemname;
	
	public WebElement getYellowDotBesideMasterItemName() {
		return yellowdotbesidemasteritemname;
	}
	
	@FindBy(xpath = "//span[text()='Copy All From Template']")
	private WebElement  copyallfromtemplatebutton;
	
	
	public WebElement getCopyAllFromTemplateButton() {
		return copyallfromtemplatebutton;
	}
	
	@FindBy(xpath = "//li[@role='option']")
	private List<WebElement>  optionsfromselectedtempdropdown;
	
	
	public List<WebElement> getOptionsFromSelectedTempDropdown() {
		return optionsfromselectedtempdropdown;
	}
	
	@FindBy(xpath = "//span[@class='mt-0.5 inline-flex h-3.5 w-3.5 flex-none rounded-full border border-emerald-600 bg-emerald-500']")
	private WebElement  greendotbesidemasteritemname;
	
	public WebElement getGreenDotBesideMasterItemName() {
		return greendotbesidemasteritemname;
	}
	
	@FindBy(xpath = "//button[text()='Yes, Copy All']")
	private WebElement  yescopyallbutton;
	
	public WebElement getYesCopyAllButton() {
		return yescopyallbutton;
	}
	
	@FindBy(xpath = "//span[text()='Include']/..")
	private WebElement  includeflatmonthlycoulmn;
	
	
	public WebElement getIncludeFlatMonthlyColumn() {
		return includeflatmonthlycoulmn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[5]//div[@role='checkbox']")
	private List<WebElement>  includeflatmonthlycheckboxes;
	
	
	public List<WebElement> getIncludeFlatMonthlyCheckboxes() {
		return includeflatmonthlycheckboxes;
	}
	
	@FindBy(xpath = "//button[text()='Flat Monthly']")
	private WebElement  flatmonthlybutton;
	
	public WebElement getFlatMonthlyButton() {
		return flatmonthlybutton;
	}
	
	@FindBy(xpath = "//input[@type='number']")
	private WebElement  flatmonthlyinputfield;
	
	public WebElement getFlatMonthlyInputField() {
		return flatmonthlyinputfield;
	}
	
	@FindBy(xpath = "//button[text()='Change To Flat Monthly Billing']")
	private WebElement  changetoflatmonthlybillingbutton;
	
	public WebElement getChangeToFlatMonthlyBillingButton() {
		return changetoflatmonthlybillingbutton;
	}
	
	
	@FindBy(xpath = "//button[text()='Yes Change Billing Type']")
	private WebElement  yeschangebillingtypebuttonfromconfirmationpopup;
	
	public WebElement getYesChangeBillingTypeButtonFromConfirmationPopup() {
		return yeschangebillingtypebuttonfromconfirmationpopup;
	}
	
	@FindBy(xpath = "//button[text()='Services']")
	private WebElement  servicesbutton;
	
	public WebElement getServicesButton() {
		return servicesbutton;
	}
	
	
	@FindBy(xpath = "//button[text()='Remove From Flat Monthly Charge']")
	private WebElement  removefromflatmonthlychargebutton;
	
	public WebElement getRemoveFromFlatMonthlyChargeButton() {
		return removefromflatmonthlychargebutton;
	}
	
	@FindBy(xpath = "//button[text()='Confirm']")
	private WebElement  confirmbutton;
	
	public WebElement getConfirmButton() {
		return confirmbutton;
	}
	
	
	@FindBy(xpath = "//div[@role='checkbox']")
	private WebElement flatmonthlycheckbox;
	
	public WebElement getFlatMonthlyCheckbox() {
		return flatmonthlycheckbox;
	}
	
	@FindBy(xpath = "//div[text()='Flat Monthly Charge must be greater than 0 to include this container.']")
	private WebElement flatmonthlyerror;
	
	public WebElement getFlatMonthlyError() {
		return flatmonthlyerror;
	}
	
	@FindBy(xpath = "//div[@class='w-20 flex-none overflow-hidden pr-1 leading-tight']")
	private WebElement servicepriceheader;
	
	
	
	public WebElement getServicePriceHeader() {
		return servicepriceheader;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[6]//input")
	private List<WebElement> servicepriceinputfields;
	
	public List<WebElement> getServicePriceInputFields() {
		return servicepriceinputfields;
	}
	
	@FindBy(xpath = "//span[text()='Allotment']")
	private WebElement allotmentuptocolumn;
	
	public WebElement getAllotmentUptoColumn() {
		return allotmentuptocolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[7]//input")
	private List<WebElement> allotmentuptoinputfields;
	
	public List<WebElement> getAllotmentUptoInputFields() {
		return allotmentuptoinputfields;
	}
	
	@FindBy(xpath = "//div[@class='w-20 flex-none overflow-hidden pr-1 leading-tight']/descendant::span[text()='Additional']")
	private WebElement additionalcontainerratecolumn;
	
	public WebElement getAdditionalContainerRateColumn() {
		return additionalcontainerratecolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[8]//input")
	private List<WebElement> additionalcontainerrateinputfields;
	
	public List<WebElement> getAdditionalContainerRateInputFields() {
		return additionalcontainerrateinputfields;
	}
	
	@FindBy(xpath = "//h3[text()='Universal Waste']")
	private WebElement universalwastetext;
	
	public WebElement getUniversalWasteText() {
		return universalwastetext;
	}
	
	@FindBy(xpath = "//div[@class='w-32 flex-none overflow-hidden pr-1 leading-tight']/descendant::span")
	private WebElement allotmentfrequencycolumn;
	
	public WebElement getAllotmentFrequencyColumn() {
		return allotmentfrequencycolumn;
	}
	
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[9]/descendant::button")
	private List<WebElement> allotmentfrequency;
	
	public List<WebElement> getAllotmentFrequency() {
		return allotmentfrequency;
	}
	
	@FindBy(xpath = "//span[text()='Used']/..")
	private WebElement usedcolumn;
	
	public WebElement getUsedColumn() {
		return usedcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[10]//input")
	private List<WebElement> usedallotmentsinputfields;
	
	public List<WebElement> getUsedAllotmentsInputFields() {
		return usedallotmentsinputfields;
	}
	
	@FindBy(xpath = "//span[text()='Remaining']/..")
	private WebElement remainingallotmentcolumn;
	
	public WebElement getRemainingAllotmentColumn() {
		return remainingallotmentcolumn;
	} 
	
	@FindBy(xpath = "//span[text()='Charge']")
	private WebElement chargeperpoundcolumn;
	
	public WebElement getChargePerPoundColumn() {
		return chargeperpoundcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[12]")
	private List<WebElement> chargeperpoundcheckboxes;
	
	public List<WebElement> getChargePerPoundCheckboxes() {
		return chargeperpoundcheckboxes;
	}
	
	@FindBy(xpath = "(//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[12]/descendant::div)[2]")
	private WebElement chargeperpoundfirstcheckbox;
	
	public WebElement getChargePerPoundFirstCheckbox() {
		return chargeperpoundfirstcheckbox;
	}
	
	@FindBy(xpath = "//span[text()='Price Per Pound /']")
	private WebElement priceperpoundcolumn;
	
	public WebElement getPricePerPoundColumn() {
		return priceperpoundcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[13]//input")
	private List<WebElement> priceperpoundinputfields;
	
	public List<WebElement> getPricePerPoundInputFields() {
		return priceperpoundinputfields;
	}
	
	@FindBy(xpath = "//span[text()='Weight']")
	private WebElement weightlimitcolumn;
	
	public WebElement getWeightLimitColumn() {
		return weightlimitcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[14]//input")
	private List<WebElement> weightlimitinputfields;
	
	public List<WebElement> getWeightLimitInputFields() {
		return weightlimitinputfields;
	}
	
	@FindBy(xpath = "//span[text()='Deducted']")
	private WebElement tareweightdeductedcolumn;
	
	public WebElement getTareWeightDeductedColumn() {
		return tareweightdeductedcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[19]/descendant::div[@role='checkbox']")
	private List<WebElement> tareweightdeductedcheckboxes;
	
	public List<WebElement> getTareWeightDeductedCheckboxes() {
		return tareweightdeductedcheckboxes;
	}
	
	@FindBy(xpath = "(//span[text()='Tare'])[2]")
	private WebElement tareweightcolumn;
	
	public WebElement getTareWeightColumn() {
		return tareweightcolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[20]//input")
	private List<WebElement> tareweightinputfields;
	
	public List<WebElement> getTareWeightInputFields() {
		return tareweightinputfields;
	}
	
	@FindBy(xpath = "//div[text()='Taxable']")
	private WebElement taxablecolumn;
	
	public WebElement getTaxableColumn() {
		return taxablecolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[21]/descendant::div[@role='checkbox']")
	private List<WebElement> taxablecheckboxes;
	
	public List<WebElement> getTaxableCheckboxes() {
		return taxablecheckboxes;
	}
	
	@FindBy(xpath = "//span[text()='Allow $0']")
	private WebElement allowzerodollarchargercolumn;
	
	public WebElement getAllowZeroDollarChargeColumn() {
		return allowzerodollarchargercolumn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[22]/descendant::div[@role='checkbox']")
	private List<WebElement> allowzerodollarchargecheckboxes;
	
	public List<WebElement> getAllowZeroDollarChargeCheckboxes() {
		return allowzerodollarchargecheckboxes;
	}
	
	@FindBy(xpath = "//button[text()='Products']")

	private WebElement productsbutton;
	
	public WebElement getProductsmenu() {
		return productsbutton;
	}
	
	@FindBy(xpath = "//div[@class='flex flex-wrap gap-2']/descendant::button")
	private List<WebElement> productcontaineroptions;
	
	public List<WebElement> getProductContainerOptions() {
		return productcontaineroptions;
	}
	
	
	@FindBy(xpath = "//div[@class='min-w-0 pt-0.5']")
	private List<WebElement> productitmes;
	
	public List<WebElement> getProductItems() {
		return productitmes;
	}
	
	@FindBy(xpath = "//h3[text()='Sharps']/../descendant::p")
	private WebElement sharpsheader;
	
	public WebElement getSharpsHeader() {
		return sharpsheader;
	}
	
	
	@FindBy(xpath = "//div[@class='flex w-[3rem] flex-none items-start justify-center pt-1']/descendant::button")
	private List<WebElement> copybuttofromallrows;
	
	public List<WebElement> getCopyButtonFromAllRows() {
		return copybuttofromallrows;
	}
	
	
	
	@FindBy(xpath = "//span[text()='Copy From']")
	private WebElement copyfrommastercolumnfromproductsmenu;
	
	public WebElement getCopyFromMasterColumnFromProductsMenu() {
		return copyfrommastercolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Master Item']")
	private WebElement masteritemnamecolumnfromproductsmenu;
	
	public WebElement getMasterItemNameColumnFromProductsMenu() {
		return masteritemnamecolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Master Item Name']")
	private WebElement masteritemnamecolumnfromsproductmenu;
	
	public WebElement getMasterItemNameColumnFromSProductsMenu() {
		return masteritemnamecolumnfromsproductmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex min-w-0 items-start gap-2']")
	private List<WebElement> productitemslist;
	
	public List<WebElement> getProductItemsList() {
		return productitemslist;
	}
	
	@FindBy(xpath = "//div[text()='Sale Price']")
	private WebElement salepricecolumnfromproductsmenu;
	
	public WebElement getSalePriceColumnFromProductsMenu() {
		return salepricecolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[3]//input")
	private List<WebElement> salepriceinputfieldsfromproductsmenu;
	
	public List<WebElement> getSalePriceInputFieldsFromProductsMenu() {
		return salepriceinputfieldsfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Up To /']")
	private WebElement allotmentuptocolumnfromproductsmenu;
	
	public WebElement getAllotmentUptoColumnFromProductsMenu() {
		return allotmentuptocolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[4]//input")

	private List<WebElement> allotmentuptoinputfieldsfromproductsmenu;
	
	public List<WebElement> getAllotmentUptoInputFieldsFromProductsMenu() {
		return allotmentuptoinputfieldsfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Additional']")
	private WebElement additionalcontainerratecolumnfromproductsmenu;
	
	public WebElement getAdditionalContainerRateColumnFromProductsMenu() {
		return additionalcontainerratecolumnfromproductsmenu;
	}
	
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[5]//input")
	private List<WebElement> additionalcontainerrateinputfieldsfromproductsmenu;
	
	public List<WebElement> getAdditionalContainerRateInputFieldsFromProductsMenu() {
		return additionalcontainerrateinputfieldsfromproductsmenu;
	}
	
	@FindBy(xpath = "(//span[text()='Allotment'])[2]")
	private WebElement allotmentfrequencycolumnfromproductsmenu;
	
	public WebElement getAllotmentFrequencyColumnFromProductsMenu() {
		return allotmentfrequencycolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[6]//button")
	private List<WebElement> allotmentfrequencydropdownsfromeachrowfromproductsmenu;
	
	public List<WebElement> getAllotmentFrequencyDropdownsFromEachRowFromProductsMenu() {
		return allotmentfrequencydropdownsfromeachrowfromproductsmenu;
	}
	
	@FindBy(xpath = "//li[@role='option']")
	private List<WebElement> allotmentfrequencydropdownoptionsfromproductsmenu;
	
	public List<WebElement> getAllotmentFrequencyDropdownOptionsFromProductsMenu() {
		return allotmentfrequencydropdownoptionsfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Used']")
	private WebElement usedAllotmentcolumnfromproductsmenu;
	
	public WebElement getUsedAllotmentColumnFromProductsMenu() {
		return usedAllotmentcolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[7]//input")
	private List<WebElement> usedallotmentsinputfieldsfromproductsmenu;
	
	public List<WebElement> getUsedAllotmentsInputFieldsFromProductsMenu() {
		return usedallotmentsinputfieldsfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Remaining']")
	private WebElement remainingallotmentcolumnfromproductsmenu;
	
	public WebElement getRemainingAllotmentColumnFromProductsMenu() {
		return remainingallotmentcolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[8]//input")
	private List<WebElement> remainingallotmentinputfieldsfromproductsmenu;
	
	public List<WebElement> getRemainingAllotmentInputFieldsFromProductsMenu() {
		return remainingallotmentinputfieldsfromproductsmenu;
	}
	
	
	@FindBy(xpath = "//div[text()='Taxable']")
	private WebElement taxablecolumnfromproductsmenu;
	
	public WebElement getTaxableColumnFromProductsMenu() {
		return taxablecolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[9]//div[@role='checkbox']")
	private List<WebElement> taxablecheckboxesfromproductsmenu;
	
	public List<WebElement> getTaxableCheckboxesFromProductsMenu() {
		return taxablecheckboxesfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Allow $0']")
	private WebElement allowzerodollarchargercolumnfromproductsmenu;
	
	public WebElement getAllowZeroDollarChargeColumnFromProductsMenu() {
		return allowzerodollarchargercolumnfromproductsmenu;
	}
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[10]//div[@role='checkbox']")
	private List<WebElement> allowzerodollarchargecheckboxesfromproductsmenu;
	
	public List<WebElement> getAllowZeroDollarChargeCheckboxesFromProductsMenu() {
		return allowzerodollarchargecheckboxesfromproductsmenu;
	}
	
	@FindBy(xpath =" //div[text()='SKU']")
	private WebElement skucolumnfromproductsmenu;
	
	public WebElement getSKUColumnFromProductsMenu() {
		return skucolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[11]//span")
	private List<WebElement> skuvaluesfromproductsmenu;
	
	public List<WebElement> getSKUValuesFromProductsMenu() {
		return skuvaluesfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[text()='Cost']")
	private WebElement costcolumnfromproductsmenu;
	
	public WebElement getCostColumnFromProductsMenu() {
		return costcolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[12]//span")
	private List<WebElement> costvaluesfromproductsmenu;
	
	public List<WebElement> getCostValuesFromProductsMenu() {
		return costvaluesfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[text()='On Hand']")
	private WebElement onhandcolumnfromproductsmenu;
	
	public WebElement getOnHandColumnFromProductsMenu() {
		return onhandcolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[13]//span")
	private List<WebElement> onhandvaluesfromproductsmenu;
	
	public List<WebElement> getOnHandValuesFromProductsMenu() {
		return onhandvaluesfromproductsmenu;
	}
	
	@FindBy(xpath = "//span[text()='Low Stock']")
	private WebElement lowstockalertcolumnfromproductsmenu;
	
	public WebElement getLowStockAlertColumnFromProductsMenu() {
		return lowstockalertcolumnfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[contains(@class,'group') and contains(@class,'items-stretch')]/div[14]//span")
	private List<WebElement> lowstockalertvaluesfromproductsmenu;
	
	public List<WebElement> getLowStockAlertValuesFromProductsMenu() {
		return lowstockalertvaluesfromproductsmenu;
	}
	
	@FindBy(xpath = "//button[text()='Biohazard']")
	private WebElement biohazardbuttonfromproductsmenu;
	
	public WebElement getBiohazardButtonFromProductsMenu() {
		return biohazardbuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex min-w-0 items-start gap-2']")
	private List<WebElement> biohazarditemslist;
	
	public List<WebElement> getBiohazardItemsList() {
		return biohazarditemslist;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> biohazardColmunsfromproductsmenu;

	public List<WebElement> getBiohazardColmunsFromProductsMenu() {
		return biohazardColmunsfromproductsmenu;
	}
	
	@FindBy(xpath = "//button[text()='Sharps']")
	private WebElement sharpsbuttonfromproductsmenu;
	
	public WebElement getSharpsButtonFromProductsMenu() {
		return sharpsbuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> sharpsColmunsfromproductsmenu;
	
	public List<WebElement> getSharpsColmunsFromProductsMenu() {
		return sharpsColmunsfromproductsmenu;
	}
	
	@FindBy(xpath = "//button[text()='Non-RCRA Pharmaceutical']")
	private WebElement nonrcrapharmaceuticalbuttonfromproductsmenu;
	
	public WebElement getNonRCRAPharmaceuticalButtonFromProductsMenu() {
		return nonrcrapharmaceuticalbuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex min-w-0 items-start gap-2']")
	private List<WebElement> itemslist;
	
	public List<WebElement> getItemsList() {
		return itemslist;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> NonRCRAcolmunsfromproductsmenu;
	
	public List<WebElement> getNonRCRAColmunsFromProductsMenu() {
		return NonRCRAcolmunsfromproductsmenu;
	}
	
	@FindBy(xpath = "//button[text()='RCRA Pharmaceutical']")
	private WebElement rcrapharmaceuticalbuttonfromproductsmenu;
	
	public WebElement getRCRAPharmaceuticalButtonFromProductsMenu() {
		return rcrapharmaceuticalbuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> RCRAcolmunsfromproductsmenu;
	
	public List<WebElement> getRCRAColmunsFromProductsMenu() {
		return RCRAcolmunsfromproductsmenu;
	}
	
	
	@FindBy(xpath = "//button[text()='Chemotherapy']")
	private WebElement chemotherapybuttonfromproductsmenu;
	
	public WebElement getChemotherapyButtonFromProductsMenu() {
		return chemotherapybuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> chemotherapycolmunsfromproductsmenu;
	
	public List<WebElement> getChemotherapyColmunsFromProductsMenu() {
		return chemotherapycolmunsfromproductsmenu;
	}
	
	@FindBy(xpath = "//button[text()='Paper Shredding']")
	private WebElement papershreddingbuttonfromproductsmenu;
	
	public WebElement getPaperShreddingButtonFromProductsMenu() {
		return papershreddingbuttonfromproductsmenu;
	}
	
	@FindBy(xpath = "//div[@class='flex w-full items-start gap-2 text-xs font-semibold text-gray-700']/descendant::div")
	private List<WebElement> papershreddingcolmunsfromproductsmenu;
	
	public List<WebElement> getPaperShreddingColmunsFromProductsMenu() {
		return papershreddingcolmunsfromproductsmenu;
	}
	
	
	@FindBy(xpath = "//h3[text()='Settings']")
	private WebElement setting;
	
	public WebElement getSettings() {
		return setting;
	}
	
	@FindBy(xpath = "//a[text()='Transporter Settings']")
	private WebElement transportersettingmenu;
	
	public WebElement getTransporterSettingMenu() {
		return transportersettingmenu;
	}
	
	@FindBy(xpath = "//h1[text()='State Transit IDs']")
	private WebElement statetransitidheader;
	
	public WebElement getStateTransitIDHeader() {
		return statetransitidheader;
	}
	
	@FindBy(xpath = "//h2[text()='Services Offered']")
	private WebElement servicesofferedheader;
	
	public WebElement getServicesOfferedHeader() {
		return servicesofferedheader;
	}
	
	
	@FindBy(xpath = "//div[@class='flex items-center mb-2 ']/descendant::div")
	private List<WebElement> servicesofferedlist;
	
	public List<WebElement> getServicesOfferedList() {
		return servicesofferedlist;
	}
	
	@FindBy(xpath = "//span[@class='ml-2 text-cardTextGray ']")
	private List<WebElement> servicesofferednamelist;
	
	public List<WebElement> getServicesOfferedNameList() {
		return servicesofferednamelist;
	}
	
	@FindBy(xpath = "(//button[text()='Confirm'])[2]")
	private WebElement confirmbuttonfromconfirmationpopup;
	
	public WebElement getConfirmButtonFromConfirmationPopup() {
		return confirmbuttonfromconfirmationpopup;
	}
	
	@FindBy(xpath = "//button[text()='Custom Items']")
	private WebElement customitemsbutton;
	
	public WebElement getCustomItemsButton() {
		return customitemsbutton;
	}
	
	
	@FindBy(xpath = "(//input[@type='text'])[3]")
	private WebElement customitemdescriptionfield;

	public WebElement getCustomItemDescriptionField() {
		return customitemdescriptionfield;
	}
	
	@FindBy(xpath = "//div[text()='Custom item data saved successfully!']")
	private WebElement customitemdatasavedmessage;
	
	public WebElement getCustomItemDataSavedMessage() {
		return customitemdatasavedmessage;
	}
	
	@FindBy(xpath = "//div[@class=\"flex w-full items-start gap-1 text-xs font-semibold text-gray-700\"]/descendant::div")
	private List<WebElement> customitemcolumns;
	
	public List<WebElement> getCustomItemColumns() {
		return customitemcolumns;
	}
	
	@FindBy(xpath = "//h3[text()='Flat Monthly Charge Settings']")
	private WebElement flatmonthlychargesettingsheader;
	
	public WebElement getFlatMonthlyChargeSettingsHeader() {
		return flatmonthlychargesettingsheader;
	}
	
	@FindBy(xpath = "//input[@placeholder='Enter flat monthly charge amount']")
	private WebElement flatmonthlyvaluefield;
	
	public WebElement getFlatMonthlyValueField() {
		return flatmonthlyvaluefield;
	}
	
	@FindBy(xpath = "//p[text()='This amount will be charged as a flat monthly fee for this price book.']")
	private WebElement flatmonthlysmallnotification;

	public WebElement getFlatMonthlySmallNotification() {
		return flatmonthlysmallnotification;
	}
	
	@FindBy(xpath = "//button[text()='Change To Flat Monthly Billing']")
	private WebElement changeToflatmonthlybillingbuttonfromflatmonthlychargesettings;
	
	public WebElement getChangeToFlatMonthlyBillingButtonFromFlatMonthlyChargeSettings() {
		return changeToflatmonthlybillingbuttonfromflatmonthlychargesettings;
	}
	
	@FindBy(xpath = "//button[text()='Yes Change Billing Type']")
	private WebElement yeschangebillingtyppebutton;
	
	public WebElement getYesChangeBillingTypeButton() {
		return yeschangebillingtyppebutton;
	}
	
	
	@FindBy(xpath = "//button[text()='Remove From Flat Monthly Charge']")
	private WebElement removefromflatmonthlychargebuttonfromflatmonthlychargesettings;
	
	public WebElement getRemoveFromFlatMonthlyChargeButtonFromFlatMonthlyChargeSettings() {
		return removefromflatmonthlychargebuttonfromflatmonthlychargesettings;
	}
	
	@FindBy(xpath = "//button[text()='Confirm']")
	private WebElement confirmbuttonafterremovingfromflatmonthlycharge;
	
	public WebElement getConfirmButtonAfterRemovingFromFlatMonthlyCharge() {
		return confirmbuttonafterremovingfromflatmonthlycharge;
	}
	
	@FindBy(xpath = "//button[text()='Generator Fees']")
	private WebElement generatorfeesbutton;
	
	public WebElement getGeneratorFeesButton() {
		return generatorfeesbutton;
	}
	
	@FindBy(xpath = "//h3[text()='Generator Fees']")
	private WebElement generatorfeesheader;
	
	public WebElement getGeneratorFeesHeader() {
		return generatorfeesheader;
	}
	
	@FindBy(xpath = "//p[text()='Review and manage generator-specific fee overrides from the billing fee settings panel.']")
	private WebElement generatorfeesdescription;
	
	public WebElement getGeneratorFeesDescription() {
		return generatorfeesdescription;
	}
	
	@FindBy(xpath = "//h6[@class='font-medium py-2 text-lg border-b border-[#CCCCCC]']")
	private WebElement generatorfeessubheader;
	
	public WebElement getGeneratorFeesSubHeader() {
		return generatorfeessubheader;
	}
	
	@FindBy(xpath = "//button[text()='Yes Change Billing Type']")
	private WebElement yeschangebillingtypebuttob;
	
	public WebElement getYeschangeBillingTypeButton() {
		return yeschangebillingtypebuttob;
	}
	
	@FindBy(xpath = "//h3[text()='Late Fees']")
	private WebElement latefeesubmenu;
	
	public WebElement getLateFeeSubMenu() {
		return latefeesubmenu;
	}
	
	@FindBy(xpath = "//span[@class='ml-2 text-sm']")
	private List<WebElement> latefeeradiobuttonnames;
	
	public List<WebElement> getLateFeeRadioButtonNames() {
		return latefeeradiobuttonnames;
	}
	
	
	@FindBy(xpath = "//span[@class=\"ml-2 text-sm\"]/../div")
	private List<WebElement> latefeeradiobuttons;
	
	public List<WebElement> getLateFeeRadioButtons() {
		return latefeeradiobuttons;
	}
	
	@FindBy(xpath = "//div[@class='p-4 bg-gray-50 rounded-md border border-gray-200']")
	private WebElement latefeesettingsdescription;
	
	public WebElement getLateFeeSettingsDescription() {
		return latefeesettingsdescription;
	}
	
	@FindBy(xpath = "//a[text()='Fee Settings']")
	private WebElement feesettingsmenu;
	
	public WebElement getFeeSettingsMenu() {
		return feesettingsmenu;
	}
	
	@FindBy(xpath = "//h2[text()='Late Fees']/../descendant::button")
	private WebElement latefeesettingstogglebtn;
	
	public WebElement getLateFeeSettingsToggleBtn() {
		return latefeesettingstogglebtn;
	}
	
	@FindBy(id ="confirm-btn")
	private WebElement confirmbuttonfromlatefeesettingspopup;

	public WebElement getConfirmButtonFromLateFeeSettingsPopup() {
		return confirmbuttonfromlatefeesettingspopup;
	}
	
	@FindBy(xpath = "//div[@class='flex items-center mb-2']")
	private List<WebElement> latefeesdefaultettingslist;
	
	public List<WebElement> getLateFeesDefaultSettingsList() {
		return latefeesdefaultettingslist;
	}
	
	@FindBy(xpath = "//div[@class='space-y-2']/descendant::span")
	private List<WebElement> latefeescutmtypesettingslist;
	
	public List<WebElement> getLateFeesCutmTypeSettingsList() {
		return latefeescutmtypesettingslist;
	}
	
	@FindBy(xpath = "//span[normalize-space()='Flat fee' or normalize-space()='Percentage of remaining balance']/parent::div/div")
	private List<WebElement> latefeescustomtypesradiobuttons;
	
	public List<WebElement> getLateFeesCustomTypesRadioButtons() {
		return latefeescustomtypesradiobuttons;
	}
	
	@FindBy(xpath = "//button[text()='Payment Processing Fees']")
	private WebElement paymentprocessingfeesbutton;
	
	public WebElement getPaymentProcessingFeesButton() {
		return paymentprocessingfeesbutton;
	}
	
	@FindBy(xpath = "//h3[text()='Payment Processing Fees']")
	private WebElement paymentprocessingfeesheader;
	
	public WebElement getPaymentProcessingFeesHeader() {
		return paymentprocessingfeesheader;
	}
	
	@FindBy(xpath ="//div[@class='flex items-center gap-6']")
	private WebElement paymentprocessingfeessettingslist;
	
	public WebElement getPaymentProcessingFeesSettingsList() {
		return paymentprocessingfeessettingslist;
	}
	
	@FindBy(xpath = "//h2[text()='Payment Processing Fees']/../button")
	private WebElement paymentprocessingfeessettingstogglebtn;
	
	public WebElement getPaymentProcessingFeesSettingsToggleBtn() {
		return paymentprocessingfeessettingstogglebtn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'cursor-pointer')]/div[contains(@class,'rounded-full')]")
	private List<WebElement> paymentprocessingfeessettingsradiobtns;
	
	public List<WebElement> getPaymentProcessingFeesSettingsRadioBtns() {
		return paymentprocessingfeessettingsradiobtns;
	}
	
	
	@FindBy(xpath = "//div[@class='p-4 bg-gray-50 rounded-md border border-gray-200']")
	private WebElement paymentprocessingfeesdescription;
	
	public WebElement getPaymentProcessingFeesDescription() {
		return paymentprocessingfeesdescription;
	}
	
	@FindBy(xpath = "//span[@class='text-sm text-gray-600 w-32']/..")
	private List<WebElement> paymentprocessingfeesdefaultsettingsdetails;
	
	public List<WebElement> getPaymentProcessingFeesDefaultSettingsDetails() {
		return paymentprocessingfeesdefaultsettingsdetails;
	}
	
	@FindBy(xpath = "//span[normalize-space()='Flat processing fee' or normalize-space()='Percentage of payment balance']/../div")
	private List<WebElement> applycreditcardpaymentprocessingfeesradiobuttons;
	
	public List<WebElement> getApplyCreditCardPaymentProcessingFeesRadioButtons() {
		return applycreditcardpaymentprocessingfeesradiobuttons;
	}
	
	@FindBy(xpath = "(//input[@type='number'])[2]")
	private WebElement amountfield;
	
	public WebElement getAmountField() {
		return amountfield;
	}
	
	@FindBy(xpath = "//span[normalize-space()='Flat ACH processing fee' or normalize-space()='Percentage of ACH payment balance']/../div")
	private List<WebElement> applyachpaymentprocessingfeesradiobuttons;
	
	public List<WebElement> getApplyACHpaymentProcessingFeesRadioButtons() {
		return applyachpaymentprocessingfeesradiobuttons;
	}
	
	@FindBy(xpath = "//button[text()='Fuel Fees']")
	private WebElement fuelfeesbutton;
	
	public WebElement getFuelFeesButton() {
		return fuelfeesbutton;
	}
	
	@FindBy(xpath = "//h3[text()='Fuel Fees']")
	private WebElement fuelfeesheader;
	
	public WebElement getFuelFeesHeader() {
		return fuelfeesheader;
	}
	
	@FindBy(xpath = "//h2[text()='Fuel Fees']")
	private WebElement fuelfeessubheaderfromfeesettings;
	
	public WebElement getFuelFeesSubHeaderFromFeeSettings() {
		return fuelfeessubheaderfromfeesettings;
	}
	
	@FindBy(xpath = "//h2[text()='Fuel Fees']/../button")
	private WebElement fuelfeessettingstogglebtn;
	
	public WebElement getFuelFeesSettingsToggleBtn() {
		return fuelfeessettingstogglebtn;
	}
	
	@FindBy(xpath = "//span[text()='Percentage fuel fee']/../div")
	private WebElement percentagefuelfeesradiobuttonfromsettings;
	
	public WebElement getPercentageFuelFeesRadioButtonFromSettings() {
		return percentagefuelfeesradiobuttonfromsettings;
	}
	
	@FindBy(xpath = "//span[text()='Percentage:']/../descendant::input")
	private WebElement percentagefuelfeesinputfieldfromsettings;
	
	public WebElement getPercentageFuelFeesInputFieldFromSettings() {
		return percentagefuelfeesinputfieldfromsettings;
	}
	
	
	@FindBy(xpath = "//div[contains(@class,'cursor-pointer')]/div[contains(@class,'rounded-full')]")
	private List<WebElement> fuelfeessettingsradiobuttons;
	
	public List<WebElement> getFuelFeesSettingsRadioButtons() {
		return fuelfeessettingsradiobuttons;
	}
	
	@FindBy(xpath = "//div[@class='p-4 bg-gray-50 rounded-md border border-gray-200']")
	private WebElement fuelfeesdescriptionfromsettings;
	
	public WebElement getFuelFeesDescriptionFromSettings() {
		return fuelfeesdescriptionfromsettings;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void clearInputField(WebElement field) {
		field.click();
		try {
		field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		field.sendKeys(Keys.DELETE);
		}catch(StaleElementReferenceException e) {
			System.out.println("StaleElementReferenceException occurred while clearing the field: " + e.getMessage());
		}

		String currentValue = field.getAttribute("value");
		if (currentValue != null && !currentValue.trim().isEmpty()) {
			((JavascriptExecutor) driver).executeScript(
				"arguments[0].value='';"
				+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
				+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
				field
			);
		}
	}
	
	

}
