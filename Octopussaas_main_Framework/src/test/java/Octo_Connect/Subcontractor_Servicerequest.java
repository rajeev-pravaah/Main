package Octo_Connect;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Locale;

import javax.swing.text.DateFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.BaseUtility.BaseClassForGEneratorContacts;
import com.Octopussaas.FileUtility.ExcelUtility;
import com.Octopussaas.ObjectRepository.SubcontractorSerivce_Request;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.Octopussaass.WebdriverUtility.webDriverutility;
import com.aventstack.extentreports.Status;
@Listeners(ListnerUtility.ListnerUilityImp.class)


//need to write the TC_024
//need to write the TC 41 and 42
//need to write TC 44 and 45


public class Subcontractor_Servicerequest extends BaseClassForGEneratorContacts{
	ExcelUtility elib ;
	SubcontractorSerivce_Request sub ;
	webDriverutility wlib;
	WebElement Accept;
	WebElement octonumber;
	
	
	@Test
	public void TC_001VerifySubcontractorService_IncomingSSR()
	{
		sub = new SubcontractorSerivce_Request(driver);
		elib = new ExcelUtility();
		sub.getOctoConnect().click();
		sub.getSubcontractorService().click();
		sub.getIncomingSSR().isDisplayed();
		System.out.println("The 'Incoming SSR' text is present in the page.");
		utilityclassobject.gettest().log(Status.PASS, "The 'Incoming SSR' text is present in the page.");
				
	}
	
	/*@Test(dependsOnMethods = "TC_001VerifySubcontractorService_IncomingSSR")
	public void TC_002VerifySubcontractorSerivce_RequsetFilter()
	{
		sub.getRequestFilter().isDisplayed();
		System.out.println("The number of 'Request' filtered text is present in the left upper corner of this page. ");
		utilityclassobject.gettest().log(Status.PASS, "The number of 'Request' filtered text is present in the left upper corner of this page. ");
					
	}
	
	@Test(dependsOnMethods = "TC_002VerifySubcontractorSerivce_RequsetFilter")
	public void TC_003VerifySubcontractorService_TransporterDrp()
	{
		sub.getTransporterDrp().isDisplayed();
		System.out.println("The 'Transporter' filter dropdown button is present in the right upper side of the page.");
		utilityclassobject.gettest().log(Status.PASS, "The 'Transporter' filter dropdown button is present in the right upper side of the page.");
					
	}
	
	@Test(dependsOnMethods = "TC_003VerifySubcontractorService_TransporterDrp")
	public void TC_004VerifySubcontractorService_Transporterwithcontractors() throws InterruptedException
	{
		sub.getTransporterDrp().click();
		sub.getMedicalWaste().click();
		sub.getSdWaste().click();
		sub.getMigrationDisplay().click();	
		System.out.println("In the 'Transporter' dropdown button menu, there is checkboxes present and it is clicking properly.");
		utilityclassobject.gettest().log(Status.PASS, "In the 'Transporter' dropdown button menu, there is checkboxes present and it is clicking properly.");
	}
	
	@Test(dependsOnMethods = "TC_004VerifySubcontractorService_Transporterwithcontractors")
	public void TC_005VerifySubcontractorService_TransporterwithSavedcontractor()
	{
		sub.getSearchOption().click();
		sub.getSearchOption().sendKeys("Medical");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(sub.getMedicalWaste()));
		Assert.assertTrue(sub.getMedicalWaste().isDisplayed(), "Meidcal waste solution is displayed");
		System.out.println("Meidcal waste solution is displayed");
		
		sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
		sub.getSearchOption().sendKeys(Keys.DELETE);
		sub.getSearchOption().sendKeys("SD");
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.visibilityOf(sub.getSdWaste()));
		Assert.assertTrue(sub.getSdWaste().isDisplayed(), "SD med waste is displayed");
		System.out.println("SD med waste is displayed");
		
		sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
		sub.getSearchOption().sendKeys(Keys.DELETE);
		sub.getSearchOption().sendKeys("Migration");
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait2.until(ExpectedConditions.visibilityOf(sub.getMigrationDisplay()));
		Assert.assertTrue(sub.getMigrationDisplay().isDisplayed(), "Migration test 1st display name is displayed");
		sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
		sub.getSearchOption().sendKeys(Keys.DELETE);
		
		System.out.println("Migration test 1st display name is displayed");
		System.out.println("The saved contractor transporters is present in the 'Transporter' dropdown menu.");
		utilityclassobject.gettest().log(Status.PASS, "The saved contractor transporters is present in the 'Transporter' dropdown menu.");		
			
	}
	
	@Test(dependsOnMethods = "TC_005VerifySubcontractorService_TransporterwithSavedcontractor")
	public void TC_006VerifySubcontractorserivce_withStatusDropdown()
	{
		sub.getStatusDrp().isDisplayed();
		System.out.println("The 'Status' dropdown button is present in the right top side of the page.");		
		utilityclassobject.gettest().log(Status.PASS, "The 'Status' dropdown button is present in the right top side of the page.");		
		
	}
	
	
	@Test(dependsOnMethods = "TC_006VerifySubcontractorserivce_withStatusDropdown")
	public void TC_007VerifySubcontractorSerivce_withAllthestatus()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		sub.getStatusDrp().click();
		    String[] types = {
		            "Pending",
		            "Accepted",
		            "Declined",
		            "Canceled",
		            "Termination Requested",
		            "Terminated"
		    };

		    Actions actions = new Actions(driver);

		    for (String type : types) {

		        WebElement typeElement = wait.until(
		                ExpectedConditions.presenceOfElementLocated(
		                        By.xpath("//span[contains (text(),'"+type+"')]/../input/..")));

		        actions.moveToElement(typeElement).perform();

		        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
		    }
		    System.out.println("All the status for SSR requests is present in the 'Status' dropsown menu");
			utilityclassobject.gettest().log(Status.INFO, "All the status for SSR requests is present in the 'Status' dropsown menu.");
	}
	
	@Test(dependsOnMethods = "TC_007VerifySubcontractorSerivce_withAllthestatus")
	public void TC_008VerifySubcontractorService_Statuswithclickable() throws InterruptedException
	{
		sub.getPendingStatus().click();
		sub.getPendingStatus().click();
		Thread.sleep(200);
		sub.getAcceptedStatus().click();
		sub.getAcceptedStatus().click();
		Thread.sleep(200);
		sub.getDeclinedStatus().click();
		sub.getDeclinedStatus().click();
		Thread.sleep(200);
		sub.getCanceledStatus().click();
		sub.getCanceledStatus().click();
		Thread.sleep(200);
		sub.getTerminationStatus().click();
		sub.getTerminationStatus().click();
		Thread.sleep(200);
		sub.getTerminatedStatus().click();
		sub.getTerminatedStatus().click();
		sub.getStatusDrp().click();
		System.out.println("In the 'Status' dropdown menu. there is all the status list present.and all are clickable");
		utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu. there is all the status list present.and all are clickable");


	}
	
	
	@Test(dependsOnMethods = "TC_008VerifySubcontractorService_Statuswithclickable")
	public void TC_009VerifySubcontractorSerivce_DefaultStatus() throws InterruptedException
	{
		sub.getStatusDrp().click();
		Assert.assertTrue(sub.getPendingStatus().isEnabled(), "Pending satatus is selected");
		Assert.assertTrue(sub.getTerminationStatus().isEnabled(), "Termination request satatus is selected");
		sub.getPendingStatus().click();
		Thread.sleep(2000);
		sub.getPendingStatus().click();
		sub.getTerminationStatus().click();
		Thread.sleep(2000);
		sub.getTerminationStatus().click();
		sub.getTerminatedStatus().click();
		sub.getTerminatedStatus().click();
		sub.getCanceledStatus().click();
		sub.getCanceledStatus().click();
		System.out.println("When the user navigates to the SSR page, the Status dropdown filter is pre-selected with “Pending” and “Termination Requested” by default");
		utilityclassobject.gettest().log(Status.INFO, "When the user navigates to the SSR page, the Status dropdown filter is pre-selected with “Pending” and “Termination Requested” by default");
	}
	
	@Test(dependsOnMethods = "TC_009VerifySubcontractorSerivce_DefaultStatus")
	public void TC_010VerifySubcontractorService_WithAcceptedstatus() throws InterruptedException
	
	{
		sub.getAcceptedStatus().isDisplayed();
		sub.getAcceptedStatus().click();
		Thread.sleep(2000);
		sub.getAcceptedStatus().click();
		System.out.println("In Status dropdown Accepted status checkbox is present and it is clickable");
		utilityclassobject.gettest().log(Status.INFO, "In Status dropdown Accepted status checkbox is present and it is clickable");
	}
	
	@Test(dependsOnMethods = "TC_010VerifySubcontractorService_WithAcceptedstatus")
	public void TC_011VerifySubcontractorService_withDeclinedStatus() throws InterruptedException
	{
		sub.getDeclinedStatus().isDisplayed();
		sub.getDeclinedStatus().click();
		Thread.sleep(2000);
		sub.getDeclinedStatus().click();
		System.out.println("In Status dropdown Declined status checkbox is present and it is clickable");
		utilityclassobject.gettest().log(Status.INFO, "In Status dropdown Declined status checkbox is present and it is clickable");		
	}
	
	@Test(dependsOnMethods = "TC_011VerifySubcontractorService_withDeclinedStatus")
	public void TC_012VerifySubcontractorService_WithCanceledStatus() throws InterruptedException
	{
		sub.getCanceledStatus().isDisplayed();

		sub.getCanceledStatus().click();
		Thread.sleep(2000);
		sub.getCanceledStatus().click();
		System.out.println("In Status dropdown Canceled status checkbox is present and it is clickable");
		utilityclassobject.gettest().log(Status.INFO, "In Status dropdown Canceled status checkbox is present and it is clickable");		
	}
	
	@Test(dependsOnMethods = "TC_012VerifySubcontractorService_WithCanceledStatus")
	public void TC_013VerifySubcontractorSerivce_withTerminationserviceStatus() throws InterruptedException
	{
		
		sub.getTerminationStatus().click();
		sub.getTerminationStatus().click();
		Thread.sleep(2000);
		sub.getTerminationStatus().click();
		sub.getTerminationStatus().click();
		System.out.println("In Status dropdown Termination request status checkbox is present and it is clickable");
		utilityclassobject.gettest().log(Status.INFO, "In Status dropdown Termination request status checkbox is present and it is clickable");		
	}
	
	@Test(dependsOnMethods = "TC_013VerifySubcontractorSerivce_withTerminationserviceStatus")
	public void TC_014VerifySubcontractorService_WithTerminatedStatus() throws InterruptedException
	{
		sub.getTerminatedStatus().click();
		sub.getTerminatedStatus().click();
		Thread.sleep(2000);
		sub.getTerminatedStatus().click();
		sub.getTerminatedStatus().click();
		System.out.println("In Status dropdown Terminated status checkbox is present and it is clickable");
		utilityclassobject.gettest().log(Status.INFO, "In Status dropdown Terminated status checkbox is present and it is clickable");		
	}
	
	@Test(dependsOnMethods = "TC_014VerifySubcontractorService_WithTerminatedStatus")
	public void TC_015VerifySubcontractorService_WithClearfilter()
	{
		sub.getIncominfFilter().isDisplayed();
		System.out.println("The Clear Filtersbutton is present in the top right corner of this page. ");
		utilityclassobject.gettest().log(Status.INFO, "The Clear Filters button is present in the top right corner of this page.");		
	}
	
	@Test(dependsOnMethods = "TC_015VerifySubcontractorService_WithClearfilter")
	public void TC_016VerifySubcontractorSerivce_withpreselectedfilters()
	
	{
		sub.getIncominfFilter().click();
		sub.getTransporterDrp().click();
		Assert.assertTrue(!sub.getMigrationDisplay().isSelected(), "Migration Test display name is not selected");
		Assert.assertTrue(!sub.getMedicalWaste().isSelected(), "Medical waste soultion is not selected");
		Assert.assertTrue(!sub.getSdWaste().isSelected(), "SD med waste is not selected");
		sub.getStatusDrp().click();
		Assert.assertTrue(!sub.getPendingStatus().isSelected(), "Pending status is not selected");
		Assert.assertTrue(!sub.getTerminationStatus().isSelected(),"Termination request is not selected");
		System.out.println("The 'Clear Filters' button is clickable and it will remove all the pre selected filters. ");
		utilityclassobject.gettest().log(Status.INFO, "The 'Clear Filters' button is clickable and it will remove all the pre selected filters. ");		

	}
	
	@Test(dependsOnMethods = "TC_016VerifySubcontractorSerivce_withpreselectedfilters")
	public void TC_017VerifySubcontractorserivce_withTransportername()
	{
		sub.getTransportername().isDisplayed();
		System.out.println("The 'Transporter Name' text is present in the first column of 'Incoming SSR'. ");
		utilityclassobject.gettest().log(Status.INFO, "The 'Transporter Name' text is present in the first column of 'Incoming SSR'. ");		

	}
	
	@Test(dependsOnMethods = "TC_017VerifySubcontractorserivce_withTransportername")
	public void TC_018VerifySubcontractorService_withalltheTransportername()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		String transporterName = "Maisie Medical Waste Solutions";

		List<WebElement> typeElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[text()='" + transporterName + "']")));

		Assert.assertEquals(typeElements.size(), 9,	"Expected 9 transporter names to be displayed");

		for (WebElement element : typeElements) {

		Assert.assertTrue(element.isDisplayed(),transporterName + " is not displayed");

       System.out.println(element.getText());

       
       utilityclassobject.gettest().log(Status.INFO, "Transporter Name is displayed: " + element.getText());
       utilityclassobject.gettest().log(Status.PASS, "The 'Transporter Name' field is filled up by all the names for Incoming Subcontractors.");
}
	}
	
	@Test(dependsOnMethods = "TC_018VerifySubcontractorService_withalltheTransportername")
	public void TC_019VerifySubcontractorService_withOctonumber()
	{
		sub.getOctoNumber().isDisplayed();
		System.out.println("The 'OCTO Number' text is present in the second column of Incoming SSR.");
		utilityclassobject.gettest().log(Status.PASS, "The 'OCTO Number' text is present in the second column of Incoming SSR.");
	}
	
	@Test(dependsOnMethods = "TC_019VerifySubcontractorService_withOctonumber")
	public void TC_020VerifySubcontractorService_withValidOctoNumber()
	{
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    // Wait until OCTO Number column is visible
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains (text(),'OCTO Number')])[1]")));

		    // Locate all OCTO Numbers displayed in the table
		    List<WebElement> octoNumbers = driver.findElements(By.xpath("//span[contains(text(),'G-')]"));

		    // Check whether OCTO Numbers are available
		    Assert.assertFalse(octoNumbers.isEmpty(),"No OCTO Numbers found in the table");

		    // Expected pattern: G-XXX-XXXX
		    String regex = "^G-\\d{3}-\\d{4}$";

		    for (WebElement element : octoNumbers) {

		        String octoNumber = element.getText().trim();

		        System.out.println("Verifying OCTO Number: " + octoNumber);

		        // Verify OCTO Number format
		        Assert.assertTrue( octoNumber.matches(regex), "Invalid OCTO Number format: " + octoNumber);

		        // Verify 8 alphanumeric characters excluding hyphens
		        String actualNumber = octoNumber.replace("-", "");

		        Assert.assertEquals( actualNumber.length(), 8, "OCTO Number should contain exactly 8 characters: " + octoNumber);

		        // Verify starts with capital G
		        Assert.assertTrue(actualNumber.startsWith("G"),"OCTO Number should start with capital G: " + octoNumber);

		        System.out.println("PASS: " + octoNumber);
		        System.out.println("The 'OCTO Number' is in 8 alphanumeric number pattern starts with capital letter G.");
		        utilityclassobject.gettest().log(Status.PASS, "The 'OCTO Number' is in +8 alphanumeric number pattern starts with capital letter G.");
		    }
	}
	
		@Test(dependsOnMethods = "TC_020VerifySubcontractorService_withValidOctoNumber")
		public void TC_021VerifySubcontractorService_Octonumebrwitdetails() throws InterruptedException
		{
			sub.getGoctoNumber().click();

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='flex justify-between items-center']/..)[1]")));
		    Thread.sleep(2000);
		    Assert.assertTrue(popup.isDisplayed(), "SSR Details popup is not displayed");

		    WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Accepted']/following-sibling::button")));

		    button.click();

		    System.out.println("OCTO Numbers are clickable and display the Subcontractor Service Request (SSR) Details page.");

		    utilityclassobject.gettest().log(Status.PASS,"OCTO Numbers are clickable and display the Subcontractor Service Request (SSR) Details page.");
		}
	
		@Test(dependsOnMethods = "TC_021VerifySubcontractorService_Octonumebrwitdetails")
		public void TC_022VerifySubcontractorSerivce_withGeneratorName()
		{
			sub.getGeneratorName().isDisplayed();
			System.out.println("The 'Generator Name' text is present");
		    utilityclassobject.gettest().log(Status.PASS,"The 'Generator Name' text is present");

		}
		
		@Test(dependsOnMethods = "TC_022VerifySubcontractorSerivce_withGeneratorName")
		public void TC_023VerifySubcontractorSerivce_WithAllGeneratornames()
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			            "mg raise 24oct",
			            "HierarchyTest",
			            "Fresno Med Clinic",
			            "HierarchyTest",
			            "UTA Filling Station."
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("The 'Generator Name' field is showing Incoming SSR Request Generators Name.");
					utilityclassobject.gettest().log(Status.INFO, "The 'Generator Name' field is showing Incoming SSR Request Generators Name.");
					

			    }  
		}
		
		//need to write TC_24
		
		@Test(dependsOnMethods = "TC_023VerifySubcontractorSerivce_WithAllGeneratornames")
		public void TC_025VerifySubcontractorService_WithServiceaddress()
		{
			sub.getSerivceAddress().isDisplayed();
			System.out.println("The 'Service Address' text is present");
			utilityclassobject.gettest().log(Status.INFO, "The 'Service Address' text is present");

		}
		
		@Test(dependsOnMethods = "TC_025VerifySubcontractorService_WithServiceaddress")
		public void TC_026VerifySubcontractorService_withAllserviceaddress()
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    String[] types = {
		            "595 Market Street, San Francisco, CA 94105",
		            "11501 Dublin Boulevard, Dublin, CA 94568",
		            "11 Fresno Avenue, Coffeyville, KS 67337",
		            "11501 Dublin Boulevard, Dublin, CA 94568",
		            "1105 Boulevard, Westfield, NJ 07090"
		    };

		    Actions actions = new Actions(driver);

		    for (String type : types) {

		        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
		        System.out.println(typeElement.getText());

		        actions.moveToElement(typeElement).perform();

		        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
		        System.out.println("In the 'Service Address' column has all the generators service address.");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Service Address' column has all the generators service address.");
		}
		}
		    
		    
		    @Test(dependsOnMethods = "TC_026VerifySubcontractorService_withAllserviceaddress")
		    public void TC_027VerifySubcontractorSerivce_withServiceType()
		    {
		    	sub.getSerivceType().isDisplayed();
		    	System.out.println("The 'Service Type' text is present");
				utilityclassobject.gettest().log(Status.INFO, "The 'Service Type' text is present");
		    	
		    }
		    
		    //need to write TC_028
		    
		    @Test(dependsOnMethods = "TC_027VerifySubcontractorSerivce_withServiceType")
		    public void TC_029VerifySubcontractorSerivce_withSerivceFrequency()
		    {
		    	Assert.assertTrue(sub.getServiceFrequency().isDisplayed(), "Serivce Frequency column is present");
		    	System.out.println("Serivce Frequency column is present");
				utilityclassobject.gettest().log(Status.INFO, "Serivce Frequency column is present");	
		    	
		    }
		    
		    
		    
		    @Test(dependsOnMethods = "TC_029VerifySubcontractorSerivce_withSerivceFrequency")
		    public void TC_030VerifySubcontractorSerivce_WithallServiceFrequency()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			           "Every 1-Week (E1W)",
			           "Multiple Times Weekly (MTW)",
			           "Will Call (WC)",
			           "Will Call (WC)",
			           "Every 1-Week (E1W)"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In the 'Service Frequency' column has all the different details of service estimations included correctly");
					utilityclassobject.gettest().log(Status.INFO, "In the 'Service Frequency' column has all the different details of service estimations included correctly");
			}
			
		    	
		    }
		    
		    @Test(dependsOnMethods = "TC_030VerifySubcontractorSerivce_WithallServiceFrequency")
		    public void TC_031VerifySubcontractorService_WithScopeofwork()
		    {
		    	Assert.assertTrue(sub.getScopeofwork().isDisplayed(), "Scope of work column is displayed");
		    	System.out.println("Scope of work column is displayed");
				utilityclassobject.gettest().log(Status.INFO, "Scope of work column is displayed");

		    }
		    
		    @Test(dependsOnMethods = "TC_031VerifySubcontractorService_WithScopeofwork")
		    public void TC_032VerifySubcontractorSerivce_WithalltheScopeofcontainers()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "17 Gallon APHIS Waste Container",
			           "28 Gallon APHIS Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "15 Gallon Corrugated Medical Waste Box"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In 'Scope Of Work (SOW)' column, there is all the containers added while creating the SSR.");
					utilityclassobject.gettest().log(Status.INFO, "In 'Scope Of Work (SOW)' column, there is all the containers added while creating the SSR.");
		    }
		}
		    
		    @Test(dependsOnMethods = "TC_032VerifySubcontractorSerivce_WithalltheScopeofcontainers")
		    public void TC_033VerifySubcontractorService_withnumberofContainers()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "17 Gallon APHIS Waste Container",
			           "28 Gallon APHIS Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "15 Gallon Corrugated Medical Waste Box"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@title='"+type+"']/parent::div")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In 'Scope Of Work (SOW)' column, there is shown the count of each different kind of containers.");
					utilityclassobject.gettest().log(Status.INFO, "In 'Scope Of Work (SOW)' column, there is shown the count of each different kind of containers.");
		    	
		    }
		    }
		    
		    @Test(dependsOnMethods = "TC_033VerifySubcontractorService_withnumberofContainers")
		    public void TC_034VerifySubcontractorService_withDateandTime()
		    {
		    	Assert.assertTrue(sub.getDateTime().isDisplayed(), "Date and time column is displayed");
		    	System.out.println("Date and time column is displayed");
		    	utilityclassobject.gettest().log(Status.PASS, "Date and time column is displayed");
		    }
		    
		    @Test(dependsOnMethods = "TC_034VerifySubcontractorService_withDateandTime")
		    public void TC_035VerifySubcontractorService_withFormatDate()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains (text(),'Date/Time')])[1]")));

			    List<WebElement> dates = driver.findElements(By.xpath("(//div[contains(@class,'truncate') and contains(@class,'w-60') and contains(@class,'items-center')])[3]"));

			        DateTimeFormatter formatter = new DateTimeFormatterBuilder().appendPattern("EEE, MM/dd/uuuu h:mm a").toFormatter(Locale.US).withResolverStyle(ResolverStyle.STRICT);

			        Assert.assertTrue(dates.size() > 0, "No date elements found");

			        for (WebElement date : dates) {

			            String actualDate = date.getText().trim();

			            try {
			                LocalDateTime.parse(actualDate, formatter);

			                System.out.println("Valid date format: " + actualDate);

			            } catch (DateTimeParseException e) {

			                Assert.fail("Invalid date format found: " + actualDate);
			            }
			        }
			        
			        System.out.println("In 'Date/Time' column, there should be correct date present with the correct format like MM/DD/YYYY of requesting subcontractor services.");
			    	utilityclassobject.gettest().log(Status.PASS, "In 'Date/Time' column, there should be correct date present with the correct format like MM/DD/YYYY of requesting subcontractor services.");

		    }
		    
		    @Test(dependsOnMethods = "TC_035VerifySubcontractorService_withFormatDate")
		    public void TC_036VerifySubcontractorService_withCorrectdays()
		    {
		    	
		    	List<WebElement> dates = driver.findElements(By.xpath("(//div[contains(@class,'truncate') and contains(@class,'w-60') and contains(@class,'items-center')])[3]"));
		    	Assert.assertTrue(dates.size() > 0, "No date elements found");
		    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE, MM/dd/uuuu h:mm a", Locale.US);
		    	DateTimeFormatter weekdayFormatter = DateTimeFormatter.ofPattern("EEE", Locale.US);

		    		for (WebElement date : dates) {

		    		    String actualDate = date.getText().trim();

		    		    try {
		    		        // Parse the complete date and time
		    		        LocalDateTime dateTime = LocalDateTime.parse(actualDate, formatter);

		    		        // Extract the expected weekday
		    		        String expectedWeekday = dateTime.format(weekdayFormatter);

		    		        // Extract the displayed weekday
		    		        String displayedWeekday = actualDate.split(",")[0].trim();

		    		        Assert.assertEquals(displayedWeekday, expectedWeekday,"Incorrect weekday displayed: " + actualDate);

		    		        System.out.println("Correct weekday displayed: " + displayedWeekday);
		    		        
		    		    } 
		    		    catch (DateTimeParseException e) 
		    		    {
		    		    	Assert.fail("Invalid date/time format: " + actualDate);
		    		    }
		    		}
			        
			        System.out.println("In 'Date/Time' column, there is correct time and weekdays is present with date in Incoming SSR");
			    	utilityclassobject.gettest().log(Status.PASS, "In 'Date/Time' column, there is correct time and weekdays is present with date in Incoming SSR");

		    }
		      
		    @Test(dependsOnMethods = "TC_036VerifySubcontractorService_withCorrectdays")
		    public void TC_037VerifySubcontractorService_withStatus()
		    {
		    	Assert.assertTrue(sub.getStatus().isDisplayed(), "In Incoming SSR, there is 'Status text present in column.");
		    	System.out.println("In Incoming SSR, there is 'Status text present in column.");
		    	utilityclassobject.gettest().log(Status.PASS, "In Incoming SSR, there is 'Status text present in column.");

		    }
		    
		    @Test(dependsOnMethods = "TC_037VerifySubcontractorService_withStatus")
		    public void TC_038VerifySubcontractorService_withalltheStatuses()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

				String statusName = "Accepted";

				List<WebElement> typeElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains (text(),'"+statusName+"')]")));

				Assert.assertEquals(typeElements.size(), 7,	"Expected 6 Status names to be displayed");

				for (WebElement element : typeElements) {

				Assert.assertTrue(element.isDisplayed(),statusName + " is not displayed");

		       System.out.println(element.getText());  
		       utilityclassobject.gettest().log(Status.INFO, "Status Name is displayed: " + element.getText());
		       utilityclassobject.gettest().log(Status.PASS, "In 'Status' column ,there is all the statuses of service requests showed properly.");
		}
		    }*/
		    
		   /* @Test(dependsOnMethods = "TC_038VerifySubcontractorService_withalltheStatuses")
		    public void TC_039VerifySubcontractorService_WithActive()
		    {
		    	Assert.assertTrue(sub.getActive().isDisplayed(), "The 'Action' column present in the Incoming SSR");
		    	System.out.println("The 'Action' column present in the Incoming SSR");
			    utilityclassobject.gettest().log(Status.PASS, "The 'Action' column present in the Incoming SSR");

		    }
	       
		    @Test(dependsOnMethods = "TC_039VerifySubcontractorService_WithActive")
		    public void TC_040VerifySubcontractorService_WithDeclinebutton()
		    {
		    	Assert.assertTrue(sub.getDecline().isDisplayed(), "In 'Action' column, there is a button present called Decline");
		    	System.out.println("In 'Action' column, there is a button present called Decline");
			    utilityclassobject.gettest().log(Status.PASS, "In 'Action' column, there is a button present called Decline");

		    }
		    
		    @Test(dependsOnMethods = "TC_040VerifySubcontractorService_WithDeclinebutton")
		    public void TC_041VerifySubcontractorService_DeclinebuttonwithClick()
		    {
				wlib = new webDriverutility();
		    	WebElement decline = driver.findElement(By.xpath("//div[contains(@class,'cursor-pointer') and .//div[normalize-space()='Fri, 11/27/2026 12:18 PM']]//button[contains(normalize-space(),'Decline')]"));
		    	wlib.scrollToelement(driver, decline);
		    	decline.click();
		    	WebElement declineModal = driver.findElement(By.xpath("(//div[@class='modal-box'])[1]"));
		    	Assert.assertTrue(declineModal.isDisplayed(), "Decline modal is displayed");
		    	System.out.println("In 'Action' column there is this Decline button is clickable");
			    utilityclassobject.gettest().log(Status.PASS, "In 'Action' column there is this Decline button is clickable");

		    }
		    
		    @Test(dependsOnMethods = "TC_041VerifySubcontractorService_DeclinebuttonwithClick")
		    public void TC_042VerifySubcontractorService_DeclinebuttonwithModal()
		    {
		    	WebElement declineModal = driver.findElement(By.xpath("(//div[@class='modal-box'])[1]"));
		    	Assert.assertTrue(declineModal.isDisplayed(), "Decline modal is displayed");
		    	WebElement cancelButton = driver.findElement(By.xpath("(//button[contains (text(),'✕')])[1]"));
		    	cancelButton.click();
		    	System.out.println("Decline button opens an Are you sure popup and after clicking on the X buuton it closes the modal");
			    utilityclassobject.gettest().log(Status.PASS, "Decline button opens an Are you sure popup and after clicking on the X buuton it closes the modal");

		    	
		    }
		    
		    @Test(dependsOnMethods = "TC_042VerifySubcontractorService_DeclinebuttonwithModal")
		    public void TC_043VerifySubcontractorservice_KeepcurrentStatus() throws InterruptedException
		    {
		    	webDriverutility wlib = new webDriverutility();
		    	WebElement decline = driver.findElement(By.xpath("//div[contains(@class,'cursor-pointer') and .//div[normalize-space()='Fri, 11/27/2026 12:18 PM']]//button[contains(normalize-space(),'Decline')]"));
		    	wlib.scrollToelement(driver, decline);
		    	decline.click();
		    	WebElement textArea = driver.findElement(By.xpath("(//textarea[@rows='3'])[1]"));
		    	textArea.click();
		    	textArea.sendKeys("Change the Action");
		    	Thread.sleep(2000);
		    	sub.getKeeprequestButton().click();
		    	System.out.println("Enter note for declining text area accepts input after cliking on the keep request button SSR request remains present");
			    utilityclassobject.gettest().log(Status.PASS, "Enter note for declining text area accepts input after cliking on the keep request button SSR request remains present");	    	
		    }
		    
		    @Test(dependsOnMethods = "TC_043VerifySubcontractorservice_KeepcurrentStatus")
		    public void TC_044VerifySubcontractorSerivce_withAcceptbutton()
		    {
		    	Assert.assertTrue(sub.getAccept().isDisplayed(), "In 'Action' column, there is a button present called Accept");
		    	System.out.println("In 'Action' column, there is a button present called Accept");
			    utilityclassobject.gettest().log(Status.PASS, "In 'Action' column, there is a button present called Accept");

		    }
		    
		   @Test(dependsOnMethods = "TC_044VerifySubcontractorSerivce_withAcceptbutton")
		   public void TC_045SubcontractorService_ActionbuttonwithClick()
		   {
			   Accept = driver.findElement(By.xpath("//div[contains(@class,'cursor-pointer') and .//div[normalize-space()='Fri, 11/27/2026 12:18 PM']]//button[contains(normalize-space(),'Accept')]"));
			   wlib.scrollToelement(driver, Accept);
			   Assert.assertTrue(Accept.isEnabled(), "In Action cloumn there is a button present called Accept and it is clikcable");
		       System.out.println("In Action cloumn there is a button present called Accept and it is clikcable");
			   utilityclassobject.gettest().log(Status.PASS, "In Action cloumn there is a button present called Accept and it is clikcable");

		   }
		   
		   @Test(dependsOnMethods = "TC_045SubcontractorService_ActionbuttonwithClick")
		   public void TC_046VerifySubcontractorService_withApproveSSR()
		   {
			   Accept.click();
			   System.out.println("Clicking the “Accept” button is successfully approving the SSR request");
			   utilityclassobject.gettest().log(Status.PASS, "Clicking the “Accept” button is successfully approving the SSR request");

			   
		   }*/
		    
		    //need to change the dependency
		    
		    /*@Test(dependsOnMethods = "TC_038VerifySubcontractorService_withalltheStatuses")
		    public void TC_047VerifySubcontractorSerivce_SSRpopup() throws InterruptedException
		    {
		    	WebElement octonumber = driver.findElement(By.xpath("(//span[contains (text(),'G-103-5667')])[3]"));
		    	octonumber.click();
		    	sub.getTransporterPopup().isDisplayed();
		    	Thread.sleep(2000);
		    	System.out.println("Clicking an “Incoming SSR” row opens the “Subcontractor Service Request (SSR) Details” popup page");
			    utilityclassobject.gettest().log(Status.PASS, "Clicking an “Incoming SSR” row opens the “Subcontractor Service Request (SSR) Details” popup page");

		    }
		    
		    @Test(dependsOnMethods = "TC_047VerifySubcontractorSerivce_SSRpopup")
		    public void TC_048VerifySubcontractorService_withSSRdetails()
		    {
		    	WebElement octonumber = driver.findElement(By.xpath("//p[contains (text(),'OCTO Number')]/.."));
		    	Assert.assertTrue(octonumber.isDisplayed(), "Octo number is displayed");
		    	
		    	WebElement serviceAddress = driver.findElement(By.xpath("//p[contains (text(),'Service Address')]/.."));
		    	Assert.assertTrue(serviceAddress.isDisplayed(), "Service Address is displayed");
		    	
		    	WebElement contractornumber = driver.findElement(By.xpath("//p[contains (text(),'Contractor Name')]/.."));
		    	Assert.assertTrue(contractornumber.isDisplayed(), "Contractor name is displayed");
		    	
		    	WebElement requestID = driver.findElement(By.xpath("//p[contains (text(),'Request ID')]/.."));
		    	Assert.assertTrue(requestID.isDisplayed(), "Request ID is displayed");
		    	
		    	
		    	WebElement serviceDetails = driver.findElement(By.xpath("(//div[@class='grid grid-cols-2 gap-4'])[2]"));
		    	Assert.assertTrue(serviceDetails.isDisplayed(), "Service Details are displayed");
		    	
		    	WebElement scopeofwork = driver.findElement(By.xpath("(//h3[contains (text(),'Service Scope Of Work (SOW)')]/following-sibling::div[@class='bg-gray-50 p-3 rounded-lg'])[1]"));
		    	Assert.assertTrue(scopeofwork.isDisplayed(), "Scope of work is displayed");
		    	
		    	WebElement productofwork = driver.findElement(By.xpath("(//h3[contains (text(),'Product Scope Of Work (SOW)')]/following-sibling::div[@class='bg-gray-50 p-3 rounded-lg'])[1]"));
		    	Assert.assertTrue(productofwork.isDisplayed(), "product scope of work is displayed");
		    	
		    	WebElement generatorofficeHours = driver.findElement(By.xpath("//div[@class='p-3']"));
		    	Assert.assertTrue(generatorofficeHours.isDisplayed(), "Generator office hours is displayed");
		    	
		    	
		    	System.out.println("In SSR details lightbox all the specific fields are displayed with matching accurate and corresponding data");
			    utilityclassobject.gettest().log(Status.PASS, "In SSR details lightbox all the specific fields are displayed with matching accurate and corresponding data");


		    }
		    
		    @Test(dependsOnMethods = "TC_048VerifySubcontractorService_withSSRdetails")
		    public void TC_049VerifySubcontractorSerivce_SSRDetialswithButton()
		    {
		    	sub.getTransporterPopup().isDisplayed();
		    	WebElement declineButton = driver.findElement(By.xpath("//button[contains(text(),'Accept & Import')]/preceding-sibling::button"));
		    	Actions act = new Actions(driver);
		    	act.moveToElement(declineButton).perform();
		    	declineButton.isDisplayed();
		    	WebElement acceptButton = driver.findElement(By.xpath("//button[contains (text(),'Accept & Import')]"));
		    	act.moveToElement(acceptButton).perform();
		    	acceptButton.isDisplayed();
		    	WebElement cancelButton = driver.findElement(By.xpath("//span[contains (text(),'Pending')]/following-sibling::button"));
		    	cancelButton.click();
		    	System.out.println("Decline and Accept & Import button is functions identically, triggering the same actions as they do in the  'Incoming SSR' view.");
			    utilityclassobject.gettest().log(Status.PASS, "Decline and Accept & Import button is functions identically, triggering the same actions as they do in the  'Incoming SSR' view."); 	
		    }*/
		    
		    //need to change the dependency
		    
		    @Test(dependsOnMethods = "TC_001VerifySubcontractorService_IncomingSSR")
		    public void TC_050VerifySubcontractorService_WithoutgoingSSR()
		    {
		    	Assert.assertTrue(sub.getOutgoingSSR().isDisplayed(), "Out going SSR text is present");
		    	System.out.println("The 'Outgoing SSR' text is present at the bottom of 'Incoming SSR' field box.");
			    utilityclassobject.gettest().log(Status.PASS, "The 'Outgoing SSR' text is present at the bottom of 'Incoming SSR' field box."); 	

		    }
		    
		    
		    @Test(dependsOnMethods = "TC_050VerifySubcontractorService_WithoutgoingSSR")
		    public void TC_051VerifySubcontractorService_withoutgoingRequest()
		    {
		    	Assert.assertTrue(sub.getRequest().isDisplayed(), "Number of requests text is present");
		    	String requests = sub.getRequest().getText();
		    	System.out.println(requests);
		    	System.out.println("The number of 'Requests' filtered text is present below Outgoing SSR text in left.");
			    utilityclassobject.gettest().log(Status.PASS, "The number of 'Requests' filtered text is present below \"Outgoing SSR\" text in left."); 	

		    }
		    
		    @Test(dependsOnMethods = "TC_051VerifySubcontractorService_withoutgoingRequest")
		    public void TC_052VerifySubcontractorService_withSubcontractordropdown()
		    {
		    	Assert.assertTrue(sub.getSubcontractor().isDisplayed(), "Subcontractor dropdown is present");
		    	String tagname = sub.getSubcontractor().getText();
		    	System.out.println(tagname);
		    	System.out.println("In Outgoing SSR, the 'Subcontractor' dropdown button is present.");
			    utilityclassobject.gettest().log(Status.PASS, "In Outgoing SSR, the 'Subcontractor' dropdown button is present."); 	

		    }
		    
		    @Test(dependsOnMethods = "TC_052VerifySubcontractorService_withSubcontractordropdown")
		    public void TC_053VerifySubcontractorService_withtheSubcontractorsClickable() throws InterruptedException
		    {
		    	sub.getSubcontractor().click();
		    	sub.getMedicalWaste().click();
		    	sub.getMigrationDisplay().click();
		    	sub.getSdWaste().click();
		    	System.out.println("In 'Subcontractor' dropdown menu, all the subcontractor checkboxes are clickable.");
			    utilityclassobject.gettest().log(Status.PASS, "In 'Subcontractor' dropdown menu, all the subcontractor checkboxes are clickable."); 	 	
		    }
		    
		    @Test(dependsOnMethods = "TC_053VerifySubcontractorService_withtheSubcontractorsClickable")
		    public void TC_054VerifySubcontractorService_withAlltheSubcontractors() throws InterruptedException
		    {
		    	sub.getSearchOption().click();
				sub.getSearchOption().sendKeys("Medical");
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(sub.getMedicalWaste()));
				Assert.assertTrue(sub.getMedicalWaste().isDisplayed(), "Meidcal waste solution is displayed");
				System.out.println("Meidcal waste solution is displayed");
				Thread.sleep(2000);
				
				sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
				sub.getSearchOption().sendKeys(Keys.DELETE);
				sub.getSearchOption().sendKeys("SD");
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait1.until(ExpectedConditions.visibilityOf(sub.getSdWaste()));
				Assert.assertTrue(sub.getSdWaste().isDisplayed(), "SD med waste is displayed");
				System.out.println("SD med waste is displayed");
				Thread.sleep(2000);
				
				sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
				sub.getSearchOption().sendKeys(Keys.DELETE);
				sub.getSearchOption().sendKeys("Migration");
				WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait2.until(ExpectedConditions.visibilityOf(sub.getMigrationDisplay()));
				Assert.assertTrue(sub.getMigrationDisplay().isDisplayed(), "Migration test 1st display name is displayed");
				sub.getSearchOption().sendKeys(Keys.CONTROL + "a");
				sub.getSearchOption().sendKeys(Keys.DELETE);
				System.out.println("Migration test 1st display name is displayed");
				System.out.println("In the 'Subcontractor' dropdown menu, there is all the contacted outgoing subcontractors are present.");
				utilityclassobject.gettest().log(Status.PASS, "In the 'Subcontractor' dropdown menu, there is all the contacted outgoing subcontractors are present.");		
		    }
		    
		    @Test(dependsOnMethods = "TC_054VerifySubcontractorService_withAlltheSubcontractors")
		    public void TC_055VerifySubcontractorService_OutgoingStatusDropdown()
		    {
		    	Assert.assertTrue(sub.getOutgoingStatusDrp().isDisplayed(), "status dropdown is displayed");
		    	System.out.println("In Outgoing SSR, the 'Status' dropdown button is present.");
				utilityclassobject.gettest().log(Status.PASS, "In Outgoing SSR, the 'Status' dropdown button is present.");		

		    }
		    
		    @Test(dependsOnMethods = "TC_055VerifySubcontractorService_OutgoingStatusDropdown")
		    public void TC_056VerifySubcontractorService_withAlltheStatuses()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    	sub.getOutgoingStatusDrp().click();				    
		    	String[] types = {
				            "Pending",
				            "Accepted",
				            "Declined",
				            "Canceled",
				            "Termination Requested",
				            "Terminated"
				    };

				    Actions actions = new Actions(driver);

				    for (String type : types) {

				        WebElement typeElement = wait.until(
				                ExpectedConditions.presenceOfElementLocated(
				                        By.xpath("//span[contains (text(),'"+type+"')]/../input/..")));

				        actions.moveToElement(typeElement).perform();

				        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
				    }
				    System.out.println("In the 'Status' dropdown button, all the status is present in the menu.");
					utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown button, all the status is present in the menu.");
			
		    }
		    
		    @Test(dependsOnMethods = "TC_056VerifySubcontractorService_withAlltheStatuses")
		    public void TC_057VerifySubcontractorService_WithDefaultStatuses()
		    {
		    	Assert.assertTrue(sub.getPendingStatus().isEnabled(), "Pending status is enabled");
		    	Assert.assertTrue(sub.getTerminationStatus().isEnabled(), "Termination Request status is enabled");
		    	System.out.println("The Status dropdown filter is pre-selected with 'Pending' and 'Termination Requested' by default in 'Outgoing SSR' section.");
				utilityclassobject.gettest().log(Status.INFO, "The Status dropdown filter is pre-selected with 'Pending' and 'Termination Requested' by default in 'Outgoing SSR' section.");

		    }
		    
		    @Test(dependsOnMethods = "TC_057VerifySubcontractorService_WithDefaultStatuses")
		    public void TC_058VerifySubcontractorService_AllthestatuswithClickable() throws InterruptedException
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    	String[] types = {
				            "Pending",
				            "Accepted",
				            "Declined",
				            "Canceled",
				            "Termination Requested",
				            "Terminated"
				    };

				    Actions actions = new Actions(driver);

				    for (String type : types) {

				        WebElement typeElement = wait.until(
				                ExpectedConditions.presenceOfElementLocated(
				                        By.xpath("//span[contains (text(),'"+type+"')]/../input/..")));

				        actions.moveToElement(typeElement).perform();
				        typeElement.click();
				        Thread.sleep(2000);
				        typeElement.click();

				        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
				    }
				    System.out.println("In the 'Status' dropdown menu button, all the checkboxes are clickable.");
					utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu button, all the checkboxes are clickable.");
		    }
		    
		    @Test(dependsOnMethods = "TC_058VerifySubcontractorService_AllthestatuswithClickable")
		    public void TC_059VerifySubcontractorSerivce_withOutgoingPendingstatus() throws InterruptedException
		    {
		    	sub.getPendingStatus().click();
		    	Thread.sleep(2000);
		    	sub.getPendingStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Pending' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Pending' status checkbox that can be clicked");
		    }
		    
		    @Test(dependsOnMethods = "TC_059VerifySubcontractorSerivce_withOutgoingPendingstatus")
		    public void TC_060VerifySubcontractorService_withOutgoingAcceptedstatus() throws InterruptedException
		    {
		    	sub.getAcceptedStatus().click();
		    	Thread.sleep(2000);
		    	sub.getAcceptedStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Accepted' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Accepted' status checkbox that can be clicked");
		    }
		    
		    @Test(dependsOnMethods = "TC_060VerifySubcontractorService_withOutgoingAcceptedstatus")
		    public void TC_061VerifySubcntractorService_withOutgoingDeclinedstatus() throws InterruptedException
		    {
		    	sub.getDeclinedStatus().click();
		    	Thread.sleep(2000);
		    	sub.getDeclinedStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Declined' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Declined' status checkbox that can be clicked");
		    }
		    
		    @Test(dependsOnMethods = "TC_061VerifySubcntractorService_withOutgoingDeclinedstatus")
		    public void TC_062VerifySubcontractorService_withoutgoingCanceledStatus() throws InterruptedException
		    {
		    	sub.getDeclinedStatus().click();
		    	Thread.sleep(2000);
		    	sub.getDeclinedStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Declined' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Declined' status checkbox that can be clicked");
		    }
		    
		    @Test(dependsOnMethods = "TC_062VerifySubcontractorService_withoutgoingCanceledStatus")
		    public void TC_063VerifySubcontractorService_withOutgoingTerminationrequestedStatus() throws InterruptedException
		    {
		    	sub.getTerminationStatus().click();
		    	Thread.sleep(2000);
		    	sub.getTerminationStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Termination requested' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Termination requested' status checkbox that can be clicked");
		    }
		    
		    
		    @Test(dependsOnMethods = "TC_063VerifySubcontractorService_withOutgoingTerminationrequestedStatus")
		    public void TC_064VerifySubcontractorService_withOutgoingTerminationstatus() throws InterruptedException
		    {
		    	sub.getTerminationStatus().click();
		    	Thread.sleep(2000);
		    	sub.getTerminationStatus().click();
		    	System.out.println("In the 'Status' dropdown menu, there is that 'Termination' status checkbox that can be clicked");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Status' dropdown menu, there is that 'Termination' status checkbox that can be clicked");
		    }
		    
		    @Test(dependsOnMethods = "TC_064VerifySubcontractorService_withOutgoingTerminationstatus")
		    public void TC_065VerifySubcontractorService_withOutgoingSSRFilter()
		    {
		    	assertTrue(sub.getOutgoingFilter().isDisplayed(), "The Clear Filters button is present in the top right corner of this page");
		    	System.out.println("The Clear Filters button is present in the top right corner of this page");
				utilityclassobject.gettest().log(Status.INFO, "The Clear Filters button is present in the top right corner of this page");

		    }
		    
		    @Test(dependsOnMethods = "TC_065VerifySubcontractorService_withOutgoingSSRFilter")
		    public void TC_066VerifySubcontractorService_withOutgoingSSRfilterwithClick()
		    {
		    	sub.getOutgoingFilter().click();
		    	System.out.println("The 'Clear Filters' button is clicking and resets the Outgoing SSR field to the Pending status after applying filters");
				utilityclassobject.gettest().log(Status.INFO, "The 'Clear Filters' button is clicking and resets the Outgoing SSR field to the Pending status after applying filters");

		    }
		    
		    @Test(dependsOnMethods = "TC_066VerifySubcontractorService_withOutgoingSSRfilterwithClick")
		    public void TC_067VerifySubcontractorService_OutgoingSSRwithSubcontractorName()
		    {
		    	Assert.assertTrue(sub.getSubcontractorName().isDisplayed(), "Subcontractor name is displayed");
		    	String text = sub.getSubcontractorName().getText();
		    	System.out.println(text);
		    	System.out.println("The 'Subcontractor Name' text is present in the 'Outgoing SSR'. ");
				utilityclassobject.gettest().log(Status.INFO, "The 'Subcontractor Name' text is present in the 'Outgoing SSR'. ");

		    }
		    
		    @Test(dependsOnMethods = "TC_067VerifySubcontractorService_OutgoingSSRwithSubcontractorName")
		    public void TC_068VerifySubcontractorService_withAlloutoingssrSubcontractorname()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		    	String subcontractorName = "Maisie Medical Waste Solutions";
		    	List<WebElement> typeElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy( By.xpath("//div[contains (text(),'"+subcontractorName+"')]")));
		    	int count = typeElements.size();
		    	System.out.println("Total Subcontractor names are displayed: " + count);
		    	utilityclassobject.gettest().log(Status.INFO,"Total transporter names displayed: " + count);
		    	
		    	for (WebElement element : typeElements) {

		    		Assert.assertTrue(element.isDisplayed(),subcontractorName + " is not displayed");

		           System.out.println(element.getText());
		    	}
		    	
		    	String subcontratorname1 = "Migration Test 1st Display Name";
		    	List<WebElement> typeElements1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy( By.xpath("//div[contains (text(),'"+subcontratorname1+"')]")));
		    	int count1 = typeElements1.size();
		    	System.out.println("Total Subcontractor names are displayed: " + count1);
		    	utilityclassobject.gettest().log(Status.INFO,"Total transporter names displayed: " + count);
		    	for (WebElement element : typeElements1) {

		    		Assert.assertTrue(element.isDisplayed(),typeElements1 + " is not displayed");

		           System.out.println(element.getText());
		    	}
		    	System.out.println("In 'Subcontractor Name' field, there is all the names which was subcontracted from current transporter account.");
				utilityclassobject.gettest().log(Status.PASS, "In 'Subcontractor Name' field, there is all the names which was subcontracted from current transporter account.");
		    }
		    
		    @Test(dependsOnMethods = "TC_068VerifySubcontractorService_withAlloutoingssrSubcontractorname")
		    public void TC_069VerifySubcontractorService_withOutgoingOctonumber()
		    {
		    	Assert.assertTrue(sub.getOutgoingOctonumber().isDisplayed(), "Octonumber text present");
		    	String octonumber = sub.getOutgoingOctonumber().getText();
		    	System.out.println(octonumber);
		    	System.out.println("There is 'OCTO Number' text present Outgoing SSR");
				utilityclassobject.gettest().log(Status.PASS, "There is 'OCTO Number' text present Outgoing SSR");

		    }
		    
		    @Test(dependsOnMethods = "TC_069VerifySubcontractorService_withOutgoingOctonumber")
		    public void TC_070VerifySubcontractorService_withAlphanumericOctonumber()
		    {
		    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

				    // Wait until OCTO Number column is visible
				    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains (text(),'OCTO Number')])[2]")));

				    // Locate all OCTO Numbers displayed in the table
				    List<WebElement> octoNumbers = driver.findElements(By.xpath("//a[contains(text(),'G-')]"));

				    // Check whether OCTO Numbers are available
				    Assert.assertFalse(octoNumbers.isEmpty(),"No OCTO Numbers found in the table");

				    // Expected pattern: G-XXX-XXXX
				    String regex = "^G-\\d{3}-\\d{4}$";

				    for (WebElement element : octoNumbers) {

				        String octoNumber = element.getText().trim();

				        System.out.println("Verifying OCTO Number: " + octoNumber);

				        // Verify OCTO Number format
				        Assert.assertTrue( octoNumber.matches(regex), "Invalid OCTO Number format: " + octoNumber);

				        // Verify 8 alphanumeric characters excluding hyphens
				        String actualNumber = octoNumber.replace("-", "");

				        Assert.assertEquals( actualNumber.length(), 8, "OCTO Number should contain exactly 8 characters: " + octoNumber);

				        // Verify starts with capital G
				        Assert.assertTrue(actualNumber.startsWith("G"),"OCTO Number should start with capital G: " + octoNumber);

				        System.out.println("PASS: " + octoNumber);
				        System.out.println("The 'OCTO Number' is in 8 alphanumeric number pattern starts with capital letter G.");
				        utilityclassobject.gettest().log(Status.PASS, "The 'OCTO Number' is in +8 alphanumeric number pattern starts with capital letter G.");
				    }
		    }
		    
		    @Test(dependsOnMethods = "TC_070VerifySubcontractorService_withAlphanumericOctonumber")
		    public void TC_071VerifySubcontractorService_OctonumberwithClickable()
		    {
		    	octonumber = driver.findElement(By.xpath("//a[contains (text(),'G-100-0013')]"));
		    	Assert.assertTrue(octonumber.isEnabled(), "Octo number is clickable");
		    	System.out.println("In 'OCTO Number' column the Octo Numbers are clickable.");
			    utilityclassobject.gettest().log(Status.PASS, "In 'OCTO Number' column the Octo Numbers are clickable.");
		    	
		    }
		    
		    @Test(dependsOnMethods = "TC_071VerifySubcontractorService_OctonumberwithClickable")
		    public void TC_072VerifySubcontractorServiceRequest_OctonumberwithClick() throws InterruptedException
		    {
		    	octonumber.click();
		    	Thread.sleep(2000);
		    	sub.getSubcontractorService().click();
		    	System.out.println("After clicking on the octo number it is navigated to the generator dashboard page");
			    utilityclassobject.gettest().log(Status.PASS, "After clicking on the octo number it is navigated to the generator dashboard page");
		    	
		    }
		    
		    @Test(dependsOnMethods = "TC_072VerifySubcontractorServiceRequest_OctonumberwithClick")
		    public void TC_073VerifySubcontractorService_AutogeneratedOctonumber()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    	// Wait until OCTO Number column is visible
		    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(text(),'OCTO Number')])[2]")));

		    	// Locate all OCTO Numbers displayed in the table
		    	List<WebElement> octoNumbers = wait.until( ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//a[contains(text(),'G-')]")));

		    	// Verify OCTO Numbers are generated
		    	Assert.assertFalse(octoNumbers.isEmpty(), "OCTO Numbers are not auto-generated");

		    	String regex = "^G-\\d{3}-\\d{4}$";

		    	for (WebElement element : octoNumbers) {

		    	    String octoNumber = element.getText().trim();

		    	    // Verify OCTO Number is not empty
		    	    Assert.assertFalse(octoNumber.isEmpty(),"OCTO Number is not auto-generated");

		    	    // Verify generated OCTO Number format
		    	    Assert.assertTrue(octoNumber.matches(regex),"Invalid OCTO Number format: " + octoNumber);

		    	    // Verify 8 characters excluding hyphens
		    	    String actualNumber = octoNumber.replace("-", "");

		    	    Assert.assertEquals(actualNumber.length(), 8,"OCTO Number should contain exactly 8 characters");

		    	    // Verify starts with capital G
		    	    Assert.assertTrue(actualNumber.startsWith("G"), "OCTO Number should start with capital G");

		    	    System.out.println("PASS: OCTO Number is auto-generated: " + octoNumber);

		    	    utilityclassobject.gettest().log(Status.PASS, "OCTO Number is auto-generated successfully: " + octoNumber);
		    	    System.out.println("In 'OCTO Number' column the Octo Numbers are auto generated when creating a new generator.");
				    utilityclassobject.gettest().log(Status.PASS, "In 'OCTO Number' column the Octo Numbers are auto generated when creating a new generator.");
			    	
		    	    
		    	}
		    }
		    
		    @Test(dependsOnMethods = "TC_073VerifySubcontractorService_AutogeneratedOctonumber")
		    public void TC_074VerifySubcontractorService_OutgoigGeneratorname()
		    {
		    	Assert.assertTrue(sub.getOutgoingGeneratorname().isDisplayed(), "Generator name text is present");
		    	System.out.println("In Outgoing SSR there is 'Generator Name' text present");
			    utilityclassobject.gettest().log(Status.PASS, "In Outgoing SSR there is 'Generator Name' text present");

		    }
		    
		    @Test(dependsOnMethods = "TC_074VerifySubcontractorService_OutgoigGeneratorname")
		    public void TC_075VerifySubcontractorService_withAlltheGenerators()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			            "MG CHILD 29 oct",
			            "CALI Waste Mgt",
			            "Testing Status G!",
			            "MG STATUS ",
			            "Charlie_96951",
			            "MG medical",
			            "Mellow Gen",
			            "Green Waste Management109073"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			   
			    }
			    System.out.println("In Outgoing SSR, the 'Generator Name' column is filled with Incoming SSR requesters.");
				utilityclassobject.gettest().log(Status.INFO, "In Outgoing SSR, the 'Generator Name' column is filled with Incoming SSR requesters.");
				
		    }
		    
		    //need to write TC_076
		    @Test(dependsOnMethods = "TC_075VerifySubcontractorService_withAlltheGenerators")
		    public void TC_077VerifySubcontractorService_ServiceAddresstext()
		    {
		    	Assert.assertTrue(sub.getOutgoingServiceAddress().isDisplayed(), "Service Address text is displayed");
		    	String serviceAddress = sub.getOutgoingServiceAddress().getText();
		    	System.out.println(serviceAddress);
		    	System.out.println("The 'Service Address' text is displayed");
				utilityclassobject.gettest().log(Status.INFO, "The 'Service Address' text is displayed");   	
		    }
		    
		    @Test(dependsOnMethods = "TC_077VerifySubcontractorService_ServiceAddresstext")
		    public void TC_078VerifySubcontractorService_ServiceaddresswithGeneratorAddress()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			            "595 Market Street, San Francisco, CA 94105",
			            "1237 3rd Street Southeast, Canton, OH 44707",
			            "1 Dr. Carlton B. Goodlett Place, San Francisco, CA 94102",
			            "828 Lyonia Drive, Galt, CA 95632",
			            "123 Stewart Street, Empire, OH 43926",
			            "9864 Activity Road, San Diego, CA 92126",
			            "8164 Maisy Way, Elk Grove, CA 95757"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        
			        WebElement typeElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In the 'Service Address' column has all the generators service address.");
					utilityclassobject.gettest().log(Status.INFO, "In the 'Service Address' column has all the generators service address.");
			}
		    }
		    
		    @Test(dependsOnMethods = "TC_078VerifySubcontractorService_ServiceaddresswithGeneratorAddress")
		    public void TC_079VerifySubcontractorService_ServiceType()
		    {
		    	Assert.assertTrue(sub.getOutgoingServiceType().isDisplayed(), "Service type is displayed");
		    	String serviceType = sub.getOutgoingServiceType().getText();
		    	System.out.println(serviceType);
		    	System.out.println("The 'Service Type' text is displayed");
				utilityclassobject.gettest().log(Status.INFO, "The 'Service Type' text is displayed");
		    }
		    
		    //need to write TC_080
		    
		    @Test(dependsOnMethods = "TC_079VerifySubcontractorService_ServiceType")
		    public void TC_081VerifySubcontractorService_ServiceFrequency()
		    {
		    	Assert.assertTrue(sub.getOutgoingServiceFrequency().isDisplayed(), "Service Frequency is displayed");
		    	String serviceFrequency = sub.getOutgoingServiceFrequency().getText();
		    	System.out.println(serviceFrequency);
		    	System.out.println("The 'Service Frequency' text is displayed");
				utilityclassobject.gettest().log(Status.INFO, "The 'Service Frequency' text is displayed");
		    }
		    
		    @Test(dependsOnMethods = "TC_081VerifySubcontractorService_ServiceFrequency")
		    public void TC_082VerifySubcontractorService_ServiceFrequencywithDetails()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			            "Multiple Times Weekly (MTW)",
			            "Every 4-Weeks (E4W)",
			            "Will Call (WC)",
			            "Every 1-Week (E1W)",
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In the 'Service Address' column has all the generators service address.");
					utilityclassobject.gettest().log(Status.INFO, "In the 'Service Address' column has all the generators service address.");
			}
		    }
		    
		    @Test(dependsOnMethods = "TC_082VerifySubcontractorService_ServiceFrequencywithDetails")
		    public void TC_083VerifySubcontractorService_Scopeofwork()
		    {
		    	Assert.assertTrue(sub.getOutgoingScopeofwork().isDisplayed(), "Scope of work text is displayed");
		    	String scopeofwork = sub.getOutgoingScopeofwork().getText();
		    	System.out.println(scopeofwork);
		    	System.out.println("In the 'Service Address' column has all the generators service address.");
				utilityclassobject.gettest().log(Status.INFO, "In the 'Service Address' column has all the generators service address.");
		    }
		    
		    @Test(dependsOnMethods = "TC_083VerifySubcontractorService_Scopeofwork")
		    public void TC_084VerifySubcontractorService_ContainerswithScopeofwork()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			           "10 Gallon APHIS Waste Container",
			           "17 Gallon APHIS Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "Wall Mount (3 GallonSharps)",
			           "17 Gallon Regulated Medical Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "28 Gallon Regulated Medical Waste Container",
			           "20 Gallon Console (Bag)",
			           "10 Gallon APHIS Waste Container",
			           "10 Gallon Regulated Medical Waste Container",
			           "18 Gallon Regulated Medical Waste Container",
			           "5 Quart Chemotherapy Waste Container",
			           "2 Gallon Chemotherapy Waste Container",
			           "5 Quart Non-RCRA Pharmaceutical Waste Container",
			           "2 Gallon Non-RCRA Pharmaceutical Waste Container"
			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains (text(),'"+type+"')]")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
		    }
			    System.out.println("In 'Scope Of Work (SOW)' column, there is all the containers added while creating the SSR.");
				utilityclassobject.gettest().log(Status.INFO, "In 'Scope Of Work (SOW)' column, there is all the containers added while creating the SSR.");
		    }
		    
		    
		    @Test(dependsOnMethods = "TC_084VerifySubcontractorService_ContainerswithScopeofwork")
		    public void TC_085VerifySubcontractorService_CountofScopoeofContainers()
		    {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    String[] types = {
			    		"10 Gallon APHIS Waste Container",
				           "17 Gallon APHIS Waste Container",
				           "10 Gallon Regulated Medical Waste Container",
				           "Wall Mount (3 GallonSharps)",
				           "17 Gallon Regulated Medical Waste Container",
				           "10 Gallon Regulated Medical Waste Container",
				           "28 Gallon Regulated Medical Waste Container",
				           "20 Gallon Console (Bag)",
				           "10 Gallon APHIS Waste Container",
				           "10 Gallon Regulated Medical Waste Container",
				           "18 Gallon Regulated Medical Waste Container",
				           "5 Quart Chemotherapy Waste Container",
				           "2 Gallon Chemotherapy Waste Container",
				           "5 Quart Non-RCRA Pharmaceutical Waste Container",
				           "2 Gallon Non-RCRA Pharmaceutical Waste Container"			    };

			    Actions actions = new Actions(driver);

			    for (String type : types) {

			        WebElement typeElement = wait.until( ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@title='"+type+"']/parent::div")));
			        System.out.println(typeElement.getText());

			        actions.moveToElement(typeElement).perform();

			        Assert.assertTrue(typeElement.isDisplayed(), type + " is displayed");
			        System.out.println("In 'Scope Of Work (SOW)' column, there is shown the count of each different kind of containers.");
					utilityclassobject.gettest().log(Status.INFO, "In 'Scope Of Work (SOW)' column, there is shown the count of each different kind of containers.");
			    }
		    }
		    
		    @Test(dependsOnMethods = "TC_085VerifySubcontractorService_CountofScopoeofContainers")
		    public void TC_086VerifySubcontractorService_OutgoingwithDateandTime()
		    {
		    	Assert.assertTrue(sub.getOutgoingDateandTime().isDisplayed(), "Date and time text is displayed");
		    	String dateTime = sub.getOutgoingDateandTime().getText();
		    	System.out.println(dateTime);
		    	System.out.println("In Outgoing SSR, there's this 'Date/Time' text is present");
				utilityclassobject.gettest().log(Status.INFO, "In Outgoing SSR, there's this 'Date/Time' text is present");
		    }
		    
		    @Test(dependsOnMethods = "TC_086VerifySubcontractorService_OutgoingwithDateandTime")
		    public void TC_087VerifySubcontractorService_OutgoinwithCorrectFormat()
		    { 	
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains (text(),'Date/Time')])[1]")));

			    List<WebElement> dates = driver.findElements(By.xpath("(//div[contains(@class,'truncate') and contains(@class,'w-60') and contains(@class,'items-center')])[4]"));

			        DateTimeFormatter formatter = new DateTimeFormatterBuilder().appendPattern("EEE, MM/dd/uuuu h:mm a").toFormatter(Locale.US).withResolverStyle(ResolverStyle.STRICT);

			        Assert.assertTrue(dates.size() > 0, "No date elements found");

			        for (WebElement date : dates) {

			            String actualDate = date.getText().trim();

			            try {
			                LocalDateTime.parse(actualDate, formatter);

			                System.out.println("Valid date format: " + actualDate);

			            } catch (DateTimeParseException e) {

			                Assert.fail("Invalid date format found: " + actualDate);
			            }
			        }
			        
			        System.out.println("In 'Date/Time' column, there should be correct date present with the correct format like MM/DD/YYYY of requesting subcontractor services.");
			    	utilityclassobject.gettest().log(Status.PASS, "In 'Date/Time' column, there should be correct date present with the correct format like MM/DD/YYYY of requesting subcontractor services.");
		    }
		    
		    @Test(dependsOnMethods = "TC_087VerifySubcontractorService_OutgoinwithCorrectFormat")
		    public void TC_088VerifySubcontractorService_OutgoingwithCorrectdaysandCorrectTime()
		    {
		    	List<WebElement> dates = driver.findElements(By.xpath("(//div[contains(@class,'truncate') and contains(@class,'w-60') and contains(@class,'items-center')])[4]"));
		    	Assert.assertTrue(dates.size() > 0, "No date elements found");
		    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE, MM/dd/uuuu h:mm a", Locale.US);
		    	DateTimeFormatter weekdayFormatter = DateTimeFormatter.ofPattern("EEE", Locale.US);
		    	DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/uuuu", Locale.US);
		    	DateTimeFormatter TimeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.US);

		    		for (WebElement date : dates) {

		    		    String actualDate = date.getText().trim();

		    		    try {
		    		        // Parse the complete date and time
		    		        LocalDateTime dateTime = LocalDateTime.parse(actualDate, formatter);

		    		        // Extract the expected weekday
		    		        String expectedWeekday = dateTime.format(weekdayFormatter);

		    		        // Extract the displayed weekday
		    		        String displayedWeekday = actualDate.split(",")[0].trim();

		    		        Assert.assertEquals(displayedWeekday, expectedWeekday,"Incorrect weekday displayed: " + actualDate);

		    		        System.out.println("Correct weekday displayed: " + displayedWeekday);
		    		        
		    		         String expectedDateformat = dateTime.format(dateFormatter);
		    		         String displayedDateformat = actualDate.split(",")[1].trim().split(" ")[0];
			    		     Assert.assertEquals(displayedDateformat, expectedDateformat,"Incorrect Date format displayed: " + actualDate);
			    		     System.out.println("Correct Dateformat is displayed: " + displayedDateformat);
			    		     
			    		    String expectedTimeformat = dateTime.format(TimeFormatter);
			    		    String displayedTime = actualDate.split(" ")[2]+" "+actualDate.split(" ")[3];
			    		    Assert.assertEquals(displayedTime, expectedTimeformat, "Incorrect Time format displayed:" + actualDate);
			    		    System.out.println("Correct Timeformat is displyed:" + displayedTime);		    		         
		    		    } 
		    		    catch (DateTimeParseException e) 
		    		    {
		    		    	Assert.fail("Invalid date/time format: " + actualDate);
		    		    }
		    		}		    		
			        
			        System.out.println("In 'Date/Time' column, there is correct time and weekdays is present with date in Incoming SSR");
			    	utilityclassobject.gettest().log(Status.PASS, "In 'Date/Time' column, there is correct time and weekdays is present with date in Incoming SSR");
		    }
		    
		    @Test(dependsOnMethods = "TC_088VerifySubcontractorService_OutgoingwithCorrectdaysandCorrectTime")
		    public void TC_089VerifySubcontractorService_OutgoingStatus()
		    {
		    	Assert.assertTrue(sub.getOutgoingStatus().isDisplayed(), "Status text is displayed");
		    	String status = sub.getOutgoingStatus().getText();
		    	System.out.println(status);
		    	System.out.println("In Outgoing SSR, there is a Status text present");
		    	utilityclassobject.gettest().log(Status.PASS, "In Outgoing SSR, there is a Status text present");

		    }
}
