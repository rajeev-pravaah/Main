package com.Octopussaas.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubcontractorSerivce_Request {
	
	 WebDriver driver;


	public SubcontractorSerivce_Request(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//h6[contains (text(),'OCTO Connect')]")
	private WebElement octoConnect;
	@FindBy (xpath = "//h6[contains (text(),'Subcontractor Service Request')]")
	private WebElement subcontractorService;
	@FindBy (xpath = "//h1[contains (text(),'Incoming SSR')]")
	private WebElement incomingSSR;
	@FindBy (xpath = "(//h6[@class='text-nowrap text-sm font-normal text-cardTextGray '])[1]")
	private WebElement requestFilter;
	@FindBy (xpath = "//span[text()='Transporter']/../../..")
	private WebElement transporterDrp;
	@FindBy (xpath = "//span[contains (text(),'Maisie Medical Waste Solutions (T-3)')]")
	private WebElement medicalWaste;
	@FindBy (xpath = "//span[contains (text(),'SD med waste (T-7)')]")
	private WebElement sdWaste;
	@FindBy (xpath = "//span[contains (text(),'Migration Test 1st Display Name (T-20)')]")
	private WebElement migrationDisplay;
	@FindBy (xpath = "//input[@placeholder='Search options...']")
	private WebElement searchOption;
	@FindBy (xpath = "(//span[text()='Pending']/../..)[1]")
	private WebElement statusDrp;
	@FindBy (xpath = "//span[contains (text(),'Pending')]/../input/..")
	private WebElement pendingStatus;
	@FindBy (xpath = "//span[contains (text(),'Accepted')]/../input/..")
	private WebElement acceptedStatus;
	@FindBy (xpath = "//span[contains (text(),'Declined')]/../input/..")
	private WebElement declinedStatus;
	@FindBy (xpath = "//span[contains (text(),'Canceled')]/../input/..")
	private WebElement canceledStatus;
	@FindBy (xpath = "//span[contains (text(),'Termination Requested')]/../input/..")
	private WebElement terminationStatus;
	@FindBy (xpath = "//span[contains (text(),'Terminated')]/../input/..")
	private WebElement terminatedStatus;
	@FindBy (xpath = "(//button[@class='px-2 text-primary text-nowrap hover:text-blue-900 text-sm'])[1]")
	private WebElement incominfFilter;
	@FindBy (xpath = "//div[contains (text(),'Transporter Name')]")
	private WebElement transportername;
	@FindBy (xpath = "(//div[contains (text(),'OCTO Number')])[1]")
	private WebElement octoNumber;
	@FindBy (xpath = "//span[contains (text(),'G-103-5647')]")
	private WebElement goctoNumber;
	@FindBy (xpath = "(//div[contains (text(),'Generator Name')])[1]")
	private WebElement generatorName;
	@FindBy (xpath = "(//div[contains (text(),'Service Address')])[1]")
	private WebElement serivceAddress;
	@FindBy (xpath = "(//div[contains (text(),'Service Type')])[1]")
	private WebElement serivceType;
	@FindBy (xpath = "(//div[contains (text(),'Service Frequency')])[1]")
	private WebElement serviceFrequency;
	@FindBy (xpath = "(//div[contains (text(),'Scope Of Work (SOW)')])[1]")
	private WebElement scopeofwork;
	@FindBy (xpath = "(//div[contains (text(),'Date/Time')])[1]")
	private WebElement dateTime;
	@FindBy (xpath = "(//div[contains (text(),'Status')])[1]")
	private WebElement status;
	@FindBy (xpath = "(//div[contains (text(),'Action')])[1]")
	private WebElement active;
	@FindBy (xpath = "//button[contains (text(),'Decline')]")
	private WebElement decline;
	@FindBy (xpath = "//button[contains (text(),'Accept')]")
	private WebElement accept;
	@FindBy (xpath = "(//div[@class='flex justify-between items-center']/..)[1]")
	private WebElement transporterPopup;
	@FindBy (xpath = "(//button[contains (text(),'Keep Request')])[1]")
	private WebElement keeprequestButton;
	@FindBy (xpath = "//h1[contains (text(),'Outgoing SSR')]")
	private WebElement outgoingSSR;
	@FindBy (xpath = "(//h6[@class='text-nowrap text-sm font-normal text-cardTextGray '])[2]")
	private WebElement request;
	@FindBy (xpath = "//span[contains(text(),'Subcontractor')]/ancestor::button")
	private WebElement subcontractor;
	@FindBy (xpath = "(//div[@data-testid='multiselect-dropdown'])[4]")
	private WebElement outgoingStatusDrp;
	@FindBy (xpath = "(//button[@class='px-2 text-primary text-nowrap hover:text-blue-900 text-sm'])[2]")
	private WebElement outgoingFilter;
	@FindBy (xpath = "//div[contains (text(),'Subcontractor Name')]")
	private WebElement subcontractorName;
	@FindBy (xpath = "(//div[contains (text(),'OCTO Number')])[2]")
	private WebElement outgoingOctonumber;
	@FindBy (xpath = "(//div[contains (text(),'Generator Name')])[2]")
	private WebElement outgoingGeneratorname;
	@FindBy (xpath = "(//div[contains (text(),'Service Address')])[2]")
	private WebElement outgoingServiceAddress;
	@FindBy (xpath = "(//div[contains (text(),'Service Type')])[2]")
	private WebElement outgoingServiceType;
	@FindBy (xpath = "(//div[contains (text(),'Service Frequency')])[2]")
	private WebElement outgoingServiceFrequency;
	@FindBy (xpath = "(//div[contains (text(),'Scope Of Work (SOW)')])[2]")
	private WebElement outgoingScopeofwork;
	@FindBy (xpath = "(//div[contains (text(),'Date/Time')])[2]")
	private WebElement outgoingDateandTime;
	@FindBy (xpath = "(//div[contains (text(),'Status')])[2]")
	private WebElement outgoingStatus;
	
	

	public WebElement getOutgoingStatus() {
		return outgoingStatus;
	}

	public WebElement getOutgoingDateandTime() {
		return outgoingDateandTime;
	}

	public WebElement getOutgoingScopeofwork() {
		return outgoingScopeofwork;
	}

	public WebElement getOutgoingServiceFrequency() {
		return outgoingServiceFrequency;
	}

	public WebElement getOutgoingServiceType() {
		return outgoingServiceType;
	}

	public WebElement getOutgoingServiceAddress() {
		return outgoingServiceAddress;
	}

	public WebElement getOutgoingGeneratorname() {
		return outgoingGeneratorname;
	}

	public WebElement getOutgoingOctonumber() {
		return outgoingOctonumber;
	}

	public WebElement getSubcontractorName() {
		return subcontractorName;
	}

	public WebElement getOutgoingFilter() {
		return outgoingFilter;
	}

	public WebElement getOutgoingStatusDrp() {
		return outgoingStatusDrp;
	}

	public WebElement getSubcontractor() {
		return subcontractor;
	}

	public WebElement getRequest() {
		return request;
	}

	public WebElement getOutgoingSSR() {
		return outgoingSSR;
	}

	public WebElement getKeeprequestButton() {
		return keeprequestButton;
	}

	public WebElement getTransporterPopup() {
		return transporterPopup;
	}

	public WebElement getAccept() {
		return accept;
	}

	public WebElement getDecline() {
		return decline;
	}

	public WebElement getActive() {
		return active;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getDateTime() {
		return dateTime;
	}

	public WebElement getScopeofwork() {
		return scopeofwork;
	}

	public WebElement getServiceFrequency() {
		return serviceFrequency;
	}

	public WebElement getSerivceType() {
		return serivceType;
	}

	public WebElement getSerivceAddress() {
		return serivceAddress;
	}

	public WebElement getGeneratorName() {
		return generatorName;
	}

	public WebElement getGoctoNumber() {
		return goctoNumber;
	}

	public WebElement getOctoNumber() {
		return octoNumber;
	}

	public WebElement getTransportername() {
		return transportername;
	}

	public WebElement getIncominfFilter() {
		return incominfFilter;
	}

	public WebElement getTerminatedStatus() {
		return terminatedStatus;
	}

	public WebElement getTerminationStatus() {
		return terminationStatus;
	}

	public WebElement getCanceledStatus() {
		return canceledStatus;
	}

	public WebElement getDeclinedStatus() {
		return declinedStatus;
	}

	public WebElement getAcceptedStatus() {
		return acceptedStatus;
	}

	public WebElement getPendingStatus() {
		return pendingStatus;
	}

	public WebElement getStatusDrp() {
		return statusDrp;
	}

	public WebElement getSearchOption() {
		return searchOption;
	}

	public WebElement getMigrationDisplay() {
		return migrationDisplay;
	}

	public WebElement getSdWaste() {
		return sdWaste;
	}

	public WebElement getMedicalWaste() {
		return medicalWaste;
	}

	public WebElement getTransporterDrp() {
		return transporterDrp;
	}

	public WebElement getRequestFilter() {
		return requestFilter;
	}

	public WebElement getIncomingSSR() {
		return incomingSSR;
	}

	public WebElement getSubcontractorService() {
		return subcontractorService;
	}

	public WebElement getOctoConnect() {
		return octoConnect;
	}

}
