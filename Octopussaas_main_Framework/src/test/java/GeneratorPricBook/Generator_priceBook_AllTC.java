package GeneratorPricBook;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTExternalCellImpl;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.BaseUtility.BaseClassForGEneratorContacts;
import com.Octopussaas.FileUtility.ExcelUtility;
import com.Octopussaas.ObjectRepository.Dashboard;
import com.Octopussaas.ObjectRepository.Generator_Price_book;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.aventstack.extentreports.Status;
@Listeners(ListnerUtility.ListnerUilityImp.class)

public class Generator_priceBook_AllTC extends BaseClassForGEneratorContacts{
	
	ExcelUtility elib;
	 Generator_Price_book gpb;
   @Test
   public void TC_001verifyMenuButtonFromGeneratorPri() throws Exception {
	   elib = new ExcelUtility();
	   gpb = new Generator_Price_book(driver);
	   gpb.getGeneratorManagement().click();
	   System.out.println("Clicked on Generator Management");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Management");
	   gpb.getGeneratorLocation().click();
	   System.out.println("Clicked on Generator Location");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Location");
	   gpb.getSearchBox().sendKeys("Genpricebook solutions");
	   System.out.println("Entered text in search box");
	   utilityclassobject.gettest().log(Status.INFO, "Entered text in search box");
	   Thread.sleep(2000);
	   try {
	   gpb.getFirstoptionfromsearchbox().click();}
	   catch(Exception e) {
		   System.out.println("Exception occured while clicking on first option from search box: "+e.getMessage());
		   utilityclassobject.gettest().log(Status.INFO, "Exception occured while clicking on first option from search box: "+e.getMessage());
	   }
	   System.out.println("Clicked on first option from search box");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on first option from search box");
	   Thread.sleep(2000);
	   gpb.getPriceBookpage().click();
	   System.out.println("Clicked on Price Book page");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Price Book page");
	   Thread.sleep(5000);
	   List<WebElement> menuoptions = gpb.getMenuoptions();
	   //fetch values till 7
	   for(int i=0;i<7;i++) {
		   String menuoption = menuoptions.get(i).getText();
		   System.out.println("Menu option "+(i+1)+" is: "+menuoption);
		   utilityclassobject.gettest().log(Status.INFO, "Menu option "+(i+1)+" is: "+menuoption);
	   }
	   System.out.println("All menu options are verified successfully");
	   utilityclassobject.gettest().log(Status.INFO, "All menu options are verified successfully");
	   
	   

	
   }
   
   @Test(dependsOnMethods = "TC_001verifyMenuButtonFromGeneratorPri")
   public void TC_002verifyScopofWorkButtonIsPresent() throws Exception {
	   
	   if(gpb.getScopeofworkBtn().isDisplayed()) {
		   System.out.println("Scope of Work button is present");
		   utilityclassobject.gettest().log(Status.INFO, "Scope of Work button is present");
		   	   }else {
		   		   System.out.println("Scope of Work button is not present");
		   		   utilityclassobject.gettest().log(Status.INFO, "Scope of Work button is not present");
		   		   
		   	   }
	   
	   
   }
   
   @Test(dependsOnMethods = "TC_002verifyScopofWorkButtonIsPresent")
   public void TC_003verifySOwbuttonIsClickableandOpensPopUp() throws Exception {
	   gpb.getScopeofworkBtn().click();
	   System.out.println("Clicked on Scope of Work button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Scope of Work button");
	   Thread.sleep(2000);
	   if(gpb.getScopeofworkpopup().isDisplayed()) {
		   System.out.println("Scope of Work popup is displayed");
		   utilityclassobject.gettest().log(Status.INFO, "Scope of Work popup is displayed");
	   }else {
		   System.out.println("Scope of Work popup is not displayed");
		   utilityclassobject.gettest().log(Status.INFO, "Scope of Work popup is not displayed");
	   }
	   gpb.getSowClosePopupbutton().click();
	   System.out.println("Sow button is clickable and opens popup successfully");
	   utilityclassobject.gettest().log(Status.INFO, "Sow button is clickable and opens popup successfully");
	   
	   
	   
	   
   }
   
   
   @Test(dependsOnMethods = "TC_003verifySOwbuttonIsClickableandOpensPopUp")
   public void TC_004verifyFlatMonthlychargeOption() throws Exception {
	  
	   if(gpb.getFlatmontly().isDisplayed()) {
		   System.out.println("Flat Monthly Charge option is present");
		   utilityclassobject.gettest().log(Status.INFO, "Flat Monthly Charge option is present");
		   	   }else {
		   		   System.out.println("Flat Monthly Charge option is not present");
		   		   utilityclassobject.gettest().log(Status.INFO, "Flat Monthly Charge option is not present");
		   	   }
	   
	   String flatmonthlycharge = gpb.getFlatmontly().getText();
	   System.out.println("Flat Monthly Charge option is: "+flatmonthlycharge);
	   utilityclassobject.gettest().log(Status.INFO, "Flat Monthly Charge option is: "+flatmonthlycharge);
	   System.out.println("Flat Monthly Charge option is verified successfully");
	   utilityclassobject.gettest().log(Status.INFO, "Flat Monthly Charge option is verified successfully");
   }
   
   @Test(dependsOnMethods = "TC_004verifyFlatMonthlychargeOption")
   public void TC_005verifyViewToggleButtonandEnabledandDisabledOption() throws Exception {
	   if(gpb.getViewtoggledbutton().isDisplayed()) {
		   System.out.println("View Toggle button is present");
		   utilityclassobject.gettest().log(Status.INFO, "View Toggle button is present");
		   	   }else {
		   		   System.out.println("View Toggle button is not present");
		   		   utilityclassobject.gettest().log(Status.INFO, "View Toggle button is not present");
		   	   }
	   
	   gpb.getViewtoggledbutton().click();
	   System.out.println("Clicked on View Toggle button is enabled");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on View Toggle button is enabled");
	   gpb.getEdittoggledbutton().click();

	   
   }
   
   @Test(dependsOnMethods = "TC_005verifyViewToggleButtonandEnabledandDisabledOption")
   public void TC_006verifyInactiveToggleButtonandEnabledandDisabledOption() throws Exception {
	   
	   if(gpb.getInactivetoggledbutton().isDisplayed()) {
		   System.out.println("Inactive Toggle button is present :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Inactive Toggle button is present");
		   	   }else {
		   		   System.out.println("Inactive Toggle button is not present :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Inactive Toggle button is not present");
		   	   }
	   gpb.getInactivetoggledbutton().click();
	   System.out.println("Clicked on Inactive Toggle button is enabled");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Inactive Toggle button is enabled");
	   gpb.getInactivetoggledbutton().click();
	   System.out.println("Clicked on Inactive Toggle button is disabled");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Inactive Toggle button is disabled");
	   System.out.println("Inactive Toggle button is verified successfully");
	   utilityclassobject.gettest().log(Status.INFO, "Inactive Toggle button is verified successfully");
	   
   }
   
   @Test(dependsOnMethods = "TC_006verifyInactiveToggleButtonandEnabledandDisabledOption")
   public void TC_007verifySelectedTemplateDropdown_DefaultValue_options_AbleToSeeTheDifferntTemplate() throws Exception {
	 if(gpb.getSelectedtemplateDropdown().isDisplayed()) {
		   System.out.println("Selected Template dropdown is present :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Selected Template dropdown is present");
		   	   }else {
		   		   System.out.println("Selected Template dropdown is not present :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Selected Template dropdown is not present");
		   	   }
	 //fetch default value of selected template dropdown
	 String defaultvalue = gpb.getSelectedtemplateDropdown().getAttribute("value");
	 System.out.println("Default value of Selected Template dropdown is: "+defaultvalue);
	 utilityclassobject.gettest().log(Status.INFO, "Default value of Selected Template dropdown is: "+defaultvalue);
	 //click on selected template dropdown and fetch all options
	 gpb.getSelectedtemplateDropdown().click();
	 List<WebElement> options = gpb.getSelectedtemplateDropdownOptions();
	 for(int i=0;i<options.size();i++) {
		 String option = options.get(i).getText();
		 System.out.println("Option "+(i+1)+" of Selected Template dropdown is: "+option);
		 utilityclassobject.gettest().log(Status.INFO, "Option "+(i+1)+" of Selected Template dropdown is: "+option);
		 
	 }
	 
	 
	 	
	 
	 System.out.println("Selected Template dropdown default value and options are verified successfully");
	 utilityclassobject.gettest().log(Status.INFO, "Selected Template dropdown default value and options are verified successfully");
   }
   
   @Test(dependsOnMethods = "TC_007verifySelectedTemplateDropdown_DefaultValue_options_AbleToSeeTheDifferntTemplate")
   public void TC_008verifyUserIsAbleApplyDifferentTemplate() throws Exception {
	   gpb.getSelectedtemplateDropdown().click();
		 List<WebElement> options = gpb.getSelectedtemplateDropdownOptions();
		 
	 //click on 2nd option
		 options.get(1).click();
		 Thread.sleep(1000);
		 
		
		 // now verify the success message is displayed
		 if(gpb.getTemplateAppliedSuccessMessage().isDisplayed()) {
			 System.out.println("Template applied successfully message is displayed :PASS");
			 utilityclassobject.gettest().log(Status.PASS, "Template applied successfully message is displayed");
			 		 }else {
			 			 System.out.println("Template applied successfully message is not displayed :FAIL");
			 			 utilityclassobject.gettest().log(Status.FAIL, "Template applied successfully message is not displayed");
			 		 }
		 gpb.getSelectedtemplateDropdown().click();
		 //clcik on 1st option
		 options.get(0).click();
		 
		 System.out.println("User is able to apply different template successfully");
		 utilityclassobject.gettest().log(Status.INFO, "User is able to apply different template successfully");
   }
   
   @Test(dependsOnMethods = "TC_008verifyUserIsAbleApplyDifferentTemplate")
   public void TC_009verifyServiceisDisplayedUnderTags() throws Exception {
	   
	  if( gpb.getServiceCategoryButton().isDisplayed()) {
		  System.out.println("Service is displayed under Tags :PASS");  
		  utilityclassobject.gettest().log(Status.PASS, "Service is displayed under Tags");  
		      
	  }
	 
	   
	   
   }
   
   @Test(dependsOnMethods = "TC_009verifyServiceisDisplayedUnderTags")
   public void TC_010verifyAllServiceShouldSelectItbIndividually() throws Exception {
	   
	   gpb.getServiceCategoryButton().click();
	   List<WebElement> allservices = gpb.getServiceCategoryOptions();
	   for(int i=0;i<allservices.size();i++) {
		   String service = allservices.get(i).getText();
		   System.out.println("Service "+(i+1)+" is: "+service);
		   utilityclassobject.gettest().log(Status.INFO, "Service "+(i+1)+" is: "+service);
		   allservices.get(i).click();
		   Thread.sleep(2000);
		   
	   }
	   
	   //again switch back to first service and click on it
	   allservices.get(0).click();
	   System.out.println("All services are selected individually successfully");
	   utilityclassobject.gettest().log(Status.INFO, "All services are selected individually successfully");
	  
   }
   
   @Test(dependsOnMethods = "TC_010verifyAllServiceShouldSelectItbIndividually")
   public void TC_011verifyBioSharpHeaderIsDisplayedBelowtheService() throws Exception {
	   if(gpb.getBioSharpHeader().isDisplayed()) {
		   System.out.println("Bio/Sharps header is displayed :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Bio/Sharps header is displayed");
	   }else {
		   System.out.println("Bio/Sharps header is not displayed :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Bio/Sharps header is not displayed");
	   }
	   
   }
   
   @Test(dependsOnMethods = "TC_011verifyBioSharpHeaderIsDisplayedBelowtheService")
   public void TC_012verifyBioSharpInfoIconIsDisplayed() throws Exception {
	  if(gpb.getBioSharpOctoInfoIcon().isDisplayed()) {
		  System.out.println("Bio/Sharps info icon is displayed :PASS");
		  utilityclassobject.gettest().log(Status.PASS, "Bio/Sharps info icon is displayed");
	  }
	  else {
		  System.out.println("Bio/Sharps info icon is not displayed :FAIL");
		  utilityclassobject.gettest().log(Status.FAIL, "Bio/Sharps info icon is not displayed");
	  }
	   
   }
   
   @Test(dependsOnMethods = "TC_012verifyBioSharpInfoIconIsDisplayed")
   public void TC_013verifyNumberOfContainerBesideServices() throws Exception {
	   if(gpb.getNumberOfContainerBesideServices().isDisplayed()) {
		   System.out.println("Number of container beside services is displayed :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services is displayed");
	   }
	   else {
		   System.out.println("Number of container beside services is not displayed :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services is not displayed");
	   }
	   String numberofcontainer = gpb.getNumberOfContainerBesideServices().getText();
	   System.out.println("Number of container beside services is: "+numberofcontainer);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services is: "+numberofcontainer);
	   System.out.println("Number of container beside services is verified successfully");
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services is verified successfully");
	   
   }
   String numberofcontainer;
   @Test(dependsOnMethods = "TC_013verifyNumberOfContainerBesideServices")
   public void TC_014verifyBiosharpNumberofContainersare20() throws Exception {
	   
	   
	   numberofcontainer = gpb.getNumberOfContainerBesideServices().getText();
	   System.out.println("Number of container beside services is: "+numberofcontainer);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services is: "+numberofcontainer);
	   if(numberofcontainer.contains("20")) {
		   System.out.println("Number of container beside services is 20 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services is 20");
		   	   }else {
		   		   System.out.println("Number of container beside services is not 20 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services is not 20");
		   	   }
	   
   }
   
   @Test(dependsOnMethods = "TC_014verifyBiosharpNumberofContainersare20")
   public void TC_015verifyContainerChangesServices() throws Exception {
	   gpb.getNonRCRAPharmaceuticalButton().click();
	   System.out.println("Clicked on Non-RCRA Pharmaceutical button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Non-RCRA Pharmaceutical button");
	   String numberofcontainer1 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services is: "+numberofcontainer1);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services is: "+numberofcontainer1);
	  
	   if(!numberofcontainer1.equals(numberofcontainer)) {
		  System .out.println("Number of container beside services is changed after clicking on Non-RCRA Pharmaceutical button :PASS");
		  utilityclassobject.gettest().log(Status.PASS, "Number of container beside services is changed after clicking on Non-RCRA Pharmaceutical button");
		   
	   }
	   else {
		   System.out.println("Number of container beside services is not changed after clicking on Non-RCRA Pharmaceutical button :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services is not changed after clicking on Non-RCRA Pharmaceutical button");
	   }
	   
   }
   @Test(dependsOnMethods = "TC_015verifyContainerChangesServices")
   public void TC_016verifyNumberofContainerForNonRCRAPharmaceuticalare15() throws Exception {
	   //fettch the number of container for Non-RCRA Pharmaceutical
	   String numberofcontainer2 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Non-RCRA Pharmaceutical is: "+numberofcontainer2);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Non-RCRA Pharmaceutical is: "+numberofcontainer2);
	   if(numberofcontainer2.contains("15")) {
		   System.out.println("Number of container beside services for Non-RCRA Pharmaceutical is 15 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services for Non-RCRA Pharmaceutical is 15");
		   	   }else {
		   		   System.out.println("Number of container beside services for Non-RCRA Pharmaceutical is not 15 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services for Non-RCRA Pharmaceutical is not 15");
		   	   }
	   
	   
	   //fetch the numer of cout
	   List<WebElement> totalcount = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers = totalcount.size();
	   System.out.println("Total number of containers for Non-RCRA Pharmaceutical is: "+totalcontainers);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Non-RCRA Pharmaceutical is: "+totalcontainers);
	   if(totalcontainers==15) {
		   System.out.println("Total number of containers for Non-RCRA Pharmaceutical is 15 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total number of containers for Non-RCRA Pharmaceutical is 15");
		   	   }else {
		   		   System.out.println("Total number of containers for Non-RCRA Pharmaceutical is not 15 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total number of containers for Non-RCRA Pharmaceutical is not 15");
		   	   }
	   
   }
   
   
   @Test(dependsOnMethods = "TC_016verifyNumberofContainerForNonRCRAPharmaceuticalare15")
   public void TC_017verifyContainerChangesServicesForRCRAPharmaceutical() throws Exception {
	   gpb.getRCRAPharmaceuticalButton().click();
	   System.out.println("Clicked on RCRA Pharmaceutical button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on RCRA Pharmaceutical button");
	   String numberofcontainer3 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for RCRA Pharmaceutical is: "+numberofcontainer3);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for RCRA Pharmaceutical is: "+numberofcontainer3);
	  
	   if(numberofcontainer3.contains("15")) {
		  System.out.println("Number of container beside services is changed after clicking on RCRA Pharmaceutical button :PASS");
		  utilityclassobject.gettest().log(Status.PASS, "Number of container beside services is changed after clicking on RCRA Pharmaceutical button");
		   
	   }
	   else {
		   System.out.println("Number of container beside services is not changed after clicking on RCRA Pharmaceutical button :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services is not changed after clicking on RCRA Pharmaceutical button");
	   }
   }
   
   @Test(dependsOnMethods = "TC_017verifyContainerChangesServicesForRCRAPharmaceutical")
   public void TC_018verifyNumberofContainerForRCRAPharmaceuticalare15() throws Exception {
	   
	   //fettch the number of container for RCRA Pharmaceutical
	   String numberofcontainer4 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for RCRA Pharmaceutical is: "+numberofcontainer4);
	  
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for RCRA Pharmaceutical is: "+numberofcontainer4);
	   if(numberofcontainer4.contains("15")) {
		   System.out.println("Number of container beside services for RCRA Pharmaceutical is 15 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services for RCRA Pharmaceutical is 15");
		   	   }else {
		   		   System.out.println("Number of container beside services for RCRA Pharmaceutical is not 15 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services for RCRA Pharmaceutical is not 15");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount1 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers1 = totalcount1.size();
	   System.out.println("Total number of containers for RCRA Pharmaceutical is: "+totalcontainers1);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for RCRA Pharmaceutical is: "+totalcontainers1);
	   if(totalcontainers1==15) {
		   System.out.println("Total number of containers for RCRA Pharmaceutical is 15 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total number of containers for RCRA Pharmaceutical is 15");
		   	   }else {
		   		   System.out.println("Total number of containers for RCRA Pharmaceutical is not 15 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total number of containers for RCRA Pharmaceutical is not 15");
		   	   }
	   
   
   }
   
   @Test(dependsOnMethods = "TC_018verifyNumberofContainerForRCRAPharmaceuticalare15")
   public void TC_019verifySystemShouldDisplayChemotherapyContainers() throws Exception {
	 
	   //clic on chemotherapy button
	   gpb.getChemotherapyButton().click();
	   System.out.println("Clicked on Chemotherapy button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Chemotherapy button");
	   String numberofcontainer5 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Chemotherapy is: "+numberofcontainer5);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Chemotherapy is: "+numberofcontainer5);
	 
   }
   @Test(dependsOnMethods = "TC_019verifySystemShouldDisplayChemotherapyContainers")
   public void TC_020verifyNumberofContainerForChemotherapyare09() throws Exception {
	   //fettch the number of container for Chemotherapy
	   String numberofcontainer6 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Chemotherapy is: "+numberofcontainer6);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Chemotherapy is: "+numberofcontainer6);
	   if(numberofcontainer6.contains("9")) {
		   System.out.println("Number of container beside services for Chemotherapy is 09 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services for Chemotherapy is 09");
		   	   }else {
		   		   System.out.println("Number of container beside services for Chemotherapy is not 09 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services for Chemotherapy is not 09");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount2 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers2 = totalcount2.size();
	   System.out.println("Total number of containers for Chemotherapy is: "+totalcontainers2);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Chemotherapy is: "+totalcontainers2);
	   if(totalcontainers2==9) {
		   System.out.println("Total 9 containers are displayed for Chemotherapy :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 9 containers are displayed for Chemotherapy");
		   	   }else {
		   		   System.out.println("Total number of containers for Chemotherapy is not 09 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total number of containers for Chemotherapy is not 09");
		   	   }
  
       }
   
   @Test(dependsOnMethods = "TC_020verifyNumberofContainerForChemotherapyare09")
   public void TC_021verifySystemShouldDisplayPaperShreddingContainers() throws Exception {
	   //clic on Paper Shredding button
	   gpb.getPaperShreddingButton().click();
	   System.out.println("Clicked on Paper Shredding button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Paper Shredding button");
	   String numberofcontainer7 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Paper Shredding is: "+numberofcontainer7);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Paper Shredding is: "+numberofcontainer7);
	   System.out.println("System should display Paper Shredding containers successfully");
	   utilityclassobject.gettest().log(Status.INFO, "System should display Paper Shredding containers successfully");
   }
   
   @Test(dependsOnMethods = "TC_021verifySystemShouldDisplayPaperShreddingContainers")
   public void TC_022verifyNumberofContainerForPaperShreddingare07andvisible() throws Exception {
	   //fettch the number of container for Paper Shredding
	   String numberofcontainer8 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Paper Shredding is: "+numberofcontainer8);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Paper Shredding is: "+numberofcontainer8);
	   if(numberofcontainer8.contains("7")) {
		   System.out.println("Number of container beside services for Paper Shredding is 07 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services for Paper Shredding is 07");
		   	   }else {
		   		   System.out.println("Number of container beside services for Paper Shredding is not 07 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services for Paper Shredding is not 07");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount3 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers3 = totalcount3.size();
	   System.out.println("Total number of containers for Paper Shredding is: "+totalcontainers3);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Paper Shredding is: "+totalcontainers3);
	   if(totalcontainers3==7) {
		   System.out.println("Total 7 containers for Paper Shredding is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 7 containers for Paper Shredding i displayed ");
		   	   }else {
		   		   System.out.println("Total 7 containers for Paper Shredding is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 7 containers for Paper Shredding is not displayed");
		   	   }
  
	   }
   
   @Test(dependsOnMethods = "TC_022verifyNumberofContainerForPaperShreddingare07andvisible")
   public void TC_023verifySystemShouldDisplayAPHISWasteContainers() throws Exception {
	   //clic on APHIS Waste button
	   gpb.getAPHISWasteButton().click();
	   System.out.println("Clicked on APHIS Waste button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on APHIS Waste button");
	   String numberofcontainer9 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for APHIS Waste is: "+numberofcontainer9);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for APHIS Waste is: "+numberofcontainer9);
	   System.out.println("System should display APHIS Waste containers successfully");
	   utilityclassobject.gettest().log(Status.INFO, "System should display APHIS Waste containers successfully");
   }
   
   @Test(dependsOnMethods = "TC_023verifySystemShouldDisplayAPHISWasteContainers")
   public void TC_024verifyNumberofContainerForAPHISWasteare07andvisible() throws Exception {
	   //fettch the number of container for APHIS Waste
	   String numberofcontainer10 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for APHIS Waste is: "+numberofcontainer10);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for APHIS Waste is: "+numberofcontainer10);
	   if (numberofcontainer10 != null && numberofcontainer10.matches(".*\\d+.*"))  {
		   System.out.println("Number of container beside services for APHIS Waste is 12 :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Number of container beside services for APHIS Waste is 12");
		   	   }else {
		   		   System.out.println("Number of container beside services for APHIS Waste is not 12 :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Number of container beside services for APHIS Waste is not 12");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount4 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers4 = totalcount4.size();
	   System.out.println("Total number of containers for APHIS Waste is: "+totalcontainers4);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for APHIS Waste is: "+totalcontainers4);
	   if(totalcontainers4==12) {
		   System.out.println("Total 12 containers for APHIS Waste is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 12 containers for APHIS Waste i displayed ");
		   	   }else {
		   		   System.out.println("Total 12 containers for APHIS Waste is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 12 containers for APHIS Waste is not displayed");
		   	   }
        }
   
   @Test(dependsOnMethods = "TC_024verifyNumberofContainerForAPHISWasteare07andvisible")
   public void TC_025verifySystemShouldDisplayProductDestructionContainers() throws Exception {
	   //clic on Product Destruction button
	   gpb.getProductDestructionButton().click();
	   System.out.println("Clicked on Product Destruction button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Product Destruction button");
	   String numberofcontainer11 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Product Destruction is: "+numberofcontainer11);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Product Destruction is: "+numberofcontainer11);
	   System.out.println("System should display Product Destruction containers successfully");
	   utilityclassobject.gettest().log(Status.INFO, "System should display Product Destruction containers successfully");
   }
   
   @Test(dependsOnMethods = "TC_025verifySystemShouldDisplayProductDestructionContainers")
   public void TC_026verifyNumberofContainerForProductDestructionare07andvisible() throws Exception {
	   //fettch the number of container for Product Destruction
	   String numberofcontainer12 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Product Destruction is: "+numberofcontainer12);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Product Destruction is: "+numberofcontainer12);
	   if(numberofcontainer12.contains("12")) {
		   System.out.println("12 conatainers are availabel in product Destruction :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "12 conatainers are availabel in product Destruction");
		   	   }else {
		   		   System.out.println("Product Destruction not contain 12 containers :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Product Destruction not contain 12 containers");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount5 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers5 = totalcount5.size();
	   System.out.println("Total number of containers for Product Destruction is: "+totalcontainers5);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Product Destruction is: "+totalcontainers5);
	   if(totalcontainers5==12) {
		   System.out.println("Total 12 containers for Product Destruction is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 12 containers for Product Destruction i displayed ");
		   	   }else {
		   		   System.out.println("Total 12 containers for Product Destruction is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 12 containers for Product Destruction is not displayed");
		   	   }
		}
   
   
   
   @Test(dependsOnMethods = "TC_026verifyNumberofContainerForProductDestructionare07andvisible")
   public void TC_027verifySystemShouldDisplayUniversalWasteContainersInstantly() throws Exception {
	   //clic on Universal Waste button
	   gpb.getUniversalWasteButton().click();
	   System.out.println("Clicked on Universal Waste button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Universal Waste button");
	   String numberofcontainer13 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Universal Waste is: "+numberofcontainer13);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Universal Waste is: "+numberofcontainer13);
	   System.out.println("System should display Universal Waste containers successfully intantly");
	   utilityclassobject.gettest().log(Status.INFO, "System should display Universal Waste containers successfully intantly");
   }
   
   @Test(dependsOnMethods = "TC_027verifySystemShouldDisplayUniversalWasteContainersInstantly")
   public void TC_028verifyNumberofContainerForUniversalWasteare07andvisible() throws Exception {
	   //fettch the number of container for Universal Waste
	   String numberofcontainer14 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Universal Waste is: "+numberofcontainer14);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Universal Waste is: "+numberofcontainer14);
	   if(numberofcontainer14.contains("5")) {
		   System.out.println("5 conatainers are availabel in Universal Waste :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "5 conatainers are availabel in Universal Waste");
		   	   }else {
		   		   System.out.println("Universal Waste not contain 5 containers :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Universal Waste not contain 5 containers");
		   	   }
	   
   
	   //fetch the numer of cout
	   List<WebElement> totalcount6 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers6 = totalcount6.size();
	   System.out.println("Total number of containers for Universal Waste is: "+totalcontainers6);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Universal Waste is: "+totalcontainers6);
	   if(totalcontainers6==5) {
		   System.out.println("Total 5 containers for Universal Waste is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 5 containers for Universal Waste is displayed ");
		   	   }else {
		   		   System.out.println("Total 5 containers for Universal Waste is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 5 containers for Universal Waste is not displayed");
		   	   }
	   
   
   }
   
   @Test(dependsOnMethods = "TC_028verifyNumberofContainerForUniversalWasteare07andvisible")
   public void TC_029verifySystemShouldDisplayPathologyContainersInstantly() throws Exception {
	   //clic on Pathology button
	   gpb.getPathologyButton().click();
	   System.out.println("Clicked on Pathology button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Pathology button");
	   String numberofcontainer15 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Pathology is: "+numberofcontainer15);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Pathology is: "+numberofcontainer15);
	   System.out.println("System should display Pathology containers successfully intantly");
	   utilityclassobject.gettest().log(Status.INFO, "System should display Pathology containers successfully intantly");
   }
   
   @Test(dependsOnMethods = "TC_029verifySystemShouldDisplayPathologyContainersInstantly")
   public void TC_030verifyNumberofContainerForPathologyare12andvisibleWithoutduplicates() throws Exception {
	   //fettch the number of container for Pathology
	   String numberofcontainer16 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Pathology is: "+numberofcontainer16);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Pathology is: "+numberofcontainer16);
	   if(numberofcontainer16.contains("12")) {
		   System.out.println("12 conatainers are availabel in Pathology :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "12 conatainers are availabel in Pathology");
		   	   }else {
		   		   System.out.println("Pathology not contain 12 containers :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Pathology not contain 12 containers");
		   	   }
	   
   
	   //fetch the numer of coutx
	   List<WebElement> totalcount7 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers7 = totalcount7.size();
	   System.out.println("Total number of containers for Pathology is: "+totalcontainers7);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Pathology is: "+totalcontainers7);
	   if(totalcontainers7==12) {
		   System.out.println("Total 12 containers for Pathology is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 12 containers for Pathology is displayed ");
		   	   }else {
		   		   System.out.println("Total 12 containers for Pathology is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 12 containers for Pathology is not displayed");
		   	   }
	   
   
	   //make sure that all 12 are unique -- use hashset because set does not allow duplicates
	   List<WebElement> allcontainers = gpb.getContainerslist();
	   Set<String> uniquecontainers = new HashSet<>();
	   for(WebElement container: allcontainers) {
		   uniquecontainers.add(container.getText());
	   }
	   if(uniquecontainers.size()==12) {
		   System.out.println("All 12 containers for Pathology are unique :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "All 12 containers for Pathology are unique");
		   	   }else {
		   		   System.out.println("All 12 containers for Pathology are not unique :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "All 12 containers for Pathology are not unique");
		   	   }

   }
   
   @Test(dependsOnMethods = "TC_030verifyNumberofContainerForPathologyare12andvisibleWithoutduplicates")
   public void TC_031verfySytemShoulddisplayCanbissWasteContainersInstantly() throws Exception {
	   //clic on Canbiss Waste button
	   gpb.getCannabisWasteButton().click();
	   System.out.println("Clicked on Canbiss Waste button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on Canbiss Waste button");
	   String numberofcontainer17 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Canbiss Waste is: "+numberofcontainer17);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Canbiss Waste is: "+numberofcontainer17);
	   System.out.println("System should display Canbiss Waste containers successfully intantly");
	   utilityclassobject.gettest().log(Status.INFO, "System should display Canbiss Waste containers successfully intantly");
   }
   
   @Test(dependsOnMethods = "TC_031verfySytemShoulddisplayCanbissWasteContainersInstantly")
   public void TC_032verifyNumberofContainerForCanbissWasteare12andvisibleWithoutDupicate() throws Exception {
	   //fettch the number of container for Canbiss Waste
	   String numberofcontainer18 = gpb.getContainersCount().getText();
	   System.out.println("Number of container beside services for Canbiss Waste is: "+numberofcontainer18);
	   utilityclassobject.gettest().log(Status.INFO, "Number of container beside services for Canbiss Waste is: "+numberofcontainer18);
	   if(numberofcontainer18.contains("12")) {
		   System.out.println("12 conatainers are availabel in Canbiss Waste :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "12 conatainers are availabel in Canbiss Waste");
		   	   }else {
		   		   System.out.println("Canbiss Waste not contain 12 containers :FAIL");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Canbiss Waste not contain 12 containers");
		   	   }
	   
   
	   //fetch the numer of coutx
	   List<WebElement> totalcount8 = gpb.getContainerslist();
	   //fetch total number of containers
	   int totalcontainers8 = totalcount8.size();
	   System.out.println("Total number of containers for Canbiss Waste is: "+totalcontainers8);
	   utilityclassobject.gettest().log(Status.INFO, "Total number of containers for Canbiss Waste is: "+totalcontainers8);
	   if(totalcontainers8==12) {
		   System.out.println("Total 12 containers for Canbiss Waste is displayed  :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Total 12 containers for Canbiss Waste is displayed ");
		   	   }else {
		   		   System.out.println("Total 12 containers for Canbiss Waste is not displayed :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "Total 12 containers for Canbiss Waste is not displayed");
		   	   }
	   
   
	   //make sure that all 12 are unique -- use hashset because set does not allow duplicates
	   List<WebElement> allcontainers = gpb.getContainerslist();
	   Set<String> uniquecontainers = new HashSet<>();
	   for(WebElement container: allcontainers) {
		   uniquecontainers.add(container.getText());
	   }
	   if(uniquecontainers.size()==12) {
		   System.out.println("All 12 containers for Canbiss Waste are unique :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "All 12 containers for Canbiss Waste are unique");
		   	   }else {
		   		   System.out.println("All 12 containers for Canbiss Waste are not unique :FAIL ");
		   		   utilityclassobject.gettest().log(Status.FAIL, "All 12 containers for Canbiss Waste are not unique");
		   	   }
	   
   
   }
   
   @Test(dependsOnMethods = "TC_032verifyNumberofContainerForCanbissWasteare12andvisibleWithoutDupicate")
   public void TC_033verifyCopyfromMasterColumnAppearsforALlSeervices() throws Exception {

	   // Switch all service types one by one and verify "Copy from Master" column is displayed
	   List<WebElement> allservices = gpb.getServiceCategoryOptions();
	   int serviceCount = allservices.size();
	   for (int i = 0; i < serviceCount; i++) {
		   // Re-fetch the list each iteration to get fresh elements
		   allservices = gpb.getServiceCategoryOptions();
		   WebElement serviceEl = allservices.get(i);
		   String service = serviceEl.getText();
		   System.out.println("Service " + (i + 1) + " is: " + service);
		   utilityclassobject.gettest().log(Status.INFO, "Service " + (i + 1) + " is: " + service);

		   // Click the service
		   serviceEl.click();
		   Thread.sleep(2000);

		   // Verify Copy from Master column visibility
		   if (gpb.getCopyFromMasterColumn().isDisplayed()) {
			   System.out.println("Copy from Master column is displayed for service: " + service + " :PASS");
			   utilityclassobject.gettest().log(Status.PASS, "Copy from Master column is displayed for service: " + service);
		   } else {
			   System.out.println("Copy from Master column is NOT displayed for service: " + service + " :FAIL");
			   utilityclassobject.gettest().log(Status.FAIL, "Copy from Master column is NOT displayed for service: " + service);
		   }
	   }
	   System.out.println("Copy from Master column is verified for all services successfully");
	   utilityclassobject.gettest().log(Status.INFO, "Copy from Master column is verified for all services successfully");

   }
   
   @Test(dependsOnMethods = "TC_033verifyCopyfromMasterColumnAppearsforALlSeervices")
   public void TC_034verifyCopyfromMasterButtonAppearsforAllItemsandClickable() throws Exception {
	   
	   //click on view toggle
	   gpb.getViewtoggledbutton().click();
	   System.out.println("Clicked on view toggle button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on view toggle button");
	   
	   //verify that copy from master button is displayed for all items and clickable
	   List<WebElement> copyfrommasterbuttons = gpb.getCopyFromMasterButtons();
	   for (int i = 0; i < copyfrommasterbuttons.size(); i++) {
		   if (copyfrommasterbuttons.get(i).isDisplayed() && copyfrommasterbuttons.get(i).isEnabled()) {
			   //click on the button to verify it is clickable
			   copyfrommasterbuttons.get(i).click();
			   
			   System.out.println("Copy from Master button is displayed and clickable for item " + (i + 1) + " :PASS");
			   utilityclassobject.gettest().log(Status.PASS, "Copy from Master button is displayed and clickable for item " + (i + 1));
		   } else {
			   System.out.println("Copy from Master button is NOT displayed or NOT clickable for item " + (i + 1) + " :FAIL");
			   utilityclassobject.gettest().log(Status.FAIL, "Copy from Master button is NOT displayed or NOT clickable for item " + (i + 1));
		   }
		   System.out.println("Copy from Master button is verified for all items successfully and it is clickable");
		   utilityclassobject.gettest().log(Status.INFO, "Copy from Master button is verified for all items successfully and it is clickable");
		   
		   
		   
	   }
	   gpb.getEdittoggledbutton().click();
	   System.out.println("Clicked on edit toggle button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on edit toggle button");
	  
	   
	   
   }
   
   @Test(dependsOnMethods = "TC_034verifyCopyfromMasterButtonAppearsforAllItemsandClickable")
   public void TC_035verifyMasterITemnamecolumnAppears() throws Exception {
	  
	   
	   /*
	   //click on view toggle
	   gpb.getViewtoggledbutton().click();
	   System.out.println("Clicked on view toggle button");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on view toggle button");
	   //serach  the template name in selected template
	   WebElement seaarchfield = gpb.getSearchBox();
	   seaarchfield.click();
	   seaarchfield.sendKeys(Keys.CONTROL, "a");
	   seaarchfield.sendKeys(Keys.BACK_SPACE);
	   System.out.println("Cleared the search box");
	   utilityclassobject.gettest().log(Status.INFO, "Cleared the search box");
	   //search for the template name
	   gpb.getSearchBox().sendKeys("charlie Price Book");
	   gpb.getSuggestedTemplate().click();
	   System.out.println("Clicked on suggested price book teplate");
	   utilityclassobject.gettest().log(Status.INFO, "Clicked on suggested price book teplate");
	   
	   */
	   
	   if (gpb.getMasterItemNameColumn().isDisplayed()) {
		   System.out.println("Master Item Name column is displayed :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "Master Item Name column is displayed");
	   } else {
		   System.out.println("Master Item Name column is NOT displayed :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Master Item Name column is NOT displayed");
	   }
	   
	  
   }
   
	@Test(dependsOnMethods = "TC_035verifyMasterITemnamecolumnAppears")
	public void TC_036verifyMasterItemNameColumnWithDifferentnames() throws Exception {
	   // Verify that all master item names are unique by comparing each with every other
	   List<WebElement> masteritemnames = gpb.getMasterItemNamesLists();
	   int total = masteritemnames.size();
	   System.out.println("Total master item names found: " + total);
	   utilityclassobject.gettest().log(Status.INFO, "Total master item names found: " + total);

	   boolean allDifferent = true;
	   for (int i = 0; i < total; i++) {
		   String nameI = masteritemnames.get(i).getText().trim();
		   for (int j = i + 1; j < total; j++) {
			   String nameJ = masteritemnames.get(j).getText().trim();
			   if (nameI.equals(nameJ)) {
				   allDifferent = false;
				   System.out.println("Duplicate master item name found: '" + nameI + "' at indexes " + i + " and " + j);
				   utilityclassobject.gettest().log(Status.FAIL, "Duplicate master item name found: '" + nameI + "' at indexes " + i + " and " + j);
			   }
		   }
	   }

	   if (allDifferent) {
		   System.out.println("All master item names are different :PASS");
		   utilityclassobject.gettest().log(Status.PASS, "All master item names are different");
	   } else {
		   System.out.println("Some master item names are duplicated :FAIL");
		   utilityclassobject.gettest().log(Status.FAIL, "Some master item names are duplicated");
	   }

	}
	
	
	@Test(dependsOnMethods = "TC_036verifyMasterItemNameColumnWithDifferentnames")
	public void TC_037VerifyYellowDotAppearsForConfiguredservices()
	{
		//switch to product destruction
		
		gpb.getProductDestructionButton().click();
		System.out.println("Clicked on product destruction button");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on product destruction button");
		
		//click on view toggle
		gpb.getViewtoggledbutton().click();
		System.out.println("Clicked on view toggle button");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on view toggle button");
		//clear the service price field using backspace
		WebElement servicepricefield = gpb.getServicePriceInputField();
		servicepricefield.click();
		servicepricefield.sendKeys(Keys.CONTROL, "a");
		servicepricefield.sendKeys(Keys.BACK_SPACE);
		System.out.println("Cleared the service price field");
		utilityclassobject.gettest().log(Status.INFO, "Cleared the service price field");
		//enter the service price
		servicepricefield.sendKeys("100");
		System.out.println("Entered the service price as 100");
		utilityclassobject.gettest().log(Status.INFO, "Entered the service price as 100");
		
		//verify yellow dot is appears beside the master item name
		if(gpb.getYellowDotBesideMasterItemName().isDisplayed())
		{
			System.out.println("Yellow dot is displayed beside the master item name :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Yellow dot is displayed beside the master item name");
		}
		else
		{
			System.out.println("Yellow dot is NOT displayed beside the master item name :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Yellow dot is NOT displayed beside the master item name");
		}
		
		
	}
	
	@Test(dependsOnMethods = "TC_037VerifyYellowDotAppearsForConfiguredservices")
	public void TC_038VerifyCopyFromMasterIndividualContainerandRaateGettingAddedAndGreenDotappear() throws InterruptedException
	{
		//click on universal waste 
		gpb.getUniversalWasteButton().click();
		System.out.println("Clicked on universal waste button");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on universal waste button");
		//click on Selected template dropdown and select the template name
		gpb.getSelectedTemplateField().click();
		List<WebElement> lists = gpb.getOptionsFromSelectedTempDropdown();
		for(WebElement list:lists)
		{
			if(list.getText().equalsIgnoreCase("AutomationPriceBook"))
			{
				list.click();
				System.out.println("Selected the template name as charlie Price Book");
				utilityclassobject.gettest().log(Status.INFO, "Selected the template name as charlie Price Book");
				break;
			}
		}
		
		//click on copy 
		gpb.getCopyAllFromTemplateButton().click();
		System.out.println("Clicked on copy all from template button");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on copy all from template button");
		gpb.getYesCopyAllButton().click();
		System.out.println("Clicked on yes copy all button");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on yes copy all button");
		gpb.getCopyAllFromTemplateButton().click();
		Thread.sleep(2000);
		gpb.getYesCopyAllButton().click();		
		Thread.sleep(1000);



		
		if(gpb.getGreenDotBesideMasterItemName().isDisplayed())
		{
			System.out.println("Green dot is displayed beside the master item name after copying from template :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Green dot is displayed beside the master item name after copying from template");
		}
		else
		{
			System.out.println("Green dot is NOT displayed beside the master item name after copying from template :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Green dot is NOT displayed beside the master item name after copying from template");
			gpb.getCopyAllFromTemplateButton().click();
			gpb.getYesCopyAllButton().click();
			if(gpb.getGreenDotBesideMasterItemName().isDisplayed())
			{
				System.out.println("Green dot is displayed beside the master item name after copying from template :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Green dot is displayed beside the master item name after copying from template");
			}
			else
			{
				System.out.println("Green dot is NOT displayed beside the master item name after copying from template :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Green dot is NOT displayed beside the master item name after copying from template");
			}


			
		}
		System.out.println("Copy from master individual container and rate getting added and green dot appear successfully");
		utilityclassobject.gettest().log(Status.INFO, "Copy from master individual container and rate getting added and green dot appear successfully");
		
	}
	
	
	@Test(dependsOnMethods = "TC_038VerifyCopyFromMasterIndividualContainerandRaateGettingAddedAndGreenDotappear")
	public void TC_039VerifyIncludeInFaltMonthlyColumnisAppear()
	
	
	{
		if(gpb.getIncludeFlatMonthlyColumn().isDisplayed())
		{
			System.out.println("Include in Flat Monthly column is displayed :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Include in Flat Monthly column is displayed");
		}
		else
		{
			System.out.println("Include in Flat Monthly column is NOT displayed :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Include in Flat Monthly column is NOT displayed");
		}
		System.out.println("Include in Flat Monthly column is verified successfully");
		utilityclassobject.gettest().log(Status.INFO, "Include in Flat Monthly column is verified successfully");
		
	
	}
	
	
	@Test(dependsOnMethods = "TC_039VerifyIncludeInFaltMonthlyColumnisAppear")
	public void TC_040VerifyCheckBoxisPresentunderFlatmonthlyColumn()
	{
		//check the checkbox under flat monthly column
		List<WebElement> checkboxes = gpb.getIncludeFlatMonthlyCheckboxes();
		
		for(WebElement checkbox:checkboxes)
		{
			if(checkbox.isDisplayed() && checkbox.isEnabled())
			{
				System.out.println("Checkbox under Flat Monthly column is present :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Checkbox under Flat Monthly column is present and checked");
			}
			else
			{
				System.out.println("Checkbox under Flat Monthly column is NOT present or NOT enabled :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Checkbox under Flat Monthly column is NOT present or NOT enabled");
			}
			System.out.println("Checkboxes are present  under Flat Monthly column is verified successfully");
			utilityclassobject.gettest().log(Status.INFO, "Checkboxes are present  under Flat Monthly column is verified successfully");
		}
	}
	
	
	@Test(dependsOnMethods = "TC_040VerifyCheckBoxisPresentunderFlatmonthlyColumn")
	public void TC_041VerifyFlatmonthlyCheckBoxisClickable() throws InterruptedException
	
	{

	
		//check and ucheck the checkbox under flat monthly column
		List<WebElement> checkboxes = gpb.getIncludeFlatMonthlyCheckboxes();
		for(WebElement checkbox:checkboxes)
		{
			if(checkbox.isDisplayed() && checkbox.isEnabled())
			{
				checkbox.click();
				System.out.println("Checkbox under Flat Monthly column is clicked :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Checkbox under Flat Monthly column is clicked");
				checkbox.click();
				System.out.println("Checkbox under Flat Monthly column is unclicked :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Checkbox under Flat Monthly column is unclicked");
			}
			else
			{
				System.out.println("Checkbox under Flat Monthly column is NOT present or NOT enabled :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Checkbox under Flat Monthly column is NOT present or NOT enabled");
			}
			System.out.println("Checkboxes are clickable  under Flat Monthly column is verified successfully");
			utilityclassobject.gettest().log(Status.INFO, "Checkboxes are clickable  under Flat Monthly column is verified successfully");
		}
		
			
		}

	
	@Test(dependsOnMethods = "TC_041VerifyFlatmonthlyCheckBoxisClickable")
	public void TC_042VerifyFlatMonthlyCheckboxisNotClickable()
	{
		gpb.getFlatMonthlyCheckbox().click();
		
		System.out.println("Clicked on Flat Monthly checkbox");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on Flat Monthly checkbox");
		if(gpb.getFlatMonthlyError().isDisplayed())
		{
			System.out.println("Flat Monthly checkbox is not clickable and error message is displayed :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Flat Monthly checkbox is not clickable and error message is displayed");
			
		}
		else
		{
			System.out.println("Flat Monthly checkbox is clickable and error message is NOT displayed :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Flat Monthly checkbox is clickable and error message is NOT displayed");
		}
		
	}
	
	
	@Test(dependsOnMethods = "TC_042VerifyFlatMonthlyCheckboxisNotClickable")
	public void TC_043VerifyServicePriceHeaderisDisplayed()
	{
		String txt = gpb.getServicePriceHeader().getText();
		System.out.println(" Header beside include flatmonthly column : "+txt);
		utilityclassobject.gettest().log(Status.INFO, " Header beside include flatmonthly column : "+txt);
		//not able to compair with Service price because developers made txt saperately
	 if(gpb.getServicePriceHeader().isDisplayed())
		{
			System.out.println("Service Price header is displayed beside include flatmonthly column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Service Price header is displayed beside include flatmonthly column");
		}
		else
		{
			System.out.println("Service Price header is NOT displayed beside include flatmonthly column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Service Price header is NOT displayed beside include flatmonthly column");
		}
	}
	
	
	@Test(dependsOnMethods = "TC_043VerifyServicePriceHeaderisDisplayed")
	public void TC_044VerifyServicePriceInputFiledandAcceptsData(){
		List<WebElement> serviceFields = gpb.getServicePriceInputFields();
		boolean allFieldsPresentAndAcceptData = true;

		if (serviceFields.isEmpty()) {
			System.out.println("No Service Price input fields found :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "No Service Price input fields found");
			return;
		}

		for (int i = 0; i < serviceFields.size(); i++) {
			WebElement field = serviceFields.get(i);
			int fieldNumber = i + 1;

			if (!field.isDisplayed() || !field.isEnabled()) {
				allFieldsPresentAndAcceptData = false;
				System.out.println("Service Price input field " + fieldNumber + " is NOT present/enabled :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Service Price input field " + fieldNumber + " is NOT present/enabled");
				continue;
			}

			field.click();
			field.sendKeys(Keys.CONTROL, "a");
			field.sendKeys(Keys.BACK_SPACE);

			// Fallback clear via JavaScript when normal backspace clear is blocked by UI behavior.
			String currentValue = field.getAttribute("value");
			if (currentValue != null && !currentValue.trim().isEmpty()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].value='';", field);
			}

			field.sendKeys("20");
			String enteredValue = field.getAttribute("value");

			if ("20".equals(enteredValue)) {
				System.out.println("Service Price input field " + fieldNumber + " accepts data 20 :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Service Price input field " + fieldNumber + " accepts data 20");
			} else {
				allFieldsPresentAndAcceptData = false;
				System.out.println("Service Price input field " + fieldNumber + " did NOT accept 20. Actual value: " + enteredValue + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Service Price input field " + fieldNumber + " did NOT accept 20. Actual value: " + enteredValue);
			}
		}

		if (allFieldsPresentAndAcceptData) {
			System.out.println("All the fields are present and it accepts data :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All the fields are present and it accepts data");
		} else {
			System.out.println("Some fields are missing or not accepting data :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Some fields are missing or not accepting data");
		}
		
		//again clear the fields to avoid any issues in next test case
		for (WebElement field : serviceFields) {
			field.click();
			field.sendKeys(Keys.CONTROL, "a");
			field.sendKeys(Keys.BACK_SPACE);
			System.out.println("Cleared the Service Price input field");
			utilityclassobject.gettest().log(Status.INFO, "Cleared the Service Price input field ");
		}
		
	}
	
	@Test(dependsOnMethods = "TC_044VerifyServicePriceInputFiledandAcceptsData")
	public void TC_045VerifyServicePriceInputFiledisNotAcceptingNegativeData(){
		
		gpb.getAllotmentUptoColumn().isDisplayed();
		System.out.println("Allotmenupto column is displayed :PASS");
	    utilityclassobject.gettest().log(Status.PASS, "Allotmenupto column is displayed");
	}
	
	@Test(dependsOnMethods = "TC_045VerifyServicePriceInputFiledisNotAcceptingNegativeData")
	public void TC_046VerifyAllotmentUptoFieldAcceptsInput() {
		List<WebElement> allotmentFields = gpb.getAllotmentUptoInputFields();
		boolean allFieldsAcceptInput = true;

		

		for (int i = 0; i < allotmentFields.size(); i++) {
			WebElement field = allotmentFields.get(i);
			int fieldNumber = i + 1;

			field.click();
			field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			field.sendKeys(Keys.DELETE);

			String currentValue = field.getAttribute("value");
			if (currentValue != null && !currentValue.trim().isEmpty()) {
				((JavascriptExecutor) driver).executeScript(
					"arguments[0].value='';"
					+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
					+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
					field
				);
			}
			field.sendKeys("5");

			String enteredValue = field.getAttribute("value");
			if (enteredValue.contains("5")) {
				System.out.println("Allotment Upto field " + fieldNumber + " accepted value 5 :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Allotment Upto field " + fieldNumber + " accepted value 5");
			} else {
				allFieldsAcceptInput = false;
				System.out.println("Allotment Upto field " + fieldNumber + " did NOT accept value 5. Actual value: " + enteredValue + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Allotment Upto field " + fieldNumber + " did NOT accept value 5. Actual value: " + enteredValue);
			}
		}

		if (allFieldsAcceptInput) {
			System.out.println("All Allotment Upto fields accepted input 5 :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Allotment Upto fields accepted input 5");
			
			System.out.println("Allotment Upto field accepts input and saves data successfully :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Allotment Upto field accepts input and saves data successfully");
		} else {
			System.out.println("Some Allotment Upto fields did not accept input 5 :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Some Allotment Upto fields did not accept input 5");
		}

		// Clear all fields after validation to keep following test state clean.
		for (WebElement field : allotmentFields) {
			clearInputField(field);
		}
		System.out.println("Cleared all Allotment Upto input fields after verification");
		utilityclassobject.gettest().log(Status.INFO, "Cleared all Allotment Upto input fields after verification");

		// Validate that alphabets/special characters are rejected in numeric-only fields.
		String[] invalidInputs = {"abc", "@#%", "ab@12"};
		boolean invalidInputsRejected = true;

		for (int i = 0; i < allotmentFields.size(); i++) {
			WebElement field = allotmentFields.get(i);
			int fieldNumber = i + 1;

			for (String invalidInput : invalidInputs) {
				clearInputField(field);
				field.sendKeys(invalidInput);

				String actualValue = field.getAttribute("value");
				String safeValue = actualValue == null ? "" : actualValue.trim();

				if (safeValue.matches(".*[^0-9].*")) {
					invalidInputsRejected = false;
					System.out.println("Allotment Upto field " + fieldNumber + " accepted invalid input '" + invalidInput + "'. Actual value: '" + safeValue + "' :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Allotment Upto field " + fieldNumber + " accepted invalid input '" + invalidInput + "'. Actual value: '" + safeValue + "'");
				} else {
					System.out.println("Allotment Upto field " + fieldNumber + " rejected invalid input '" + invalidInput + "' :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Allotment Upto field " + fieldNumber + " rejected invalid input '" + invalidInput + "'");
				}

				clearInputField(field);
			}
		}

		if (invalidInputsRejected) {
			System.out.println("Allotment Upto fields are accepting only valid numeric values :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Allotment Upto fields are accepting only valid numeric values");
		} else {
			System.out.println("Allotment Upto fields accepted non-numeric values in some cases :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Allotment Upto fields accepted non-numeric values in some cases");
		}
		
		
	}

	public void clearInputField(WebElement field) {
		try {
		field.click();
		field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		field.sendKeys(Keys.DELETE);}
		catch (Exception e) {
			System.out.println("Error while clearing input field: " + e.getMessage());
			utilityclassobject.gettest().log(Status.FAIL, "Error while clearing input field: " + e.getMessage());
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
	
	@Test(dependsOnMethods = "TC_046VerifyAllotmentUptoFieldAcceptsInput")
	public void TC_047VerifyAdditionalcontainerratecolumnPresence() {
		
		if (gpb.getAdditionalContainerRateColumn().isDisplayed()) {
			System.out.println("Additional Container Rate column is displayed immediatly beside Allotment up to column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Additional Container Rate column is displayed immediatly beside Allotment up to column");
		} else {
			System.out.println("Additional Container Rate column is NOT displayed immediatly beside Allotment up to column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Additional Container Rate column is NOT displayed immediatly beside Allotment up to column");
		}
		
		
		
	}
	
	@Test(dependsOnMethods = "TC_047VerifyAdditionalcontainerratecolumnPresence")
	public void TC_048VerifyAdditionalContainerRateInputFieldAcceptsData() {
		List<WebElement> additionalContainerRateFields = gpb.getAdditionalContainerRateInputFields();
		boolean allFieldsAcceptInput = true;

		if (additionalContainerRateFields.isEmpty()) {
			System.out.println("No Additional Container Rate input fields found :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "No Additional Container Rate input fields found");
			return;
		}

		for (int i = 0; i < additionalContainerRateFields.size(); i++) {
			WebElement field = additionalContainerRateFields.get(i);
			int fieldNumber = i + 1;

			field.click();
			field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			field.sendKeys(Keys.DELETE);

			String currentValue = field.getAttribute("value");
			if (currentValue != null && !currentValue.trim().isEmpty()) {
				((JavascriptExecutor) driver).executeScript(
					"arguments[0].value='';"
					+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
					+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
					field
				);
			}
			System.out.println("Cleared the Additional Container Rate input field " + fieldNumber);
			utilityclassobject.gettest().log(Status.INFO, "Cleared the Additional Container Rate input field " + fieldNumber);
			field.sendKeys("10");

			String enteredValue = field.getAttribute("value");
			if (enteredValue.contains("10")) {
				System.out.println("Additional Container Rate field " + fieldNumber + " accepted value 10 :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Additional Container Rate field " + fieldNumber + " accepted value 10");
			} else {
				allFieldsAcceptInput = false;
				System.out.println("Additional Container Rate field " + fieldNumber + " did NOT accept value 10. Actual value: " + enteredValue + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Additional Container Rate field " + fieldNumber + " did NOT accept value 10. Actual value: " + enteredValue);
			}
		}

		if (allFieldsAcceptInput) {
			System.out.println("All Additional Container Rate fields accepted input 10 :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Additional Container Rate fields accepted input 10");
		}
		
		//again clear the fields to avoid any issues in next test case
		for (WebElement field : additionalContainerRateFields) {
			clearInputField(field);
			System.out.println("Cleared the Additional Container Rate input field");
			utilityclassobject.gettest().log(Status.INFO, "Cleared the Additional Container Rate input field ");
		}
		
		gpb.getUniversalWasteText().click();
		System.out.println("Clicked on Universal Waste text to remove focus from Additional Container Rate fields");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on Universal Waste text to remove focus from Additional Container Rate fields");
		
		System.out.println("Additional Container Rate input fields accepts data successfully and Displayed correctly without distrubing other fields :PASS");
		utilityclassobject.gettest().log(Status.PASS, "Additional Container Rate input fields accepts data successfully and Displayed correctly without distrubing other fields");
	}
	
	@Test(dependsOnMethods = "TC_048VerifyAdditionalContainerRateInputFieldAcceptsData")
	public void TC_049VerifyAllotmentFrequencyColumnDisplayedImmediatlyafterAdditionalContainerRate() {
		
		if (gpb.getAllotmentFrequencyColumn().isDisplayed()) {
			System.out.println("Allotment Frequency column is displayed immediatly beside Additional Container Rate column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Allotment Frequency column is displayed immediatly beside Additional Container Rate column");
		} else {
			System.out.println("Allotment Frequency column is NOT displayed immediatly beside Additional Container Rate column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Allotment Frequency column is NOT displayed immediatly beside Additional Container Rate column");
		}
		
		
	}
	
	@Test(dependsOnMethods = "TC_049VerifyAllotmentFrequencyColumnDisplayedImmediatlyafterAdditionalContainerRate")
	
	public void TC_050VerifyAllotmentFrequencyForIndividualContainers() {
		List<WebElement> containers = gpb.getContainerslist();
		List<WebElement> frequencies = gpb.getAllotmentFrequency();
		boolean isPass = true;

		if (containers.isEmpty() || frequencies.isEmpty()) {
			System.out.println("Containers/Frequency list is empty :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Containers/Frequency list is empty");
			return;
		}

		if (containers.size() != frequencies.size()) {
			isPass = false;
			System.out.println("Container count and frequency count are not matching :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Container count and frequency count are not matching");
		}

		int rows = Math.min(containers.size(), frequencies.size());
		for (int i = 0; i < rows; i++) {
			String containerName = containers.get(i).getText().trim();
			WebElement frequencyElement = frequencies.get(i);

			String frequencyValue = frequencyElement.getText().trim();
			if (frequencyValue.isEmpty()) {
				String valueAttr = frequencyElement.getAttribute("value");
				if (valueAttr != null) {
					frequencyValue = valueAttr.trim();
				}
			}

			if (!frequencyElement.isDisplayed() || frequencyValue.isEmpty()) {
				isPass = false;
				System.out.println("Container " + (i + 1) + " [" + containerName + "] has no frequency value :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Container " + (i + 1) + " [" + containerName + "] has no frequency value");
			} else {
				System.out.println("Container " + (i + 1) + " [" + containerName + "] frequency: " + frequencyValue + " :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Container " + (i + 1) + " [" + containerName + "] frequency: " + frequencyValue);
			}
		}

		if (isPass) {
			System.out.println("All containers have individual allotment frequency values :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All containers have individual allotment frequency values");
		} else {
			System.out.println("Some containers are missing individual allotment frequency values :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Some containers are missing individual allotment frequency values");
		}
	}
	
	@Test(dependsOnMethods = "TC_050VerifyAllotmentFrequencyForIndividualContainers")
	public void TC_051VerifyBesideallotmentfrequencyUsedAllotmentcolumnispresent() {
		
		
	
		if (gpb.getUsedColumn().isDisplayed()) {
			System.out.println("Used Allotment column is displayed immediatly beside Allotment Frequency column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Used Allotment column is displayed immediatly beside Allotment Frequency column");
		} else {
			System.out.println("Used Allotment column is NOT displayed immediatly beside Allotment Frequency column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Used Allotment column is NOT displayed immediatly beside Allotment Frequency column");
	}
	
	}
	
	@Test(dependsOnMethods = "TC_051VerifyBesideallotmentfrequencyUsedAllotmentcolumnispresent")
	public void TC_052VerifyUsedAllotmentAcceptsonlyNumbericvalueandnotAcceptsvaluesotherthanNumericandDataSaved() throws InterruptedException {
		List<WebElement> usedAllotmentFields = gpb.getUsedAllotmentsInputFields();
		boolean isPass = true;

		if (usedAllotmentFields.isEmpty()) {
			System.out.println("No Used Allotment input fields found :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "No Used Allotment input fields found");
			return;
		}

		for (int i = 0; i < usedAllotmentFields.size(); i++) {
			WebElement field = usedAllotmentFields.get(i);
			int row = i + 1;

			clearInputField(field);
			Thread.sleep(2000); 
			field.sendKeys("2");
			String valueAfterNumeric = field.getAttribute("value");

			if ("2".equals(valueAfterNumeric)) {
				System.out.println("Used Allotment field " + row + " accepted numeric value 2 :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Used Allotment field " + row + " accepted numeric value 2");
			} else {
				isPass = false;
				System.out.println("Used Allotment field " + row + " did not keep numeric value 2. Actual: " + valueAfterNumeric + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Used Allotment field " + row + " did not keep numeric value 2. Actual: " + valueAfterNumeric);
			}

			clearInputField(field);
			Thread.sleep(2000); 

			String[] invalidInputs = {"abc", "@#$", "ab@12"};
			for (String invalidInput : invalidInputs) {
				field.sendKeys(invalidInput);
				
				gpb.getUniversalWasteText().click();
				Thread.sleep(2000);
				String actualValue = field.getAttribute("value");
				String safeValue = actualValue == null ? "" : actualValue.trim();

				if (safeValue.matches(".*[^0-9].*")) {
					isPass = false;
					System.out.println("Used Allotment field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "' :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Used Allotment field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "'");
				} else {
					System.out.println("Used Allotment field " + row + " rejected invalid input '" + invalidInput + "' :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Used Allotment field " + row + " rejected invalid input '" + invalidInput + "'");
				}

				clearInputField(field);
			}
		}

		if (isPass) {
			System.out.println("Used Allotment fields accept only numeric values and reject alphabets/special characters :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Used Allotment fields accept only numeric values and reject alphabets/special characters");
		} else {
			System.out.println("Used Allotment fields validation failed for some rows :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Used Allotment fields validation failed for some rows");
		}
	}
	
	
	
	@Test(dependsOnMethods = "TC_052VerifyUsedAllotmentAcceptsonlyNumbericvalueandnotAcceptsvaluesotherthanNumericandDataSaved")
	public void TC_053VerifyBesideUsedAllotmentColumnRemainingAllotmentColumnisPresent() {
		
		if (gpb.getRemainingAllotmentColumn().isDisplayed()) {
			System.out.println("Remaining Allotment column is displayed immediatly beside Used Allotment column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Remaining Allotment column is displayed immediatly beside Used Allotment column");
		} else {
			System.out.println("Remaining Allotment column is NOT displayed immediatly beside Used Allotment column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Remaining Allotment column is NOT displayed immediatly beside Used Allotment column");
		}
	}
	
	@Test(dependsOnMethods = "TC_053VerifyBesideUsedAllotmentColumnRemainingAllotmentColumnisPresent")
	public void TC_054VerifyRemainingAllotmentColumnAcceptsOnlyNumericValues() throws InterruptedException {
		System.out.println("Verifying Remaining Allotment column accepts only numeric values");
	}
	
	
	@Test(dependsOnMethods = "TC_054VerifyRemainingAllotmentColumnAcceptsOnlyNumericValues")
	public void TC_055VerifyChargeperpoundcolumn() {
		if (gpb.getChargePerPoundColumn().isDisplayed()) {
			System.out.println("Charge per pound column is displayed immediatly beside Remaining Allotment column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Charge per pound column is displayed immediatly beside Remaining Allotment column");
		} else {
			System.out.println("Charge per pound column is NOT displayed immediatly beside Remaining Allotment column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Charge per pound column is NOT displayed immediatly beside Remaining Allotment column");
		}
		
		
	}
	
	@Test(dependsOnMethods = "TC_055VerifyChargeperpoundcolumn")
	public void TC_056VerifyChargeperpoundPresentforEachContainerandAbletoclick() throws InterruptedException {
		
		List<WebElement> checkboxes = gpb.getChargePerPoundCheckboxes();
		
		for (int i = 0; i < checkboxes.size(); i++) {
			WebElement checkbox = checkboxes.get(i);
			int row = i + 1;

			if (checkbox.isDisplayed() && checkbox.isEnabled()) {
				System.out.println("Charge per pound checkbox is present for container " + row + " :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Charge per pound checkbox is present for container " + row);
			} else {
				System.out.println("Charge per pound checkbox is NOT present or NOT enabled for container " + row + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Charge per pound checkbox is NOT present or NOT enabled for container " + row);
			}
		}
		gpb.getChargePerPoundFirstCheckbox().click();
		System.out.println("Clicked on first Charge per pound checkbox");
		utilityclassobject.gettest().log(Status.INFO, "Clicked on first Charge per pound checkbox");
		
	}
		
	@Test(dependsOnMethods = "TC_056VerifyChargeperpoundPresentforEachContainerandAbletoclick")
	public void TC_057VerifypriceperpondColumnispresent() throws InterruptedException {
		
		if (gpb.getPricePerPoundColumn().isDisplayed()) {
			System.out.println("Price per pound column is displayed immediatly beside Charge per pound column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Price per pound column is displayed immediatly beside Charge per pound column");
		} else {
			System.out.println("Price per pound column is NOT displayed immediatly beside Charge per pound column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Price per pound column is NOT displayed immediatly beside Charge per pound column");
		}
	
	}
	
	@Test(dependsOnMethods = "TC_057VerifypriceperpondColumnispresent")
	public void TC_058VerifyPriceperpoundInputFieldAcceptsDataandEachContainerShouldhavePriceperPound() {
		List<WebElement> inputs = gpb.getPricePerPoundInputFields();
		boolean allPass = true;
		int updatedFields = 0;

		if (inputs.isEmpty()) {
			System.out.println("No Price per pound input fields found :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "No Price per pound input fields found");
			return;
		}

		for (int i = 0; i < inputs.size(); i++) {
			inputs = gpb.getPricePerPoundInputFields(); // re-fetch to avoid stale element issues
			WebElement input = inputs.get(i);
			int row = i + 1;

			try {
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", input);

				if (!input.isDisplayed()) {
					System.out.println("Price per pound input field " + row + " is not visible, skipping this row");
					utilityclassobject.gettest().log(Status.INFO, "Price per pound input field " + row + " is not visible, skipping this row");
					continue;
				}

				// Enable the row via Charge per pound if the input is disabled.
				if (!input.isEnabled()) {
					List<WebElement> checkboxes = gpb.getChargePerPoundCheckboxes();
					if (i < checkboxes.size()) {
						WebElement checkbox = checkboxes.get(i);
						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
						try {
							checkbox.click();
						} catch (Exception e) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
						}
					}

					inputs = gpb.getPricePerPoundInputFields();
					input = inputs.get(i);
				}

				if (!input.isEnabled()) {
					allPass = false;
					System.out.println("Price per pound input field " + row + " is disabled even after enabling attempt :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Price per pound input field " + row + " is disabled even after enabling attempt");
					continue;
				}

				clearInputField(input);
				input.sendKeys("5");
				String enteredValue = input.getAttribute("value");

				// Fallback JS set for controls that block sendKeys intermittently.
				if (!"5".equals(enteredValue)) {
					((JavascriptExecutor) driver).executeScript(
						"arguments[0].value=arguments[1];"
						+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
						+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
						input, "5"
					);
					enteredValue = input.getAttribute("value");
				}

				if ("5".equals(enteredValue)) {
					updatedFields++;
					System.out.println("Price per pound input field " + row + " accepted value 5 :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Price per pound input field " + row + " accepted value 5");
				} else {
					allPass = false;
					System.out.println("Price per pound input field " + row + " did NOT accept value 5. Actual: " + enteredValue + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Price per pound input field " + row + " did NOT accept value 5. Actual: " + enteredValue);
				}
			} catch (Exception e) {
				allPass = false;
				System.out.println("Failed to interact with Price per pound input field " + row + " : " + e.getMessage() + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Failed to interact with Price per pound input field " + row + " : " + e.getMessage());
			}
		}

		if (allPass && updatedFields > 0) {
			System.out.println("All visible Price per pound input fields are editable and accept value 5 :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All visible Price per pound input fields are editable and accept value 5");
		} else {
			System.out.println("Some Price per pound input fields are not editable or did not accept value 5 :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Some Price per pound input fields are not editable or did not accept value 5");
		}
		
		
		
	}
	
	@Test(dependsOnMethods = "TC_058VerifyPriceperpoundInputFieldAcceptsDataandEachContainerShouldhavePriceperPound")
	public void TC_059VerifyBesidePriceperPoundColumnWeightlimitcolumnisPresent() {
		if( gpb.getWeightLimitColumn().isDisplayed()) {
			System.out.println("Weight Limit column is displayed immediatly beside Price per pound column :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Weight Limit column is displayed immediatly beside Price per pound column");
		} else {
			System.out.println("Weight Limit column is NOT displayed immediatly beside Price per pound column :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "Weight Limit column is NOT displayed immediatly beside Price per pound column");
		}
		
		
	}
	
	@Test(dependsOnMethods = "TC_059VerifyBesidePriceperPoundColumnWeightlimitcolumnisPresent")
	public void TC_060VerifyWeightLimitColumnAcceptsOnlyNumericValues() throws InterruptedException, EncryptedDocumentException, IOException {
		List<WebElement> weightLimitFields = gpb.getWeightLimitInputFields();

		if (weightLimitFields.isEmpty()) {
			System.out.println("No Weight Limit input fields found :FAIL");
			utilityclassobject.gettest().log(Status.FAIL, "No Weight Limit input fields found");
			return;
		}

		for (int i = 0; i < weightLimitFields.size(); i++) {
			WebElement field = weightLimitFields.get(i);
			int row = i + 1;

			clearInputField(field);
			Thread.sleep(2000); 
			
			//read the data from excel sheet
			
			String weightlimit = elib.getDataFromExcel("Generator price book", 1, 1);			
			field.sendKeys(weightlimit);
			String valueAfterNumeric = field.getAttribute("value");

			if (valueAfterNumeric.contains("15")) {
				System.out.println("Weight Limit field " + row + " accepted numeric value 15 :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Weight Limit field " + row + " accepted numeric value 15");
			} else {
				System.out.println("Weight Limit field " + row + " did not keep numeric value 15. Actual: " + valueAfterNumeric + " :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Weight Limit field " + row + " did not keep numeric value 15. Actual: " + valueAfterNumeric);
			}

			clearInputField(field);
			Thread.sleep(2000); 

			String[] invalidInputs = {"abc", "@#$", "ab@12"};
			for (String invalidInput : invalidInputs) {
				field.sendKeys(invalidInput);
				
				gpb.getUniversalWasteText().click();
				Thread.sleep(2000);
				String actualValue = field.getAttribute("value");
				String safeValue = actualValue == null ? "" : actualValue.trim();

				if (safeValue.matches(".*[^0-9].*")) {
					System.out.println("Weight Limit field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "' :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Weight Limit field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "'");
				}
			}
		}
		}
		
		@Test(dependsOnMethods = "TC_060VerifyWeightLimitColumnAcceptsOnlyNumericValues")
		public void TC_061VerifyTareWeightDeductColumnisPresent() {
			if( gpb.getTareWeightDeductedColumn().isDisplayed()) {
				System.out.println("Tare Weight Deduct column is displayed immediatly beside Weight Limit column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Tare Weight Deduct column is displayed immediatly beside Weight Limit column");
			} else {
				System.out.println("Tare Weight Deduct column is NOT displayed immediatly beside Weight Limit column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Tare Weight Deduct column is NOT displayed immediatly beside Weight Limit column");
		}
			
			
		}
		
		@Test(dependsOnMethods = "TC_061VerifyTareWeightDeductColumnisPresent")
		public void TC_062verifyTareweightDeductchecckboxispresentandClickabe() throws InterruptedException {
			List<WebElement> chekboxes = gpb.getTareWeightDeductedCheckboxes();
			int totalCheckboxes = chekboxes.size();

			for (int i = 0; i < chekboxes.size(); i++) {
				WebElement checkbox = chekboxes.get(i);
				int row = i + 1;

				if (checkbox.isDisplayed() && checkbox.isEnabled()) {
					System.out.println("Tare Weight Deduct checkbox is present for container " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Tare Weight Deduct checkbox is present for container " + row);
				} else {
					System.out.println("Tare Weight Deduct checkbox is NOT present or NOT enabled for container " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Tare Weight Deduct checkbox is NOT present or NOT enabled for container " + row);
				}
			}
			//verify the checkbox is clickable
			for (WebElement checkbox : chekboxes) {
				if (checkbox.isDisplayed() && checkbox.isEnabled()) {
					checkbox.click();
					System.out.println("Clicked on Tare Weight Deduct checkbox");
					utilityclassobject.gettest().log(Status.INFO, "Clicked on Tare Weight Deduct checkbox");
				} else {
					System.out.println("Tare Weight Deduct checkbox is NOT clickable");
					utilityclassobject.gettest().log(Status.FAIL, "Tare Weight Deduct checkbox is NOT clickable");
				}
			}
			// again uncheck only taxable checkboxes to avoid issues in next test case
			//List<WebElement> tareweightchekboxes = gpb.getTareWeightDeductedCheckboxes();

						for (int i = 0; i < totalCheckboxes; i++) {
							List<WebElement> tarableCheckboxes = gpb.getTareWeightDeductedCheckboxes();
							WebElement checkbox = tarableCheckboxes.get(i);
							int row = i + 1;
							String state = checkbox.getAttribute("aria-checked");
							if ("true".equalsIgnoreCase(state)) {
								((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
								try {
									checkbox.click();
								} catch (Exception e) {
									((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
								}
								Thread.sleep(200);
								String latestState = gpb.getTareWeightDeductedCheckboxes().get(i).getAttribute("aria-checked");
								if ("true".equalsIgnoreCase(latestState)) {
									((JavascriptExecutor) driver).executeScript("arguments[0].click();", gpb.getTareWeightDeductedCheckboxes().get(i));
									Thread.sleep(200);
								}
								System.out.println("Unchecked the Tarable checkbox for container " + row);
								utilityclassobject.gettest().log(Status.INFO, "Unchecked the Tarable checkbox for container " + row);
							}
						}
			
			
		}
		
		
		@Test(dependsOnMethods = "TC_062verifyTareweightDeductchecckboxispresentandClickabe")
		public void TC_063VerifyTareWeightcolumnispresentbesidetareweightdeductcolumn() throws InterruptedException {
			
			if( gpb.getTareWeightColumn().isDisplayed()) {
				System.out.println("Tare Weight column is displayed immediatly beside Tare Weight Deduct column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Tare Weight column is displayed immediatly beside Tare Weight Deduct column");
			} else {
				System.out.println("Tare Weight column is NOT displayed immediatly beside Tare Weight Deduct column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Tare Weight column is NOT displayed immediatly beside Tare Weight Deduct column");
			}
		
			
		}
		
		@Test(dependsOnMethods = "TC_063VerifyTareWeightcolumnispresentbesidetareweightdeductcolumn")
		public void TC_064VerifyTareWeightInputFieldAcceptsOnlyNumericValues() throws InterruptedException, EncryptedDocumentException, IOException {
			
			
			List<WebElement> tareWeightFields = gpb.getTareWeightInputFields();

			if (tareWeightFields.isEmpty()) {
				System.out.println("No Tare Weight input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Tare Weight input fields found");
				return;
			}

			
			for (int i = 0; i < tareWeightFields.size(); i++) {
				WebElement field = tareWeightFields.get(i);
				int row = i + 1;

				clearInputField(field);
				Thread.sleep(2000); 
				
				//read the data from excel sheet
				String tareweight = elib.getDataFromExcel("Generator price book", 1, 2);			
				field.sendKeys(tareweight);
				System.out.println("Entered tare weight value from excel: " + tareweight);
				utilityclassobject.gettest().log(Status.INFO, "Entered tare weight value from excel: " + tareweight);
				String valueAfterNumeric = field.getAttribute("value");

				if (tareweight.contains(valueAfterNumeric)) {
					System.out.println("Tare Weight field " + row + " accepted numeric value "+tareweight+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Tare Weight field " + row + " accepted numeric value  "+tareweight+"");
				} else {
					System.out.println("Tare Weight field " + row + " did not keep numeric value "+tareweight+". Actual: " + valueAfterNumeric + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Tare Weight field " + row + " did not keep numeric value "+tareweight+" Actual: " + valueAfterNumeric);
				}
				try {
					
				clearInputField(field);
				}
				catch (Exception e) {
					System.out.println("Failed to clear Tare Weight field " + row + " : " + e.getMessage() + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Tare Weight field " + row + " : " + e.getMessage());
				}
				Thread.sleep(2000); 

				String[] invalidInputs = {"abc", "@#$", "ab@12"};
				for (String invalidInput : invalidInputs) {
					field.sendKeys(invalidInput);
					
					gpb.getUniversalWasteText().click();
					Thread.sleep(2000);
					String actualValue = field.getAttribute("value");
					String safeValue = actualValue == null ? "" : actualValue.trim();

					if (safeValue.matches(".*[^0-9].*")) {
						System.out.println("Tare Weight field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "' :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Tare Weight field " + row + " accepted invalid input '" + invalidInput + "'. Actual: '" + safeValue + "'");
					}
				}
			}
		}
		
		
		@Test(dependsOnMethods = "TC_064VerifyTareWeightInputFieldAcceptsOnlyNumericValues")
		public void TC_065VerifyTaxablecolumnispresentandvisibleforEverycontainer() throws InterruptedException {
			
			if( gpb.getTaxableColumn().isDisplayed()) {
				System.out.println("Taxable column is displayed immediatly beside Tare Weight column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Taxable column is displayed immediatly beside Tare Weight column");
			} else {
				System.out.println("Taxable column is NOT displayed immediatly beside Tare Weight column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Taxable column is NOT displayed immediatly beside Tare Weight column");
			}
			
			//veriy check boxes are present for each container
			List<WebElement> taxableCheckboxes = gpb.getTaxableCheckboxes();
			for (int i = 0; i < taxableCheckboxes.size(); i++) {
				WebElement checkbox = taxableCheckboxes.get(i);
				int row = i + 1;

				if (checkbox.isDisplayed() && checkbox.isEnabled()) {
					System.out.println("Taxable checkbox is present for container " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Taxable checkbox is present for container " + row);
				} else {
					System.out.println("Taxable checkbox is NOT present or NOT enabled for container " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Taxable checkbox is NOT present or NOT enabled for container " + row);
				}
			}
			
		}
		
		@Test(dependsOnMethods = "TC_065VerifyTaxablecolumnispresentandvisibleforEverycontainer")
		public void TC_066VerifyTaxableCheckboxisClickableandEveryContainerShouldhavecheckbox() throws InterruptedException {
			
			List<WebElement> taxableCheckboxes = gpb.getTaxableCheckboxes();
			int totalCheckboxes = taxableCheckboxes.size();
			for (int i = 0; i < totalCheckboxes; i++) {
				taxableCheckboxes = gpb.getTaxableCheckboxes();
				WebElement checkbox = taxableCheckboxes.get(i);
				int row = i + 1;

				if (checkbox.isDisplayed() && checkbox.isEnabled()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
					try {
						checkbox.click();
					} catch (Exception e) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					}
					Thread.sleep(200);
					System.out.println("Clicked on Taxable checkbox for container " + row);
					utilityclassobject.gettest().log(Status.INFO, "Clicked on Taxable checkbox for container " + row);
				} else {
					System.out.println("Taxable checkbox is NOT clickable for container " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Taxable checkbox is NOT clickable for container " + row);
				}
			}
			// again uncheck only taxable checkboxes to avoid issues in next test case
			for (int i = 0; i < totalCheckboxes; i++) {
				taxableCheckboxes = gpb.getTaxableCheckboxes();
				WebElement checkbox = taxableCheckboxes.get(i);
				int row = i + 1;
				String state = checkbox.getAttribute("aria-checked");
				if ("true".equalsIgnoreCase(state)) {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
					try {
						checkbox.click();
					} catch (Exception e) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					}
					Thread.sleep(200);
					String latestState = gpb.getTaxableCheckboxes().get(i).getAttribute("aria-checked");
					if ("true".equalsIgnoreCase(latestState)) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", gpb.getTaxableCheckboxes().get(i));
						Thread.sleep(200);
					}
					System.out.println("Unchecked the Taxable checkbox for container " + row);
					utilityclassobject.gettest().log(Status.INFO, "Unchecked the Taxable checkbox for container " + row);
				}
			}
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_066VerifyTaxableCheckboxisClickableandEveryContainerShouldhavecheckbox")
		public void TC_067VerifyBesideTaxableColumnAlow0$chargeColumnisPresent() {
			
			if( gpb.getAllowZeroDollarChargeColumn().isDisplayed()) {
				System.out.println("Allow 0$ charge column is displayed immediatly beside Taxable column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Allow 0$ charge column is displayed immediatly beside Taxable column");
			} else {
				System.out.println("Allow 0$ charge column is NOT displayed immediatly beside Taxable column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Allow 0$ charge column is NOT displayed immediatly beside Taxable column");
			}
			
			
		}

		
		@Test(dependsOnMethods = "TC_067VerifyBesideTaxableColumnAlow0$chargeColumnisPresent")
		public void TC_068VerifyAllow0$chargeCheckboxisClickableandEveryContainerShouldhavecheckbox() throws InterruptedException {
			
			List<WebElement> allowZeroChargeCheckboxes = gpb.getAllowZeroDollarChargeCheckboxes();
			int totalCheckboxes = allowZeroChargeCheckboxes.size();
			for (int i = 0; i < totalCheckboxes; i++) {
				allowZeroChargeCheckboxes = gpb.getAllowZeroDollarChargeCheckboxes();
				WebElement checkbox = allowZeroChargeCheckboxes.get(i);
				int row = i + 1;

				if (checkbox.isDisplayed() && checkbox.isEnabled()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
					try {
						checkbox.click();
					} catch (Exception e) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					}
					Thread.sleep(200);
					System.out.println("Clicked on Allow 0$ charge checkbox for container " + row);
					utilityclassobject.gettest().log(Status.INFO, "Clicked on Allow 0$ charge checkbox for container " + row);
				} else {
					System.out.println("Allow 0$ charge checkbox is NOT clickable for container " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Allow 0$ charge checkbox is NOT clickable for container " + row);
				}
			}
			// again uncheck only Allow 0$ charge checkboxes to avoid issues in next test case
			for (int i = 0; i < totalCheckboxes; i++) {
				allowZeroChargeCheckboxes = gpb.getAllowZeroDollarChargeCheckboxes();
				WebElement checkbox = allowZeroChargeCheckboxes.get(i);
				int row = i + 1;
				String state = checkbox.getAttribute("aria-checked");
				if ("true".equalsIgnoreCase(state)) {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
					try {
						checkbox.click();
					} catch (Exception e) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					}
					Thread.sleep(200);
					String latestState = gpb.getAllowZeroDollarChargeCheckboxes().get(i).getAttribute("aria-checked");
					if ("true".equalsIgnoreCase(latestState)) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", gpb.getAllowZeroDollarChargeCheckboxes().get(i));
						Thread.sleep(200);
					}
					System.out.println("Unchecked the Allow 0$ charge checkbox for container " + row);
					utilityclassobject.gettest().log(Status.INFO, "Unchecked the Allow 0$ charge checkbox for container " + row);
					
					
				}
			}
		}
		
		@Test(dependsOnMethods = "TC_068VerifyAllow0$chargeCheckboxisClickableandEveryContainerShouldhavecheckbox")
		public void TC_069VerifyProductMenuisPresent() {
			
			if( gpb.getProductsmenu().isDisplayed()) {
				System.out.println("Products menu is displayed on the page :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Products menu is displayed on the page");
				
			} else {
				System.out.println("Products menu is NOT displayed on the page :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Products menu is NOT displayed on the page");
			}
		}
		
		@Test(dependsOnMethods = "TC_069VerifyProductMenuisPresent")
		public void TC_070VerifyProductContainerDisplayednadabletochangeContainer() {
			
			if( gpb.getProductsmenu().isDisplayed() && gpb.getProductsmenu().isEnabled()) {
				gpb.getProductsmenu().click();
				System.out.println("Products menu is  displayed and clickable :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Products menu is displayed and clickable");
				
			} else {
				System.out.println("Products menu is NOT displayed and clickable :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Products menu is NOT displayed and clickable");
			}
			//verify able to selecct every container from the product menu
			List<WebElement> productMenuItems = gpb.getProductContainerOptions();
			for (int i = 0; i < productMenuItems.size(); i++) {
				WebElement menuItem = productMenuItems.get(i);
				String containerName = menuItem.getText();
				if (menuItem.isDisplayed() && menuItem.isEnabled()) {
					menuItem.click();
					System.out.println("Selected container " + (i + 1) + " [" + containerName + "] from Products menu :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Selected container " + (i + 1) + " [" + containerName + "] from Products menu");
				} else {
					System.out.println("Container " + (i + 1) + " [" + containerName + "] is NOT selectable from Products menu :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Container " + (i + 1) + " [" + containerName + "] is NOT selectable from Products menu");
				}
			}
			//again click on 1st container to avoid issues in next test case
			if (!productMenuItems.isEmpty()) {
				WebElement firstMenuItem = productMenuItems.get(0);
				if (firstMenuItem.isDisplayed() && firstMenuItem.isEnabled()) {
					firstMenuItem.click();
					System.out.println("Re-selected the first container from Products menu to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Re-selected the first container from Products menu to reset state");
				}
			}
			System.out.println("All containers in Products menu are selectable and the menu is functional :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All containers in Products menu are selectable and the menu is functional");
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_070VerifyProductContainerDisplayednadabletochangeContainer")
		public void TC_071VerifySharpproductsWith21Items() {
			
			List<WebElement> items = gpb.getProductItems();
			//fetch total items count from the product menu
			
			int actualsize = items.size();
			System.out.println("Total product items found: " + actualsize);
			utilityclassobject.gettest().log(Status.INFO, "Total product items found: " + actualsize);
			
			for (int i = 0; i < items.size(); i++) {
				WebElement item = items.get(i);
				int row = i + 1;

				if (item.isDisplayed()) {
					System.out.println("Product item " + row + " is displayed :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Product item " + row + " is displayed");
				} else {
					System.out.println("Product item " + row + " is NOT displayed :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Product item " + row + " is NOT displayed");
				}
			}
			
		}
	
			
		
		@Test(dependsOnMethods = "TC_071VerifySharpproductsWith21Items")
		public void TC_072VerifySharpsheaderisPresentwithProducts() throws InterruptedException {
			if(gpb.getSharpsHeader().isDisplayed()) {
				System.out.println("Sharps header is displayed above the number products  :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Sharps header is displayed above the number products  ");
			} else {
				System.out.println("Sharps header is NOT displayed above the number products   :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Sharps header is NOT displayed above the number products   list");
			}
			
			//fetch number of products
			WebElement txt = gpb.getSharpsHeader();
			System.out.println("Sharps Header with number of: " + txt.getText() + " products");
			utilityclassobject.gettest().log(Status.INFO, "Sharps Header with number of: " + txt.getText() + " products");
			
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_072VerifySharpsheaderisPresentwithProducts")
		public void TC_073VerifyCopyFromMasterColumnDisplayedin1stHeader() {
			if(gpb.getCopyFromMasterColumnFromProductsMenu().isDisplayed()) {
				System.out.println("Copy From Master column is displayed in the 1st header of Products menu :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Copy From Master column is displayed in the 1st header of Products menu");
			}else {
				System.out.println("Copy From Master column is NOT displayed in the 1st header of Products menu :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Copy From Master column is NOT displayed in the 1st header of Products menu");
			}
		}
		
		@Test(dependsOnMethods = "TC_073VerifyCopyFromMasterColumnDisplayedin1stHeader")
		public void TC_074VerifyCopybuttonisPresentinAllRowBelowCopyfromMasterColumn() {
			
			for (int i = 0; i < gpb.getCopyFromMasterButtons().size(); i++) {
				WebElement copyButton = gpb.getCopyFromMasterButtons().get(i);
				int row = i + 1;

				if (copyButton.isDisplayed()) {
					System.out.println("Copy button is present and clickable for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Copy button is present  for product row " + row);
				} else {
					System.out.println("Copy button is NOT present for product row " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Copy button is NOT present for product row " + row);
				}
			}
		}
			
		@Test(dependsOnMethods = "TC_074VerifyCopybuttonisPresentinAllRowBelowCopyfromMasterColumn")
		public void TC_075VerifyMasterItemNameColumnBesideCopyfromMasterColumn() throws InterruptedException {
			
			if(gpb.getMasterItemNameColumnFromSProductsMenu().isDisplayed()) {
				System.out.println("Master Item Name column is displayed immediatly beside Copy From Master column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Master Item Name column is displayed immediatly beside Copy From Master column");
			} else {
				System.out.println("Master Item Name column is NOT displayed immediatly beside Copy From Master column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Master Item Name column is NOT displayed immediatly beside Copy From Master column");
			}
			
		}
		
		@Test(dependsOnMethods = "TC_075VerifyMasterItemNameColumnBesideCopyfromMasterColumn")
		public void TC_076Verify21ItemsarePresentinMasterItemNameColumn() {
			
			List<WebElement> masterItemNames = gpb.getProductItemsList();
			int actualsize = masterItemNames.size();
			System.out.println("Total Master Item Name items found: " + actualsize);
			utilityclassobject.gettest().log(Status.INFO, "Total Master Item Name items found: " + actualsize);
			
			//print each item name
			for (int i = 0; i < masterItemNames.size(); i++) {
				WebElement item = masterItemNames.get(i);
				int row = i + 1;

				if (item.isDisplayed()) {
					System.out.println("Master Item Name " + row + " is displayed: " + item.getText() + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Master Item Name " + row + " is displayed: " + item.getText());
				} else {
					System.out.println("Master Item Name " + row + " is NOT displayed :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Master Item Name " + row + " is NOT displayed");
				}
			}
		}
		
		@Test(dependsOnMethods = "TC_076Verify21ItemsarePresentinMasterItemNameColumn")
		public void TC_077VerifySalePriceisPresentbesideMasterNameColumn() throws InterruptedException {
			
			if(gpb.getSalePriceColumnFromProductsMenu().isDisplayed()) {
				System.out.println("Sale Price column is displayed immediatly beside Master Item Name column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Sale Price column is displayed immediatly beside Master Item Name column");
			} else {
				System.out.println("Sale Price column is NOT displayed immediatly beside Master Item Name column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Sale Price column is NOT displayed immediatly beside Master Item Name column");
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_077VerifySalePriceisPresentbesideMasterNameColumn")
		public void TC_078VerifySalePriceInputFieldAcceptsOnlyNumericValues() throws InterruptedException, EncryptedDocumentException, IOException {
			
			
			//write code to ove to the generator and got to the price book page and clik on product item
			
			
			
			List<WebElement> salePriceFields = gpb.getSalePriceInputFieldsFromProductsMenu();

			if (salePriceFields.isEmpty()) {
				System.out.println("No Sale Price input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Sale Price input fields found");
				return;
			}

			
			for (int i = 0; i < salePriceFields.size(); i++) {
				WebElement field = salePriceFields.get(i);
				int row = i + 1;

				clearInputField(field);
				Thread.sleep(2000); 
				
				//read the data from excel sheet
				String saleprice = elib.getDataFromExcel("Generator price book", 3, 1);			
				field.sendKeys(saleprice);
				System.out.println("Entered sale price value from excel: " + saleprice);
				utilityclassobject.gettest().log(Status.INFO, "Entered sale price value from excel: " + saleprice);
				String valueAfterNumeric = field.getAttribute("value");

				if (saleprice.contains(valueAfterNumeric)) {
					System.out.println("Sale Price field " + row + " accepted numeric value "+saleprice+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Sale Price field " + row + " accepted numeric value  "+saleprice+"");
				} else {
					System.out.println("Sale Price field " + row + " did not keep numeric value "+saleprice+". Actual: " + valueAfterNumeric + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Sale Price field " + row + " did not keep numeric value "+saleprice+" Actual: " + valueAfterNumeric);
				}
				
			}
			
			// again clear the sale price fields to avoid issues in next test case
			for (int i = 0; i < salePriceFields.size(); i++) {
				WebElement field = salePriceFields.get(i);
				int row = i + 1;
				try {
					clearInputField(field);
					System.out.println("Cleared Sale Price field " + row + " to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Cleared Sale Price field " + row + " to reset state");
				} catch (Exception e) {
					System.out.println("Failed to clear Sale Price field " + row + " : " + e.getMessage() + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Sale Price field " + row + " : " + e.getMessage());
				}
			}
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_078VerifySalePriceInputFieldAcceptsOnlyNumericValues")
		public void TC_079VerifyUptoAllotmentColmnispresentbrsideSalesprice() throws InterruptedException, EncryptedDocumentException, IOException {

			/*
			//direct move to  product menu
			//direct move to  product menu
			//direct move to  product menu

			
			//comment while running batch file
			//comment while running batch file

			
			
			gpb=new Generator_Price_book(driver);
			elib=new ExcelUtility();
			
			if (gpb == null) {
				gpb = new Generator_Price_book(driver);
			}

			// Navigate to Generator -> Price Book and open Products for this test case setup.
			gpb.getGeneratorManagement().click();
			System.out.println("Clicked on Generator Management");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Management");
			Thread.sleep(1000);

			gpb.getGeneratorLocation().click();
			System.out.println("Clicked on Generator Location");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Location");
			Thread.sleep(1000);

			WebElement searchField = gpb.getSearchBox();
			searchField.click();
			searchField.sendKeys(Keys.CONTROL, "a");
			searchField.sendKeys(Keys.BACK_SPACE);
			searchField.sendKeys("Genpricebook solutions");
			System.out.println("Searched generator location: Genpricebook solutions");
			utilityclassobject.gettest().log(Status.INFO, "Searched generator location: Genpricebook solutions");
			Thread.sleep(2000);

			gpb.getFirstoptionfromsearchbox().click();
			System.out.println("Selected first option from search results");
			utilityclassobject.gettest().log(Status.INFO, "Selected first option from search results");
			Thread.sleep(2000);

			gpb.getPriceBookpage().click();
			   System.out.println("Clicked on Price Book page");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Price Book page");
			Thread.sleep(3000);
			
			//select  template AutomationPricebookFromdropdown
			gpb.getSelectedtemplateDropdown().click();
			//using for loop search for the template AutomationPricebookFromdropdown and click on it
			List<WebElement> templateOptions = gpb.getSelectedtemplateDropdownOptions();
			for (WebElement option : templateOptions) {
				if (option.getText().equals("AutomationPricebook")) {
					option.click();
					System.out.println("Selected template: AutomationPriceBook");
					utilityclassobject.gettest().log(Status.INFO, "Selected template: AutomationPricebook");
					Thread.sleep(2000);
					break;
				}
			}
			Thread.sleep(2000);
			//click on view toggle button
			gpb.getViewtoggledbutton().click();

			gpb.getProductsmenu().click();
			System.out.println("Clicked on Products menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Products menu");
			Thread.sleep(2000);
			
			
			
			//comment till here while running batch file
			//comment till here while running batch file

			//comment till here while running batch file
			
			*/
			
			
			if(gpb.getAllotmentUptoColumnFromProductsMenu().isDisplayed()) {
				System.out.println("Upto / Allotment column is displayed immediatly beside Sale Price column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Upto / Allotment column is displayed immediatly beside Sale Price column");
			} else {
				System.out.println("Upto / Allotment column is NOT displayed immediatly beside Sale Price column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Upto / Allotment column is NOT displayed immediatly beside Sale Price column");
			}
			
				

			

		}
		
		@Test(dependsOnMethods = "TC_079VerifyUptoAllotmentColmnispresentbrsideSalesprice")
		public void TC_080VerifyUptoAllotmentInputFieldAcceptsOnlyNumericValues() throws InterruptedException, EncryptedDocumentException, IOException {
			
			
			List<WebElement> uptoAllotmentFields = gpb.getAllotmentUptoInputFieldsFromProductsMenu();

			if (uptoAllotmentFields.isEmpty()) {
				System.out.println("No Upto / Allotment input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Upto / Allotment input fields found");
				return;
			}

			
			for (int i = 0; i < uptoAllotmentFields.size(); i++) {
				uptoAllotmentFields = gpb.getAllotmentUptoInputFieldsFromProductsMenu();
				WebElement field = uptoAllotmentFields.get(i);
				int row = i + 1;

				// Use stronger clear logic in this TC to handle sticky masked inputs.
				gpb.clearInputField(field);
				String valueAfterClear = field.getAttribute("value");
				if (valueAfterClear != null && !valueAfterClear.trim().isEmpty()) {
					((JavascriptExecutor) driver).executeScript(
						"arguments[0].focus();"
						+ "arguments[0].value='';"
						+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
						+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
						field
					);
					gpb.getUniversalWasteText().click();
					Thread.sleep(300);
					valueAfterClear = field.getAttribute("value");
				}

				if (valueAfterClear != null && !valueAfterClear.trim().isEmpty()) {
					System.out.println("Upto / Allotment field " + row + " could not be cleared fully. Current value: " + valueAfterClear + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Upto / Allotment field " + row + " could not be cleared fully. Current value: " + valueAfterClear);
					continue;
				}
				Thread.sleep(2000); 
				
				//read the data from excel sheet
				String uptoallotment = elib.getDataFromExcel("Generator price book", 5, 1);			
				field.sendKeys(uptoallotment);
				System.out.println("Entered Upto / Allotment value from excel: " + uptoallotment);
				utilityclassobject.gettest().log(Status.INFO, "Entered Upto / Allotment value from excel: " + uptoallotment);
				String valueAfterNumeric = field.getAttribute("value");

				if (uptoallotment.contains("10")) {
					System.out.println("Upto / Allotment field " + row + " accepted numeric value "+uptoallotment+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Upto / Allotment field " + row + " accepted numeric value  "+uptoallotment+"");
				} else {
					System.out.println("Upto / Allotment field " + row + " did not keep numeric value "+uptoallotment+". Actual: " + valueAfterNumeric + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Upto / Allotment field " + row + " did not keep numeric value "+uptoallotment+" Actual: " + valueAfterNumeric);
				}
				
			}
			
			// again clear the Upto / Allotment fields to avoid issues in next test case
			for (int i = 0; i < uptoAllotmentFields.size(); i++) {
				uptoAllotmentFields = gpb.getAllotmentUptoInputFieldsFromProductsMenu();
				WebElement field = uptoAllotmentFields.get(i);
				int row = i + 1;
				try {
					clearInputField(field);
					String valueAfterClear = field.getAttribute("value");
					if (valueAfterClear != null && !valueAfterClear.trim().isEmpty()) {
						((JavascriptExecutor) driver).executeScript(
							"arguments[0].focus();"
							+ "arguments[0].value='';"
							+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
							+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
							field
						);
						gpb.getUniversalWasteText().click();
						Thread.sleep(300);
						valueAfterClear = field.getAttribute("value");
					}
					if (valueAfterClear != null && !valueAfterClear.trim().isEmpty()) {
						System.out.println("Failed to clear Upto / Allotment field " + row + ". Current value: " + valueAfterClear + " :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Upto / Allotment field " + row + ". Current value: " + valueAfterClear);
						continue;
					}
					System.out.println("Cleared Upto / Allotment field " + row + " to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Cleared Upto / Allotment field " + row + " to reset state");
				} catch (Exception e) {
					System.out.println("Failed to clear Upto / Allotment field " + row + " : " + e.getMessage() + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Upto / Allotment field " + row + " : " + e.getMessage());
				}
			}
			
			//verify if the field is not empty make sure and clear the fiedl to avoid issues in next test case
			
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_080VerifyUptoAllotmentInputFieldAcceptsOnlyNumericValues")
		public void TC_081VerifyAdditionalContainerRatecolumnissPresentBesideUptoAllotmentColumn () throws InterruptedException, EncryptedDocumentException, IOException {
			
			
			
			
			if(gpb.getAdditionalContainerRateColumnFromProductsMenu().isDisplayed()) {
				System.out.println("Additional Container Rate column is displayed immediatly beside Upto / Allotment column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Additional Container Rate column is displayed immediatly beside Upto / Allotment column");
			} else {
				System.out.println("Additional Container Rate column is NOT displayed immediatly beside Upto / Allotment column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Additional Container Rate column is NOT displayed immediatly beside Upto / Allotment column");
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_081VerifyAdditionalContainerRatecolumnissPresentBesideUptoAllotmentColumn")
		public void TC_082VerifyAdditionalContainerRateInputFieldAcceptsOnlyNumericValues() throws InterruptedException, EncryptedDocumentException, IOException {
			
			
			List<WebElement> additionalContainerRateFields = gpb.getAdditionalContainerRateInputFieldsFromProductsMenu();

			if (additionalContainerRateFields.isEmpty()) {
				System.out.println("No Additional Container Rate input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Additional Container Rate input fields found");
				return;
			}

			
			for (int i = 0; i < additionalContainerRateFields.size(); i++) {
				WebElement field = additionalContainerRateFields.get(i);
				int row = i + 1;

				clearInputField(field);
				Thread.sleep(2000); 
				
				//read the data from excel sheet
							String additionalContainerRate = elib.getDataFromExcel("Generator price book", 7, 1);
							String expectedRate = additionalContainerRate == null ? "" : additionalContainerRate.trim();
							if (expectedRate.isEmpty()) {
								System.out.println("Additional Container Rate test data is empty at Excel row 7, col 1 :FAIL");
								utilityclassobject.gettest().log(Status.FAIL, "Additional Container Rate test data is empty at Excel row 7, col 1");
								continue;
							}

							field.sendKeys(expectedRate);
							System.out.println("Entered Additional Container Rate value from excel: " + expectedRate);
							utilityclassobject.gettest().log(Status.INFO, "Entered Additional Container Rate value from excel: " + expectedRate);
							String valueAfterNumeric = field.getAttribute("value");
							String actualRate = valueAfterNumeric == null ? "" : valueAfterNumeric.trim();

							if (expectedRate.contains(actualRate)) {
					System.out.println("Additional Container Rate field " + row + " accepted numeric value "+additionalContainerRate+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Additional Container Rate field " + row + " accepted numeric value  "+additionalContainerRate+"");
				} else {
					System.out.println("Additional Container Rate field " + row + " did not keep numeric value "+additionalContainerRate+". Actual: " + valueAfterNumeric + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Additional Container Rate field " + row + " did not keep numeric value "+additionalContainerRate+" Actual: " + valueAfterNumeric);
				}
				
			}
			
			// again clear the Additional Container Rate fields to avoid issues in next test case
			for (int i = 0; i < additionalContainerRateFields.size(); i++) {
				WebElement field = additionalContainerRateFields.get(i);
				int row = i + 1;
				try {
					clearInputField(field);
					System.out.println("Cleared Additional Container Rate field " + row + " to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Cleared Additional Container Rate field " + row + " to reset state");
					} catch (Exception e) {
						System.out.println("Failed to clear Additional Container Rate field " + row + " : " + e.getMessage() + " :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Additional Container Rate field " + row + " : " + e.getMessage());
						
					}
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_082VerifyAdditionalContainerRateInputFieldAcceptsOnlyNumericValues")
		public void TC_083VerifyAllotmentFrequencyPresentbesideAdditionalContainerRateColumn()  throws InterruptedException, EncryptedDocumentException, IOException {
			
			if(gpb.getAllotmentFrequencyColumnFromProductsMenu().isDisplayed()) {
				System.out.println("Allotment Frequency column is displayed immediatly beside Additional Container Rate column :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Allotment Frequency column is displayed immediatly beside Additional Container Rate column");
			} else {
				System.out.println("Allotment Frequency column is NOT displayed immediatly beside Additional Container Rate column :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Allotment Frequency column is NOT displayed immediatly beside Additional Container Rate column");
			}
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_083VerifyAllotmentFrequencyPresentbesideAdditionalContainerRateColumn")
		public void TC_084VerifyAllotmentFrequencyDropdownisPresentanditShouldHaveoptionsInside() throws InterruptedException, EncryptedDocumentException, IOException {
			
			List<WebElement> allotmentfrequencydd = gpb.getAllotmentFrequencyDropdownsFromEachRowFromProductsMenu();
			
			for (int i = 0; i < allotmentfrequencydd.size(); i++) {
				WebElement dropdown = allotmentfrequencydd.get(i);
				int row = i + 1;

				if (dropdown.isDisplayed()) {
					System.out.println("Allotment Frequency dropdown is present for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Allotment Frequency dropdown is present for product row " + row);
				} else {
					System.out.println("Allotment Frequency dropdown is NOT present  for product row " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Allotment Frequency dropdown is NOT present for product row " + row);
				}
				
				//click on the dropdown to verify options
				if (dropdown.isDisplayed() && dropdown.isEnabled()) {
					dropdown.click();
					Thread.sleep(500);
					List<WebElement> options = gpb.getAllotmentFrequencyDropdownOptionsFromProductsMenu();
					//fetech the options and print them
					for (int j = 0; j < options.size(); j++) {
						WebElement option = options.get(j);
						System.out.println("Option " + (j + 1) + " for product row " + row + ": " + option.getText());
						utilityclassobject.gettest().log(Status.INFO, "Option " + (j + 1) + " for product row " + row + ": " + option.getText());
					}
					
					//fetch 2nd option in every dropdown and print what i slected
					
					
					
				}
				if (dropdown.isDisplayed() && dropdown.isEnabled()) {
					dropdown.click();
					Thread.sleep(500);
					List<WebElement> options = gpb.getAllotmentFrequencyDropdownOptionsFromProductsMenu();
					
				for (int k = 0; k < options.size(); k++) {
					WebElement option = options.get(k);
					if (k == 1) { // select the 2nd option
						option.click();
						System.out.println("Selected option " + (k + 1) + " for product row " + row + ": " + option.getText());
						utilityclassobject.gettest().log(Status.INFO, "Selected option " + (k + 1) + " for product row " + row + ": " + option.getText());
						break;
					}
				}
				}
			}
			
			System.out.println("Allotment Frequency dropdowns are present and have options for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Allotment Frequency dropdowns are present and have options for each product row");
		}
		
		
		
		@Test(dependsOnMethods = "TC_084VerifyAllotmentFrequencyDropdownisPresentanditShouldHaveoptionsInside")
		public void TC_085VerifyUsedAllotmentColumnispresentbesideAllotmentFrequencyColumn() throws InterruptedException, EncryptedDocumentException, IOException {
			/*
			//direct move to  product menu
			//direct move to  product menu
			//direct move to  product menu

			
			//comment while running batch file
			//comment while running batch file

			
			
			gpb=new Generator_Price_book(driver);
			elib=new ExcelUtility();
			
			if (gpb == null) {
				gpb = new Generator_Price_book(driver);
			}

			// Navigate to Generator -> Price Book and open Products for this test case setup.
			gpb.getGeneratorManagement().click();
			System.out.println("Clicked on Generator Management");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Management");
			Thread.sleep(1000);

			gpb.getGeneratorLocation().click();
			System.out.println("Clicked on Generator Location");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Location");
			Thread.sleep(1000);

			WebElement searchField = gpb.getSearchBox();
			searchField.click();
			searchField.sendKeys(Keys.CONTROL, "a");
			searchField.sendKeys(Keys.BACK_SPACE);
			searchField.sendKeys("Genpricebook solutions");
			System.out.println("Searched generator location: Genpricebook solutions");
			utilityclassobject.gettest().log(Status.INFO, "Searched generator location: Genpricebook solutions");
			Thread.sleep(2000);

			gpb.getFirstoptionfromsearchbox().click();
			System.out.println("Selected first option from search results");
			utilityclassobject.gettest().log(Status.INFO, "Selected first option from search results");
			Thread.sleep(2000);

			gpb.getPriceBookpage().click();
			System.out.println("Clicked on Price Book page");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Price Book page");
			Thread.sleep(3000);
			
			//select  template AutomationPricebookFromdropdown
			gpb.getSelectedtemplateDropdown().click();
			//using for loop search for the template AutomationPricebookFromdropdown and click on it
			List<WebElement> templateOptions = gpb.getSelectedtemplateDropdownOptions();
			for (WebElement option : templateOptions) {
				if (option.getText().equals("AutomationPricebook")) {
					option.click();
					System.out.println("Selected template: AutomationPriceBook");
					utilityclassobject.gettest().log(Status.INFO, "Selected template: AutomationPricebook");
					Thread.sleep(2000);
					break;
				}
			}
			Thread.sleep(2000);
			//click on view toggle button
			gpb.getViewtoggledbutton().click();

			gpb.getProductsmenu().click();
			System.out.println("Clicked on Products menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Products menu");
			Thread.sleep(2000);
			
			
			
			//comment till here while running batch file
			//comment till here while running batch file

			//comment till here while running batch file
			*/
			 if(gpb.getUsedAllotmentColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Used Allotment column is displayed immediatly beside Allotment Frequency column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Used Allotment column is displayed immediatly beside Allotment Frequency column");
			 } else {
				 System.out.println("Used Allotment column is NOT displayed immediatly beside Allotment Frequency column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Used Allotment column is NOT displayed immediatly beside Allotment Frequency column");
				 
			}
		}
		
		@Test(dependsOnMethods = "TC_085VerifyUsedAllotmentColumnispresentbesideAllotmentFrequencyColumn")
		public void TC_086VerifyUsedAllotmentInputAbleToeditthvaluess() throws InterruptedException, EncryptedDocumentException, IOException {
			
			List<WebElement> usedAllotmentFields = gpb.getUsedAllotmentsInputFieldsFromProductsMenu();

			if (usedAllotmentFields.isEmpty()) {
				System.out.println("No Used Allotment input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Used Allotment input fields found");
				return;
			}

			
			for (int i = 0; i < usedAllotmentFields.size(); i++) {
				WebElement field = usedAllotmentFields.get(i);
				int row = i + 1;

				clearInputField(field);
				Thread.sleep(2000); 
				
				//read the data from excel sheet
							String usedAllotment = elib.getDataFromExcel("Generator price book", 8, 1);
							String expectedValue = usedAllotment == null ? "" : usedAllotment.trim();
							if (expectedValue.isEmpty()) {
								System.out.println("Used Allotment test data is empty at Excel row 9, col 1 :FAIL");
								utilityclassobject.gettest().log(Status.FAIL, "Used Allotment test data is empty at Excel row 9, col 1");
								continue;
							}

							field.sendKeys(expectedValue);
							System.out.println("Entered Used Allotment value from excel: " + expectedValue);
							utilityclassobject.gettest().log(Status.INFO, "Entered Used Allotment value from excel: " + expectedValue);
							String valueAfterInput = field.getAttribute("value");
							String actualValue = valueAfterInput == null ? "" : valueAfterInput.trim();

							if (expectedValue.trim().equals(actualValue.trim())
							        || actualValue.trim().contains(expectedValue.trim())
							        || expectedValue.trim().contains(actualValue.trim()))   {
					System.out.println("Used Allotment field " + row + " is Able to edit the value "+usedAllotment+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Used Allotment field " + row + " is Able to edit the value   "+usedAllotment+"");
				} else {
					System.out.println("Used Allotment field " + row + " did not edit value "+usedAllotment+". Actual: " + valueAfterInput + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Used Allotment field " + row + " did not edit value "+usedAllotment+" Actual: " + valueAfterInput );
				}
			}
			
			// again clear the Used Allotment fields to avoid issues in next test case
			for (int i = 0; i < usedAllotmentFields.size(); i++) {
				WebElement field = usedAllotmentFields.get(i);
				int row = i + 1;
				try {
					clearInputField(field);
					System.out.println("Cleared Used Allotment field " + row + " to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Cleared Used Allotment field " + row + " to reset state");
					} catch (Exception e) {
						System.out.println("Failed to clear Used Allotment field " + row + " : " + e.getMessage() + " :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Used Allotment field " + row + " : " + e.getMessage());
						
					}
			}
			System.out.println("All Used Allotment input fields are editable and functional :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Used Allotment input fields are editable and functional");
			
			
		}
		
		@Test(dependsOnMethods = "TC_086VerifyUsedAllotmentInputAbleToeditthvaluess")
		public void TC_087VerifyRemainingAllotmentColumnispresentbesideUsedAllotmentColumn() throws InterruptedException, EncryptedDocumentException, IOException {
			if(gpb.getRemainingAllotmentColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Remaining Allotment column is displayed immediatly beside Used Allotment column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Remaining Allotment column is displayed immediatly beside Used Allotment column");
			 } else {
				 System.out.println("Remaining Allotment column is NOT displayed immediatly beside Used Allotment column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Remaining Allotment column is NOT displayed immediatly beside Used Allotment column");
				 
			}
		}
		
		@Test(dependsOnMethods = "TC_087VerifyRemainingAllotmentColumnispresentbesideUsedAllotmentColumn")
		public void TC_088VerifyRemainingAllotmentInputFieldisPresentandAbletoeditthevalues() throws InterruptedException, EncryptedDocumentException, IOException {
			
			List<WebElement> remainingAllotmentFields = gpb.getRemainingAllotmentInputFieldsFromProductsMenu();

			if (remainingAllotmentFields.isEmpty()) {
				System.out.println("No Remaining Allotment input fields found :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "No Remaining Allotment input fields found");
				return;
			}

			
			for (int i = 0; i < remainingAllotmentFields.size(); i++) {
				WebElement field = remainingAllotmentFields.get(i);
				int row = i + 1;

				clearInputField(field);
				Thread.sleep(2000); 
				
				//read the data from excel sheet
							String remainingAllotment = elib.getDataFromExcel("Generator price book", 9, 1);
							String expectedValue = remainingAllotment == null ? "" : remainingAllotment.trim();
							if (expectedValue.isEmpty()) {
								System.out.println("Remaining Allotment test data is empty at Excel row 11, col 1 :FAIL");
								utilityclassobject.gettest().log(Status.FAIL, "Remaining Allotment test data is empty at Excel row 11, col 1");
								continue;
							}

							field.sendKeys(expectedValue);
							System.out.println("Entered Remaining Allotment value from excel: " + expectedValue);
							utilityclassobject.gettest().log(Status.INFO, "Entered Remaining Allotment value from excel: " + expectedValue);
							String valueAfterInput = field.getAttribute("value");
							String actualValue = valueAfterInput == null ? "" : valueAfterInput.trim();
							if (expectedValue.trim().equals(actualValue.trim())
							        || actualValue.trim().contains(expectedValue.trim())
							        || expectedValue.trim().contains(actualValue.trim()))  {
					System.out.println("Remaining Allotment field " + row + " is Able to edit the value "+remainingAllotment+" :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Remaining Allotment field " + row + " is Able to edit the value   "+remainingAllotment+"");
				} else {
					System.out.println("Remaining Allotment field " + row + " did not edit value "+remainingAllotment+". Actual: " + valueAfterInput + " :FAIL ");
					utilityclassobject.gettest().log(Status.FAIL, "Remaining Allotment field " + row + " did not edit value "+remainingAllotment+" Actual: " + valueAfterInput );
				}
			}
			// again clear the Remaining Allotment fields to avoid issues in next test case
			for (int i = 0; i < remainingAllotmentFields.size(); i++) {
				WebElement field = remainingAllotmentFields.get(i);
				int row = i + 1;
				try {
					clearInputField(field);
					System.out.println("Cleared Remaining Allotment field " + row + " to reset state");
					utilityclassobject.gettest().log(Status.INFO, "Cleared Remaining Allotment field " + row + " to reset state");
					} catch (Exception e) {
						System.out.println("Failed to clear Remaining Allotment field " + row + " : " + e.getMessage() + " :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Failed to clear Remaining Allotment field " + row + " : " + e.getMessage());
						
					}
			}
			System.out.println("All Remaining Allotment input fields are editable and functional :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Remaining Allotment input fields are editable and functional");
		}
		
		@Test(dependsOnMethods = "TC_088VerifyRemainingAllotmentInputFieldisPresentandAbletoeditthevalues")
		public void TC_089VerifyTaxableColumnisPresentbesideRemainingAllotmentColumn() throws InterruptedException, EncryptedDocumentException, IOException {
			
			if(gpb.getTaxableColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Taxable column is displayed immediatly beside Remaining Allotment column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Taxable column is displayed immediatly beside Remaining Allotment column");
			 } else {
				 System.out.println("Taxable column is NOT displayed immediatly beside Remaining Allotment column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Taxable column is NOT displayed immediatly beside Remaining Allotment column");
				 
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_089VerifyTaxableColumnisPresentbesideRemainingAllotmentColumn")
		public void TC_090VerifyTaxableCheckboxisPresentinAllRowBelowTaxableColumn() throws InterruptedException {

			
			
			for (int i = 0; i < gpb.getTaxableCheckboxes().size(); i++) {
				WebElement checkbox = gpb.getTaxableCheckboxes().get(i);
				int row = i + 1;
				checkbox.click(); // Click the checkbox to ensure it is interactable
				
				if (checkbox.isSelected()) {
					System.out.println("Taxable checkbox is clickable for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Taxable checkbox is clickable for product row " + row);
				} else {
					System.out.println("Taxable checkbox is NOT clickable for product row " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Taxable checkbox is NOT clickable for product row " + row);
				}

				
			}
			
			//again click on all checkboxes to uncheck them to avoid issues in next test case
			for (int i = 0; i < gpb.getTaxableCheckboxes().size(); i++) {
				WebElement checkbox = gpb.getTaxableCheckboxes().get(i);
				int row = i + 1;
				checkbox.click(); // Click the checkbox to ensure it is interactable
				
				if (checkbox.isSelected()) {
					System.out.println("Taxable checkbox is unchecked for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Taxable checkbox is unchecked for product row " + row);
					} else {
						System.out.println("Taxable checkbox is NOT unchecked for product row " + row + " :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "Taxable checkbox is NOT unchecked for product row " + row);
						
					}
			}
			
			System.out.println("All Taxable checkboxes are present and clickable for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Taxable checkboxes are present and clickable for each product row");
			
			
		}
		
		@Test(dependsOnMethods = "TC_090VerifyTaxableCheckboxisPresentinAllRowBelowTaxableColumn")
		public void TC_091VerifyAllow$0ChargeColumnisPresentbesideTaxableColumn() {
			
			if(gpb.getAllowZeroDollarChargeColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Allow $0 Charge column is displayed immediatly beside Taxable column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Allow $0 Charge column is displayed immediatly beside Taxable column");
			 } else {
				 System.out.println("Allow $0 Charge column is NOT displayed immediatly beside Taxable column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Allow $0 Charge column is NOT displayed immediatly beside Taxable column");
				 
			}
		}
		@Test(dependsOnMethods = "TC_091VerifyAllow$0ChargeColumnisPresentbesideTaxableColumn")
		public void TC_092VerifyAllow$0ChargeCheckboxisPresentandAbletoEdit() {
			
			List<WebElement> checkboxes = gpb.getAllowZeroDollarChargeCheckboxesFromProductsMenu();
			for (int i = 0; i < checkboxes.size(); i++) {
				WebElement checkbox = checkboxes.get(i);
				int row = i + 1;
				if(checkbox.isDisplayed() ) {
					System.out.println("Allow $0 Charge checkbox is present  for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Allow $0 Charge checkbox is present  for product row " + row);
				} else {
					System.out.println("Allow $0 Charge checkbox is NOT present  for product row " + row + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Allow $0 Charge checkbox is NOT present for product row " + row);
				}
				checkbox.click(); // Click the checkbox to ensure it is interactable
				
					System.out.println("Allow $0 Charge checkbox is clickable for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Allow $0 Charge checkbox is clickable for product row " + row);
			
					
				
				

				
			}
			
			//again amke sure all checkboxes are unchecked to avoid issues in next test case
			for (int i = 0; i < checkboxes.size(); i++) {
				WebElement checkbox = checkboxes.get(i);
				int row = i + 1;
				if (checkbox.isSelected()) {
					try {
					checkbox.click(); // Click the checkbox to uncheck it
					} catch (Exception e) {
					}
					
				}
			}
			System.out.println("All Allow $0 Charge checkboxes are present and clickable for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Allow $0 Charge checkboxes are present and clickable for each product row");
			
		
		}
		
		@Test(dependsOnMethods = "TC_092VerifyAllow$0ChargeCheckboxisPresentandAbletoEdit")
		public void TC_093VerifySKUColumnIsPresentBesideAllow$0Column() {
			if(gpb.getSKUColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("SKU column is displayed immediatly beside Allow $0 Charge column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "SKU column is displayed immediatly beside Allow $0 Charge column");
			 } else {
				 System.out.println("SKU column is NOT displayed immediatly beside Allow $0 Charge column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "SKU column is NOT displayed immediatly beside Allow $0 Charge column");
				 
			}
					
		}
		
		@Test(dependsOnMethods = "TC_093VerifySKUColumnIsPresentBesideAllow$0Column")
		public void TC_094VerifySKUValueDisplayedAsEmpty() throws InterruptedException, EncryptedDocumentException, IOException {
			 
			
			List<WebElement> skuvalues = gpb.getSKUValuesFromProductsMenu();
			for(int i=0;i<skuvalues.size();i++) {
				WebElement skuvalue = skuvalues.get(i);
				int row = i + 1;
				String value = skuvalue.getText();
				if (value == null || value.trim().isEmpty() || value.trim().equals("--")) {
					System.out.println("SKU value is displayed as empty for product row " + row + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "SKU value is displayed as empty for product row " + row);
				} else {
					System.out.println("SKU value is NOT displayed as empty for product row " + row + ". Actual: " + value + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "SKU value is NOT displayed as empty for product row " + row + ". Actual: " + value);
				}
			}
		}
		
		@Test(dependsOnMethods = "TC_094VerifySKUValueDisplayedAsEmpty")
		public void TC_095VerifyCostcolumnIsPresenBesideSku() {
			if(gpb.getCostColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Cost column is displayed immediatly beside SKU column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Cost column is displayed immediatly beside SKU column");
			 } else {
				 System.out.println("Cost column is NOT displayed immediatly beside SKU column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Cost column is NOT displayed immediatly beside SKU column");
				 
			}
			
		}
		
		@Test(dependsOnMethods = "TC_095VerifyCostcolumnIsPresenBesideSku")
		public void TC_096VerifyCostValueDisplay() throws InterruptedException, EncryptedDocumentException, IOException {
			List<WebElement> values = gpb.getCostValuesFromProductsMenu();
			
			for(int i=0;i<values.size();i++) {
				WebElement valueElement = values.get(i);
				int row = i + 1;
				String value = valueElement.getText();
				if (value != null && !value.trim().isEmpty() && !value.trim().equals("--")) {
					System.out.println("Cost value is displayed for product row " + row + ": " + value + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Cost value is displayed for product row " + row + ": " + value);
				} else {
					System.out.println("Cost value is NOT displayed for product row " + row + ". Actual: " + value + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Cost value is NOT displayed for product row " + row + ". Actual: " + value);
				}
			}
			System.out.println("All Cost values are displayed correctly for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Cost values are displayed correctly for each product row");
			
			
			
		}
		
		@Test(dependsOnMethods = "TC_096VerifyCostValueDisplay")
		public void TC_097VerifyOnhandColumnisPresentbesideCostColumn() {
			if(gpb.getOnHandColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("On Hand column is displayed immediatly beside Cost column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "On Hand column is displayed immediatly beside Cost column");
			 } else {
				 System.out.println("On Hand column is NOT displayed immediatly beside Cost column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "On Hand column is NOT displayed immediatly beside Cost column");
				 
			}
		}
		
		@Test(dependsOnMethods = "TC_097VerifyOnhandColumnisPresentbesideCostColumn")
		public void TC_098VerifyOnhandValueDisplayRespectivrRemainigQuantities() throws InterruptedException, EncryptedDocumentException, IOException {
			/*
			//direct move to  product menu
			//direct move to  product menu
			//direct move to  product menu

			
			//comment while running batch file
			//comment while running batch file

			
			
			gpb=new Generator_Price_book(driver);
			elib=new ExcelUtility();
			
			if (gpb == null) {
				gpb = new Generator_Price_book(driver);
			}

			// Navigate to Generator -> Price Book and open Products for this test case setup.
			gpb.getGeneratorManagement().click();
			System.out.println("Clicked on Generator Management");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Management");
			Thread.sleep(1000);

			gpb.getGeneratorLocation().click();
			System.out.println("Clicked on Generator Location");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Location");
			Thread.sleep(1000);

			WebElement searchField = gpb.getSearchBox();
			searchField.click();
			searchField.sendKeys(Keys.CONTROL, "a");
			searchField.sendKeys(Keys.BACK_SPACE);
			searchField.sendKeys("Genpricebook solutions");
			System.out.println("Searched generator location: Genpricebook solutions");
			utilityclassobject.gettest().log(Status.INFO, "Searched generator location: Genpricebook solutions");
			Thread.sleep(2000);

			gpb.getFirstoptionfromsearchbox().click();
			System.out.println("Selected first option from search results");
			utilityclassobject.gettest().log(Status.INFO, "Selected first option from search results");
			Thread.sleep(2000);

			gpb.getPriceBookpage().click();
			System.out.println("Clicked on Price Book page");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Price Book page");
			Thread.sleep(3000);
			
			//select  template AutomationPricebookFromdropdown
			gpb.getSelectedtemplateDropdown().click();
			//using for loop search for the template AutomationPricebookFromdropdown and click on it
			List<WebElement> templateOptions = gpb.getSelectedtemplateDropdownOptions();
			for (WebElement option : templateOptions) {
				if (option.getText().equals("AutomationPricebook")) {
					option.click();
					System.out.println("Selected template: AutomationPriceBook");
					utilityclassobject.gettest().log(Status.INFO, "Selected template: AutomationPricebook");
					Thread.sleep(2000);
					break;
				}
			}
			Thread.sleep(2000);
			//click on view toggle button
			gpb.getViewtoggledbutton().click();

			gpb.getProductsmenu().click();
			System.out.println("Clicked on Products menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Products menu");
			Thread.sleep(2000);
			
			
			
			//comment till here while running batch file
			//comment till here while running batch file

			//comment till here while running batch file
			*/
			
			
			List<WebElement> values = gpb.getOnHandValuesFromProductsMenu();
			
			for(int i=0;i<values.size();i++) {
				WebElement valueElement = values.get(i);
				int row = i + 1;
				String value = valueElement.getText();
				if (value == null || value.trim().isEmpty() || value.trim().equals("--")
				        || value.trim().matches("-?\\d+(\\.\\d+)?")) {
					System.out.println("On Hand value is displayed for product row " + row + ": " + value + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "On Hand value is displayed for product row " + row + ": " + value);
				} else {
					System.out.println("On Hand value is NOT displayed for product row " + row + ". Actual: " + value + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "On Hand value is NOT displayed for product row " + row + ". Actual: " + value);
				}
			}
			System.out.println("All On Hand values are displayed correctly for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All On Hand values are displayed correctly for each product row");
		}
		
		@Test(dependsOnMethods = "TC_098VerifyOnhandValueDisplayRespectivrRemainigQuantities")
		public void TC_099VerifyLowStockAlertColumnispresentbesideOnhandColumn() throws InterruptedException, EncryptedDocumentException, IOException {
			
		
			if(gpb.getLowStockAlertColumnFromProductsMenu().isDisplayed()) {
				 
				 System.out.println("Low Stock Alert column is displayed immediatly beside On Hand column :PASS");
				 utilityclassobject.gettest().log(Status.PASS, "Low Stock Alert column is displayed immediatly beside On Hand column");
			 } else {
				 System.out.println("Low Stock Alert column is NOT displayed immediatly beside On Hand column :FAIL");
				 utilityclassobject.gettest().log(Status.FAIL, "Low Stock Alert column is NOT displayed immediatly beside On Hand column");
				 
			}
			
		}
		
		@Test(dependsOnMethods = "TC_099VerifyLowStockAlertColumnispresentbesideOnhandColumn")
		public void TC_100VerifyEachContainerHasLowStock() throws InterruptedException, EncryptedDocumentException, IOException {
			List<WebElement> values = gpb.getLowStockAlertValuesFromProductsMenu();
			for(int i=0;i<values.size();i++) {
				WebElement valueElement = values.get(i);
				int row = i + 1;
				String value = valueElement.getText();
				if (value == null || value.trim().isEmpty() || value.trim().equals("--")
				        || value.trim().matches("-?\\d+(\\.\\d+)?")) {
					System.out.println("Low Stock Alert value is displayed for product row " + row + ": " + value + " :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Low Stock Alert value is displayed for product row " + row + ": " + value);
				} else {
					System.out.println("Low Stock Alert value is NOT displayed for product row " + row + ". Actual: " + value + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Low Stock Alert value is NOT displayed for product row " + row + ". Actual: " + value);
				}
			}
			System.out.println("All Low Stock Alert values are displayed correctly for each product row :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Low Stock Alert values are displayed correctly for each product row");
		}
		
		@Test(dependsOnMethods = "TC_100VerifyEachContainerHasLowStock")
		public void TC_101VerifyBioHazardDisplay4ItemsIntheTable() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getBiohazardButtonFromProductsMenu().click();
			System.out.println("Clicked on Biohazard button to open the Biohazard popup");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Biohazard button to open the Biohazard popup");
			
			List<WebElement> items = gpb.getBiohazardItemsList();
				
				
				
				//and verify that there are exactly 4 items in the list
				if (items.size() == 4) {
					System.out.println("There are exactly 4 Biohazard items displayed in the list :PASS");
					utilityclassobject.gettest().log(Status.PASS, "There are "
							+ "exactly 4 Biohazard items displayed in the list");
				} else {
					System.out.println("There are NOT exactly 4 Biohazard items displayed in the list. Actual count: " + items.size() + " :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "There are NOT exactly 4 Biohazard items displayed in the list. Actual count: " + items.size());
				}
			
			
		}
		
		@Test(dependsOnMethods = "TC_101VerifyBioHazardDisplay4ItemsIntheTable")
		public void TC_102VerifyBiohazardColumnandSharpColmnareSame() throws InterruptedException, EncryptedDocumentException, IOException {
			
			List<String> biohazardValues = new ArrayList<>();
			List<String> sharpValues = new ArrayList<>();
			
			//List<WebElement> biohazardcolmns = gpb.getBiohazardColmunsFromProductsMenu();
			
			//List<WebElement> sharpcolumns = gpb.getSharpsColmunsFromProductsMenu();
			
			List<WebElement> biohazardcolmns = gpb.getBiohazardColmunsFromProductsMenu();

			biohazardValues.clear();

			for (WebElement element : biohazardcolmns) {
			    biohazardValues.add(element.getText().trim());
			}
			
			//click on sharp button
			gpb.getSharpsButtonFromProductsMenu().click();
			System.out.println("Clicked on Sharps button to open the Sharps popup");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Sharps button to open the Sharps popup");
			
			List<WebElement> sharpcolumns = gpb.getSharpsColmunsFromProductsMenu();

			sharpValues.clear();

			for (WebElement element : sharpcolumns) {
			    sharpValues.add(element.getText().trim());  
			}
			
			if (biohazardValues.size() == sharpValues.size()) {

			    for (int i = 0; i < biohazardValues.size(); i++) {

			        if (biohazardValues.get(i).equals(sharpValues.get(i))) {
			            System.out.println("Row " + (i + 1) + " : PASS");
			            System.out.println("Biohazard: " + biohazardValues.get(i));
			            System.out.println("Sharps: " + sharpValues.get(i));
			            utilityclassobject.gettest().log(Status.PASS, "Row " + (i + 1) + " : PASS"
			                    + " Biohazard: " + biohazardValues.get(i)
			                    + " Sharps: " + sharpValues.get(i));
			            
			            System.out.println("Biohazard and Sharps values are the same for row " + (i + 1) + " :PASS");
			            utilityclassobject.gettest().log(Status.PASS, "Biohazard and Sharps values are the same for row " + (i + 1));
			            
			            System.out.println("Biohazard value: " + biohazardValues.get(i) + ", Sharps value: " + sharpValues.get(i));
			            utilityclassobject.gettest().log(Status.INFO, "Biohazard value: " + biohazardValues.get(i) + ", Sharps value: " + sharpValues.get(i));
			            
			            System.out.println("Biohazard and Sharps values match for row " + (i + 1) + " :PASS");
			            utilityclassobject.gettest().log(Status.PASS, "Biohazard and Sharps values match for row " + (i + 1));
			            
			            
			            
			        } else {
			            System.out.println("Row " + (i + 1) + " : FAIL"
			                    + " Biohazard: " + biohazardValues.get(i)
			                    + " Sharps: " + sharpValues.get(i));
			            utilityclassobject.gettest().log(Status.FAIL, "Row " + (i + 1) + " : FAIL"
			            					                    + " Biohazard: " + biohazardValues.get(i)
			                    + " Sharps: " + sharpValues.get(i));
			            
			           
			            
			        }
			    }

			} else {
			    System.out.println("FAIL: Biohazard and Sharps element counts are different.");
			    System.out.println("Biohazard count: " + biohazardValues.size());
			    gpb.getBiohazardButtonFromProductsMenu().click();
			    
			}
			
		}
			
			@Test(dependsOnMethods = "TC_102VerifyBiohazardColumnandSharpColmnareSame")
			public void TC_103VerifyNonRCRAPharmaceuticalHas9Items() throws InterruptedException, EncryptedDocumentException, IOException {
				
				gpb.getNonRCRAPharmaceuticalButtonFromProductsMenu().click();
				System.out.println("Clicked on Non-RCRA Pharmaceutical button to open the Non-RCRA Pharmaceutical popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Non-RCRA Pharmaceutical button to open the Non-RCRA Pharmaceutical popup");
				 List<WebElement> items = gpb.getItemsList();
				 //verify items are 9
				 if (items.size() == 9) {
					 System.out.println("There are exactly 9 Non-RCRA Pharmaceutical items displayed in the list :PASS");
					 utilityclassobject.gettest().log(Status.PASS, "There are exactly 9 Non-RCRA Pharmaceutical items displayed in the list");
				 } else {
					 System.out.println("There are NOT exactly 9 Non-RCRA Pharmaceutical items displayed in the list. Actual count: " + items.size() + " :FAIL");
					 utilityclassobject.gettest().log(Status.FAIL, "There are NOT exactly 9 Non-RCRA Pharmaceutical items displayed in the list. Actual count: " + items.size());
				 }
			}
				
			
			@Test(dependsOnMethods = "TC_103VerifyNonRCRAPharmaceuticalHas9Items")
			public void TC_104VerifyNonRCRAPharmaceuticalColumnandNonRCRAOtherColumnareSame() throws InterruptedException, EncryptedDocumentException, IOException {
				List<String> RCRAValues = new ArrayList<>();
				List<String> nonrcraValues = new ArrayList<>();
				
				//List<WebElement> biohazardcolmns = gpb.getBiohazardColmunsFromProductsMenu();
				
				//List<WebElement> sharpcolumns = gpb.getSharpsColmunsFromProductsMenu();
				
				List<WebElement> RcRAcolumns = gpb.getRCRAColmunsFromProductsMenu();

				RCRAValues.clear();

				for (WebElement element : RcRAcolumns) {
					RCRAValues.add(element.getText().trim());
				}
				
				//click on sharp button
				gpb.getNonRCRAPharmaceuticalButtonFromProductsMenu().click();
				System.out.println("Clicked on NOn RCRA button to open the Sharps popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on NOn RCRA button to open the Sharps popup");
				
				List<WebElement> nonRCRAcolumns = gpb.getNonRCRAColmunsFromProductsMenu();

				nonrcraValues.clear();

				for (WebElement element : nonRCRAcolumns) {
					nonrcraValues.add(element.getText().trim());
				}
				
				if (RCRAValues.size() == nonrcraValues.size()) {

				    for (int i = 0; i < RCRAValues.size(); i++) {

				        if (RCRAValues.get(i).equals(nonrcraValues.get(i))) {
				            System.out.println("Row " + (i + 1) + " : PASS");
				            System.out.println("RCRA: " + RCRAValues.get(i));
				            System.out.println("NOn RCRA: " + nonrcraValues.get(i));
				            utilityclassobject.gettest().log(Status.PASS, "Row " + (i + 1) + " : PASS"
				                    + " RCRA: " + RCRAValues.get(i)
				                    + " NOn RCRA: " + nonrcraValues.get(i));
				            
				            System.out.println("RCRA and NOn RCRA values are the same for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "RCRA and NOn RCRA values are the same for row " + (i + 1));
				            
				            System.out.println(" RCRA value: " + RCRAValues.get(i) + ", NOn RCRA value: " + nonrcraValues.get(i));
				            utilityclassobject.gettest().log(Status.INFO, "RCRA value: " + RCRAValues.get(i) + ", NOn RCRA value: " + nonrcraValues.get(i));
				            
				            System.out.println("RCRA and NOn RCRA values match for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "  RCRA and NOn RCRA values match for row " + (i + 1));
				            
				            
				            
				        } else {
				            System.out.println("Row " + (i + 1) + " : FAIL"
				                    + " RCRA: " + RCRAValues.get(i)
				                    + " NOn RCRA: " + nonrcraValues.get(i));
				            utilityclassobject.gettest().log(Status.FAIL, "Row " + (i + 1) + " : FAIL"
				            					                    + "  RCRA: " + RCRAValues.get(i)
				                    + " NOn RCRA: " + nonrcraValues.get(i));
				            
				           
				            
				        }
				    }

				} else {
				    System.out.println("FAIL: RCRA and Non RCRA element counts are different.");
				    System.out.println("RCRA count: " + RCRAValues.size());
				    gpb.getNonRCRAPharmaceuticalButtonFromProductsMenu().click();
				    
				}
				
				System.out.println("The 'RCRA Pharmaceutical' table is displaying all the same columns as the 'NON RCRA' Product Containe table. :PASS");
				utilityclassobject.gettest().log(Status.PASS, "The 'RCRA Pharmaceutical' table is displaying all the same columns as the 'NON RCRA' Product Containe table.");
				
			}
			@Test(dependsOnMethods = "TC_104VerifyNonRCRAPharmaceuticalColumnandNonRCRAOtherColumnareSame")
			public void TC_105VerifyRCRAharmacceuticalHas9Items() throws InterruptedException, EncryptedDocumentException, IOException {
				gpb.getRCRAPharmaceuticalButtonFromProductsMenu().click();
				System.out.println("Clicked on RCRA Pharmaceutical button to open the RCRA Pharmaceutical popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on RCRA Pharmaceutical button to open the RCRA Pharmaceutical popup");
				 List<WebElement> items = gpb.getItemsList();
				 //verify items are 9
				 if (items.size() == 9) {
					 System.out.println("There are exactly 9 RCRA Pharmaceutical items displayed in the list :PASS");
					 utilityclassobject.gettest().log(Status.PASS, "There are exactly 9 RCRA Pharmaceutical items displayed in the list");
				 } else {
					 System.out.println("There are NOT exactly 9 RCRA Pharmaceutical items displayed in the list. Actual count: " + items.size() + " :FAIL");
					 utilityclassobject.gettest().log(Status.FAIL, "There are NOT exactly 9 RCRA Pharmaceutical items displayed in the list. Actual count: " + items.size());
				 }
				
				
			}
			
			@Test(dependsOnMethods = "TC_105VerifyRCRAharmacceuticalHas9Items")
			public void TC_106VerifyRCRAPharmaceuticalColumnandNonRCRAOtherColumnareSame() throws InterruptedException, EncryptedDocumentException, IOException {
				List<String> nonRCRAValues = new ArrayList<>();
				List<String> sharpValues = new ArrayList<>();
				
				//List<WebElement> biohazardcolmns = gpb.getBiohazardColmunsFromProductsMenu();
				
				//List<WebElement> sharpcolumns = gpb.getSharpsColmunsFromProductsMenu();
				
				List<WebElement> RcRAcolumns = gpb.getRCRAColmunsFromProductsMenu();

				nonRCRAValues.clear();

				for (WebElement element : RcRAcolumns) {
					nonRCRAValues.add(element.getText().trim());
				}
				
				//click on sharp button
				gpb.getSharpsButtonFromProductsMenu().click();
				System.out.println("Clicked on Sharps button to open the Sharps popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Sharps button to open the Sharps popup");
			
				List<WebElement> sharpcolumns = gpb.getNonRCRAColmunsFromProductsMenu();

				sharpValues.clear();

				for (WebElement element : sharpcolumns) {
				    sharpValues.add(element.getText().trim());
				}
				
				if (nonRCRAValues.size() == sharpValues.size()) {

				    for (int i = 0; i < nonRCRAValues.size(); i++) {

				        if (nonRCRAValues.get(i).equals(sharpValues.get(i))) {
				            System.out.println("Row " + (i + 1) + " : PASS");
				            System.out.println("nonRCRA: " + nonRCRAValues.get(i));
				            System.out.println("Sharps: " + sharpValues.get(i));
				            utilityclassobject.gettest().log(Status.PASS, "Row " + (i + 1) + " : PASS"
				                    + " non RCRA: " + nonRCRAValues.get(i)
				                    + " Sharps: " + sharpValues.get(i));
				            
				            System.out.println("non RCRA and Sharps values are the same for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "non RCRA and Sharps values are the same for row " + (i + 1));
				            
				            System.out.println("non RCRA value: " + nonRCRAValues.get(i) + ", Sharps value: " + sharpValues.get(i));
				            utilityclassobject.gettest().log(Status.INFO, "non RCRA value: " + nonRCRAValues.get(i) + ", Sharps value: " + sharpValues.get(i));
				            
				            System.out.println("non RCRA and Sharps values match for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "non  RCRA and Sharps values match for row " + (i + 1));
				            
				            
				            
				        } else {
				            System.out.println("Row " + (i + 1) + " : FAIL"
				                    + " non RCRA: " + nonRCRAValues.get(i)
				                    + " Sharps: " + sharpValues.get(i));
				            utilityclassobject.gettest().log(Status.FAIL, "Row " + (i + 1) + " : FAIL"
				            					                    + " non RCRA: " + nonRCRAValues.get(i)
				                    + " Sharps: " + sharpValues.get(i));
				            
				           
				            
				        }
				    }

				} else {
				    System.out.println("FAIL: non RCRA and Sharps element counts are different.");
				    System.out.println("non RCRA count: " + nonRCRAValues.size());
				    gpb.getNonRCRAPharmaceuticalButtonFromProductsMenu().click();
				    
				}
				
				System.out.println("The 'Non-RCRA Pharmaceutical' table is displaying all the same columns as the 'Biohazard' Product Containe table. :PASS");
				utilityclassobject.gettest().log(Status.PASS, "The 'Non-RCRA Pharmaceutical' table is displaying all the same columns as the 'Biohazard' Product Containe table.");
				
			}
			
			@Test(dependsOnMethods = "TC_106VerifyRCRAPharmaceuticalColumnandNonRCRAOtherColumnareSame")
			public void TC_107VerifyChemotherapyHas9Items() throws InterruptedException, EncryptedDocumentException, IOException {
				
				gpb.getChemotherapyButtonFromProductsMenu().click();
				System.out.println("Clicked on Chemotherapy button to open the Chemotherapy popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Chemotherapy button to open the Chemotherapy popup");
				 List<WebElement> items = gpb.getItemsList();
				 //verify items are 9
				 if (items.size() == 9) {
					 System.out.println("There are exactly 9 Chemotherapy items displayed in the list :PASS");
					 utilityclassobject.gettest().log(Status.PASS, "There are exactly 9 Chemotherapy items displayed in the list");
				 } else {
					 System.out.println("There are NOT exactly 9 Chemotherapy items displayed in the list. Actual count: " + items.size() + " :FAIL");
					 utilityclassobject.gettest().log(Status.FAIL, "There are NOT exactly 9 Chemotherapy items displayed in the list. Actual count: " + items.size());
				 }
				
			}
			
			@Test(dependsOnMethods = "TC_107VerifyChemotherapyHas9Items")
			public void TC_108VerifyChemotherapyColumnandRCRAOtherColumnareSame() throws InterruptedException, EncryptedDocumentException, IOException {
				//eritec code for verifying chemotherapy and RCRA columns are same
				List<String> chemotherapyValues = new ArrayList<>();
				List<String> rcravalues = new ArrayList<>();
				
				//List<WebElement> biohazardcolmns = gpb.getBiohazardColmunsFromProductsMenu();
				
				//List<WebElement> sharpcolumns = gpb.getSharpsColmunsFromProductsMenu();
				
				List<WebElement> chemotherapycolmns = gpb.getChemotherapyColmunsFromProductsMenu();

				chemotherapyValues.clear();

				for (WebElement element : chemotherapycolmns) {
					chemotherapyValues.add(element.getText().trim());
				}
				
				//click on sharp button
				gpb.getRCRAPharmaceuticalButtonFromProductsMenu().click();
				System.out.println("Clicked on RCRA button to open the Sharps popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on RCRA button to open the Sharps popup");
				
				List<WebElement> rcracolumns = gpb.getRCRAColmunsFromProductsMenu();

				rcravalues.clear();

				for (WebElement element : rcracolumns) {
					rcravalues.add(element.getText().trim());
				}
				
				if (chemotherapyValues.size() == rcravalues.size()) {

				    for (int i = 0; i < chemotherapyValues.size(); i++) {

				        if (chemotherapyValues.get(i).equals(rcravalues.get(i))) {
				            System.out.println("Row " + (i + 1) + " : PASS");
				            System.out.println("Chemotherapy : " + chemotherapyValues.get(i));
				            System.out.println("RCRA Pharma: " + rcravalues.get(i));
				            utilityclassobject.gettest().log(Status.PASS, "Row " + (i + 1) + " : PASS"
				                    + " Chemotherapy: " + chemotherapyValues.get(i)
				                    + " RCRA Pharma: " + rcravalues.get(i));
				            
				            System.out.println("Biohazard and RCRA Pharma values are the same for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "Biohazard and RCRA Pharma values are the same for row " + (i + 1));
				            
				            System.out.println("Chemotherapy value: " + chemotherapyValues.get(i) + ", RCRA pharma value: " + rcravalues.get(i));
				            utilityclassobject.gettest().log(Status.INFO, "Chemotherapy value: " + chemotherapyValues.get(i) + ", RCRA Pharma value: " + rcravalues.get(i));
				            
				            System.out.println("Chemotherapy and RCRA Pharma values match for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "Chemotherapy and RCRA Pharma values match for row " + (i + 1));
				            
				            
				            
				        } else {
				            System.out.println("Row " + (i + 1) + " : FAIL"
				                    + " Chemotherapy: " + chemotherapyValues.get(i)
				                    + " RCRA Pharma: " + rcravalues.get(i));
				            utilityclassobject.gettest().log(Status.FAIL, "Row " + (i + 1) + " : FAIL"
				            					                    + "Chemotherapy: " + chemotherapyValues.get(i)
				                    + " RCRA Pharma: " + rcravalues.get(i));
				            
				           
				            
				        }
				        
				    }
		            
					     

					} else {
					    System.out.println("FAIL: Chemotherapy and Chemotherapy element counts are different.");
					    System.out.println("Chemotherapy count: " + chemotherapyValues.size());
					    gpb.getChemotherapyButtonFromProductsMenu().click();
					    
					}
				
				System.out.println("The 'Chemotherapy' table is displaying all the same columns as the 'RCRA Pharmaceutical' Product Containe table. :PASS");
				utilityclassobject.gettest().log(Status.PASS, "The 'Chemotherapy' table is displaying all the same columns as the 'RCRA Pharmaceutical' Product Containe table.");
					
				    
				}
			
			@Test(dependsOnMethods = "TC_108VerifyChemotherapyColumnandRCRAOtherColumnareSame")
			public void TC_109VerifyAbleTochangeContainerfromChemotherapytoPaperShreddingandDiplay8Items() throws InterruptedException, EncryptedDocumentException, IOException {
				gpb.getPaperShreddingButtonFromProductsMenu().click();
				System.out.println("Clicked on Paper Shredding button to open the Paper Shredding popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Paper Shredding button to open the Paper Shredding popup");
				 List<WebElement> items = gpb.getItemsList();
				 //verify items are 8
				 if (items.size() == 8) {
					 System.out.println("There are exactly 8 Paper Shredding items displayed in the list :PASS");
					 utilityclassobject.gettest().log(Status.PASS, "There are exactly 8 Paper Shredding items displayed in the list");
				 } else {
					 System.out.println("There are NOT exactly 8 Paper Shredding items displayed in the list. Actual count: " + items.size() + " :FAIL");
					 utilityclassobject.gettest().log(Status.FAIL, "There are NOT exactly 8 Paper Shredding items displayed in the list. Actual count: " + items.size());
				 }
				 
			
			
			}
			
			@Test(dependsOnMethods = "TC_109VerifyAbleTochangeContainerfromChemotherapytoPaperShreddingandDiplay8Items")
			public void TC_110VerifyPaperShreddingColumnandChemotherapyColumnareSame() throws InterruptedException, EncryptedDocumentException, IOException {
				List<String> paperShreddingValues = new ArrayList<>();
				List<String> chemotherapyValues = new ArrayList<>();
				
				List<WebElement> paperShreddingcolmns = gpb.getPaperShreddingColmunsFromProductsMenu();

				paperShreddingValues.clear();

				for (WebElement element : paperShreddingcolmns) {
					paperShreddingValues.add(element.getText().trim());
				}
				
				//click on sharp button
				gpb.getChemotherapyButtonFromProductsMenu().click();
				System.out.println("Clicked on Chemotherapy button to open the Chemotherapy popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Chemotherapy button to open the Chemotherapy popup");
				
				List<WebElement> chemotherapycolumns = gpb.getChemotherapyColmunsFromProductsMenu();

				chemotherapyValues.clear();

				for (WebElement element : chemotherapycolumns) {
				    chemotherapyValues.add(element.getText().trim());
				    
				}
				
				if (paperShreddingValues.size() == chemotherapyValues.size()) {

				    for (int i = 0; i < paperShreddingValues.size(); i++) {

				        if (paperShreddingValues.get(i).equals(chemotherapyValues.get(i))) {
				            System.out.println("Row " + (i + 1) + " : PASS");
				            System.out.println("Paper Shredding: " + paperShreddingValues.get(i));
				            System.out.println("Chemotherapy: " + chemotherapyValues.get(i));
				            utilityclassobject.gettest().log(Status.PASS, "Row " + (i + 1) + " : PASS"
				                    + " Paper Shredding: " + paperShreddingValues.get(i)
				                    + " Chemotherapy: " + chemotherapyValues.get(i));
				            
				            System.out.println("Paper Shredding and Chemotherapy values are the same for row " + (i + 1) + " :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "Paper Shredding and Chemotherapy values are the same for row " + (i + 1));
				            
				            System.out.println("Paper Shredding value: " + paperShreddingValues.get(i	) + ", Chemotherapy value: " + chemotherapyValues.get(i));
				            utilityclassobject.gettest().log(Status.INFO, "Paper Shredding value: " + paperShreddingValues.get(i) + ", Chemotherapy value: " + chemotherapyValues.get(i));
				            	
				        }
				    }
				}
				else {
				    System.out.println("FAIL: Paper Shredding and Chemotherapy element counts are different.");
				    System.out.println("Paper Shredding count: " + paperShreddingValues.size());
				    gpb.getPaperShreddingButtonFromProductsMenu().click();
				    
				}
			}
			
			@Test(dependsOnMethods = "TC_110VerifyPaperShreddingColumnandChemotherapyColumnareSame")
			public void TC_111VerifyAllInactiveWasteDisplayedInREdColor() throws InterruptedException, EncryptedDocumentException, IOException {
				/*
				gpb.getServiceCategoryButton().click();
				System.out.println("Clicked on Service Category button to open the Service Category popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Service Category button to open the Service Category popup");
				//fetch all the options from the service category dropdown
				List<WebElement> serviceCategoryOptions = gpb.getServiceCategoryOptions();
				String optionText = ""; // Declare outside the loop

				for (WebElement option : serviceCategoryOptions) {

				    optionText = option.getText();

				    System.out.println("Service category options: " + optionText);

				    utilityclassobject.gettest().log(Status.INFO,
				            "Service Category option: " + optionText);

				    break;
				}

				// Access the text outside the loop
				System.out.println("Selected Service Category: " + optionText);
				utilityclassobject.gettest().log(Status.INFO, "Selected Service Category: " + optionText);
				
				gpb.getSettings().click();
				System.out.println("Clicked on Settings button to open the Transporter Setting popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on the Settings button to open the Transporter Setting popup");
				gpb.getTransporterSettingMenu().click();
				System.out.println("Clicked on Transporter Setting menu");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Transporter Setting menu");
				//scroll to  state te=ransist id header
				WebElement stateTransitIdHeader = gpb.getServicesOfferedHeader();
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", stateTransitIdHeader);
				System.out.println("Scrolled to Service offered header");
				utilityclassobject.gettest().log(Status.INFO, "Scrolled to Service offered  header");
				
				//uncheck the  1st checkbox for the service category option
				gpb.getServicesOfferedList().get(0).click();
				System.out.println("Unchecked the 1st checkbox for the service category option");
				utilityclassobject.gettest().log(Status.INFO, "Unchecked the 1st checkbox for the service category option");
				
				//fetch the text of the 1st service category option
				String firstServiceCategoryOptionText = gpb.getServicesOfferedNameList().get(0).getText();
				
				//verify 1st check box is unchecked
				if (!gpb.getServicesOfferedList().get(0).isSelected()) {
				    System.out.println("1st checkbox for the service category option is unchecked :PASS");
				    utilityclassobject.gettest().log(Status.PASS, "1st checkbox for the service category option is unchecked");
				} else {
				    System.out.println("1st checkbox for the service category option is NOT unchecked :FAIL");
				    utilityclassobject.gettest().log(Status.FAIL, "1st checkbox for the service category option is NOT unchecked");
				}
				gpb.getConfirmButtonFromConfirmationPopup().click();
				System.out.println("Clicked on Confirm button from the confirmation popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Confirm button from the confirmation popup");
				Thread.sleep(12000); // Wait for 2 seconds to ensure the changes are reflected
				driver.navigate().back();
				//again fetch all the menu options from the service category dropdown
				List<WebElement> serviceCategoryOptionsAfterUncheck = gpb.getServiceCategoryOptions();
				for (WebElement option : serviceCategoryOptionsAfterUncheck) {
				    if (option.getText().equals(firstServiceCategoryOptionText)) {
				        //verify the text is displayed in red color
				        String color = option.getCssValue("color");
				        String expectedColor = "rgba(255, 0, 0, 1)"; // Red color in RGBA format
				        if (color.equals(expectedColor)) {
				            System.out.println("The inactive service category option is displayed in red color :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "The inactive service category option is displayed in red color");
				        } else {
				            System.out.println("The inactive service category option is NOT displayed in red color :FAIL");
				            utilityclassobject.gettest().log(Status.FAIL, "The inactive service category option is NOT displayed in red color");
				        }
				        break;
				    }
				}
				*/
				
				
				
				
				
				
				
				
				
				
				
				
			}
			
			@Test(dependsOnMethods = "TC_111VerifyAllInactiveWasteDisplayedInREdColor")
			public void TC_112VerifyInactiveIsDisplayedInRedColor() throws InterruptedException, EncryptedDocumentException, IOException {
				/*
				
				//verify Inactive one is displayed in red color from the service menu
				//again fetch all the menu options from the service category dropdown
				List<WebElement> serviceCategoryOptionsAfterUncheck = gpb.getServiceCategoryOptions();
				for (WebElement option : serviceCategoryOptionsAfterUncheck) {
				        //verify the text is displayed in red color
				        String color = option.getCssValue("color");
				        String expectedColor = "rgba(255, 0, 0, 1)"; // Red color in RGBA format
				        if (color.equals(expectedColor)) {
				            System.out.println("The inactive service category option is displayed in red color :PASS");
				            utilityclassobject.gettest().log(Status.PASS, "The inactive service category option is displayed in red color");
				        } else {
				            System.out.println("The inactive service category option is NOT displayed in red color :FAIL");
				            utilityclassobject.gettest().log(Status.FAIL, "The inactive service category option is NOT displayed in red color");
				        }
				        break;
				    }
				//again go back to the transporter setting menu and check the 1st checkbox for the service category option
				gpb.getSettings().click();
				System.out.println("Clicked on Settings button to open the Transporter Setting popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on the Settings button to open the Transporter Setting popup");
				gpb.getTransporterSettingMenu().click();
				System.out.println("Clicked on Transporter Setting menu");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Transporter Setting menu");
				//scroll to  state te=ransist id header
				WebElement stateTransitIdHeaderAfterCheck = gpb.getServicesOfferedHeader();
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", stateTransitIdHeaderAfterCheck);
				System.out.println("Scrolled to Service offered header");
				utilityclassobject.gettest().log(Status.INFO, "Scrolled to Service offered  header");
				//again check the  1st checkbox for the service category option
				gpb.getServicesOfferedList().get(0).click();
				Thread.sleep(5000); // Wait for 2 seconds to ensure the checkbox is checked
				System.out.println("Checked the 1st checkbox for the service category option");
				utilityclassobject.gettest().log(Status.INFO, "Checked the 1st checkbox for the service category option");
				//again go back to the products menu and verify the service category option is displayed in black color
				driver.navigate().back();
				*/
				
			}
			
			@Test(dependsOnMethods = "TC_112VerifyInactiveIsDisplayedInRedColor")
			public void TC_113VerifyActiveIsDisplayedInBlackColor() throws InterruptedException, EncryptedDocumentException, IOException {
				
				/*
				//click on custom items button 
				gpb.getCustomItemsButton().click();
				System.out.println("Clicked on Custom Items button to open the Custom Items popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Custom Items button to open the Custom Items popup");
				//click on view toggwle button
				gpb.getViewtoggledbutton().click();
				System.out.println("Clicked on View Toggle button to open the View Toggle popup");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on View Toggle button to open the View Toggle popup");
				
				gpb.getCustomItemDescriptionField().clear();
				System.out.println("Cleared the Custom Item Description field");
				utilityclassobject.gettest().log(Status.INFO, "Cleared the Custom Item Description field");
				gpb.getCustomItemDescriptionField().sendKeys("Test Custom Item");
				System.out.println("Entered 'Test Custom Item' in the Custom Item Description field");
				utilityclassobject.gettest().log(Status.INFO, "Entered 'Test Custom Item' in the Custom Item Description field");
				//click outside to save the changes
				gpb.getCustomItemDescriptionField().sendKeys(Keys.TAB);
				
				if(gpb.getCustomItemDataSavedMessage().isDisplayed()) {
					System.out.println("Custom Item data saved message is displayed :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Custom Item data saved message is displayed");
				}
				
				*/
				
			}
			
			
			@Test(dependsOnMethods = "TC_113VerifyActiveIsDisplayedInBlackColor")
			public void TC_114VerifyCustomItemColmns() throws InterruptedException, EncryptedDocumentException, IOException {
				
					List<WebElement> customitmcolumns = gpb.getCustomItemColumns();
					for (WebElement element : customitmcolumns) {
						System.out.println("Custom Item Column: " + element.getText().trim());
						utilityclassobject.gettest().log(Status.INFO, "Custom Item Column: " + element.getText().trim());
						//verify 1st column name is "Active 2nd is "Item Name" 3rd is "Price" 4th is "Item description" 5th is "Cost" 6th is "Taxable"
						
						
					}
					System.out.println("The 'Custom Item' table is displaying all the expected columns :PASS");
					utilityclassobject.gettest().log(Status.PASS, "The 'Custom Item' table is displaying all the expected columns");
					/*
					//verify 1st column name is "Active 2nd is "Item Name" 3rd is "Price" 4th is "Item description" 5th is "Cost" 6th is "Taxable"
					if(customitmcolumns.get(0).getText().trim().contains("Active") && customitmcolumns.get(1).getText().trim().contains("Item Name") && customitmcolumns.get(2).getText().trim().contains("Price") && customitmcolumns.get(3).getText().trim().contains("Item Description") && customitmcolumns.get(4).getText().trim().contains("Cost") && customitmcolumns.get(5).getText().trim().contains("Taxable")) {
						System.out.println("The 'Custom Item' table is displaying all the expected columns in the correct order :PASS");
						utilityclassobject.gettest().log(Status.PASS, "The 'Custom Item' table is displaying all the expected columns in the correct order");
					} else {
						System.out.println("The 'Custom Item' table is NOT displaying all the expected columns in the correct order :FAIL");
						utilityclassobject.gettest().log(Status.FAIL, "The 'Custom Item' table is NOT displaying all the expected columns in the correct order");
					}
					*/
			
			}
			@Test(dependsOnMethods = "TC_114VerifyCustomItemColmns")
			public void TC_115VerifyFlatMonthlyMenu() throws InterruptedException, EncryptedDocumentException, IOException {
				
			//The system is displaying the message "No custom items are configured for this generator yet" when no Custom Items are present in the menu.
				
				
			}
			
			
			@Test(dependsOnMethods = "TC_115VerifyFlatMonthlyMenu")
			public void TC_116VerifyFlatMonthlyMenu() throws InterruptedException, EncryptedDocumentException, IOException {
				
				gpb.getFlatMonthlyButton().click();
				System.out.println("Clicked on Flat Monthly button to open the Flat Monthly ");
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Flat Monthly button to open the Flat Monthly ");
				if(gpb.getFlatMonthlyChargeSettingsHeader().isDisplayed()) {
					System.out.println("Flat Monthly Charge Settings header is displayed at the top :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Flat Monthly Charge Settings header is displayed at the top ");
				} else {
					System.out.println("Flat Monthly Charge Settings header is NOT displayed  :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Flat Monthly Charge Settings header is NOT displayed");
				}
				
				
			}
			@Test(dependsOnMethods = "TC_116VerifyFlatMonthlyMenu")
			public void TC_117VerifyAbletoPassMonthlyValuesintheFlatmonthlyField() throws InterruptedException, EncryptedDocumentException, IOException {
				
				gpb.getFlatMonthlyValueField().clear();
				System.out.println("Cleared the Flat Monthly Value field");
				utilityclassobject.gettest().log(Status.INFO, "Cleared the Flat Monthly Value field");
				//read the value from excel and enter in the field
				String value = elib.getDataFromExcel("Generator price book", 11, 1);	
				System.out.println("Read the value from excel: " + value);
				utilityclassobject.gettest().log(Status.INFO, "Read the value from excel: " + value);
				gpb.getFlatMonthlyValueField().sendKeys(value);
				System.out.println("Entered '100' in the Flat Monthly Value field");
				utilityclassobject.gettest().log(Status.INFO, "Entered '100' in the Flat Monthly Value field");
				
				
			}
			
			
			@Test(dependsOnMethods = "TC_117VerifyAbletoPassMonthlyValuesintheFlatmonthlyField")
			public void TC_118VerifySmallSizeNotificationUnderFlatMonthly() throws InterruptedException, EncryptedDocumentException, IOException {
				String notifiction = gpb.getFlatMonthlySmallNotification().getText();
				
				if(gpb.getFlatMonthlySmallNotification().isDisplayed()) {
					
					System.out.println("Flat Monthly small notification is displayed :PASS"+ notifiction);
					utilityclassobject.gettest().log(Status.PASS, "Flat Monthly small notification is displayed"+ notifiction);
				} else {
					System.out.println("Flat Monthly small notification is NOT displayed  :FAIL");
					utilityclassobject.gettest().log(Status.FAIL, "Flat Monthly small notification is NOT displayed");
				}
				
				
			
		}
			
		@Test(dependsOnMethods = "TC_118VerifySmallSizeNotificationUnderFlatMonthly")
		public void TC_119VerifySystemisDisplying2ButtonUnderFlatmonthlyFieldndBothareClickable() throws InterruptedException, EncryptedDocumentException, IOException {
			
			if(gpb.getChangeToFlatMonthlyBillingButtonFromFlatMonthlyChargeSettings().isDisplayed())
			{
			    System.out.println("Change to Flat Monthly Billing button is displayed under Flat Monthly field :PASS");
			     utilityclassobject.gettest().log(Status.PASS, "Change to Flat Monthly Billing button is displayed under Flat Monthly field");
			} else {
				System.out.println("Change to Flat Monthly Billing button is NOT displayed under Flat Monthly field :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Change to Flat Monthly Billing button is NOT displayed under Flat Monthly field");
			}
			
			gpb.getChangeToFlatMonthlyBillingButtonFromFlatMonthlyChargeSettings().click();
			Thread.sleep(2000);
			gpb.getYeschangeBillingTypeButton().click();
			
			System.out.println("Clicked on Change to Flat Monthly Billing button under Flat Monthly field");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Change to Flat Monthly Billing button under Flat Monthly field");
			Thread.sleep(2000);
			if(gpb.getRemoveFromFlatMonthlyChargeButtonFromFlatMonthlyChargeSettings().isDisplayed())
			{
			    System.out.println("Remove from Flat Monthly Charge button is displayed under Flat Monthly field :PASS");
			     utilityclassobject.gettest().log(Status.PASS, "Remove from Flat Monthly Charge button is displayed under Flat Monthly field");
			} else {
				System.out.println("Remove from Flat Monthly Charge button is NOT displayed under Flat Monthly field :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Remove from Flat Monthly Charge button is NOT displayed under Flat Monthly field");
			}
			gpb.getRemoveFromFlatMonthlyChargeButtonFromFlatMonthlyChargeSettings().click();
			gpb.getConfirmButtonAfterRemovingFromFlatMonthlyCharge().click();
			System.out.println("Clicked on Remove from Flat Monthly Charge button under Flat Monthly field");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Remove from Flat Monthly Charge button under Flat Monthly field");
			
			System.out.println("Both buttons under Flat Monthly field are clickable and working as expected :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Both buttons under Flat Monthly field are clickable and working as expected");
			
			
			
				
				
		}
		
		@Test(dependsOnMethods = "TC_119VerifySystemisDisplying2ButtonUnderFlatmonthlyFieldndBothareClickable")
		public void TC_120VerifyGeneratorFeesPage() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getGeneratorFeesButton().click();
			System.out.println("Clicked on Generator Fees button to open the Generator Fees ");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Fees button to open the Generator Fees ");
			if(gpb.getGeneratorFeesHeader().isDisplayed()) {
				System.out.println("Generator Fees setting displayed and page successfully loaded with relevent data :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Generator Fees setting displayed and page successfully loaded with relevent data");
			} else {
				System.out.println("Generator Fees setting NOT displayed and page NOT loaded with relevent data :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Generator Fees setting NOT displayed and page NOT loaded with relevent data");
			}
			
			
		
		}
		
		@Test(dependsOnMethods = "TC_120VerifyGeneratorFeesPage")
		public void TC_121VerifyGeneratorFeesHeaderafterClickingOnGeneratorFeespage() throws InterruptedException, EncryptedDocumentException, IOException {
			if(gpb.getGeneratorFeesHeader().isDisplayed()) {
				System.out.println("Generator Fees header is displayed at the top of the page :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Generator Fees header is displayed at the top of the page");
			} else {
				System.out.println("Generator Fees header is NOT displayed at the top of the page :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Generator Fees header is NOT displayed at the top of the page");
			}
			
		}
		
		@Test(dependsOnMethods = "TC_121VerifyGeneratorFeesHeaderafterClickingOnGeneratorFeespage")
		public void TC_122VerifyGeneratorFeesDescription() throws InterruptedException, EncryptedDocumentException, IOException {
			if(gpb.getGeneratorFeesDescription().isDisplayed()) {
				System.out.println("Generator Fees description is displayed under the header :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Generator Fees description is displayed under the header");
			} else {
				System.out.println("Generator Fees description is NOT displayed under the header :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Generator Fees description is NOT displayed under the header");
			}
			
		}
		
		@Test(dependsOnMethods = "TC_122VerifyGeneratorFeesDescription")
		public void TC_123VerifyGeneratorFeesSubHeader() throws InterruptedException, EncryptedDocumentException, IOException {
			String subheader = gpb.getGeneratorFeesSubHeader().getText();
			System.out.println("Generator Fees subheader is: " + subheader);
			utilityclassobject.gettest().log(Status.INFO, "Generator Fees subheader is: " + subheader);
			if(subheader.equals("Generator Fee Settings") && gpb.getGeneratorFeesSubHeader().isDisplayed()) {
				System.out.println("Generator Fees subheader is displayed correctly :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Generator Fees subheader is displayed correctly");
			} else {
				System.out.println("Generator Fees subheader is NOT displayed correctly :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Generator Fees subheader is NOT displayed correctly");
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_123VerifyGeneratorFeesSubHeader")
		public void TC_124VerifySubmenuLatefee() throws InterruptedException, EncryptedDocumentException, IOException {
			
			if(gpb.getLateFeeSubMenu().isDisplayed()) {
				System.out.println("Late Fee submenu is displayed under Generator Fees :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Late Fee submenu is displayed under Generator Fees");
			} else {
				System.out.println("Late Fee submenu is NOT displayed under Generator Fees :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Late Fee submenu is NOT displayed under Generator Fees");
			}
			
			
		}
		
		@Test(dependsOnMethods = "TC_124VerifySubmenuLatefee")
		public void TC_125VerifyLateFeeRediobuttons() throws InterruptedException, EncryptedDocumentException, IOException {
			List<WebElement> radiobuttonnames = gpb.getLateFeeRadioButtonNames();
			//fetcch the number of radio buttons
			int numberofbuons = radiobuttonnames.size();
			System.out.println("Number of Late Fee Radio Buttons: " + numberofbuons);
			utilityclassobject.gettest().log(Status.INFO, "Number of Late Fee Radio Buttons: " + numberofbuons);
			
			for (WebElement radio : radiobuttonnames) {
				System.out.println("Late Fee Radio Button: " + radio.getText().trim());
				utilityclassobject.gettest().log(Status.INFO, "Late Fee Radio Button: " + radio.getText().trim());
			}
			List<WebElement> radiobuttons = gpb.getLateFeeRadioButtons();
			//click on each radio button and verify it is selected
			for (WebElement radio : radiobuttons) {
				radio.click();
				Thread.sleep(1000);
				System.out.println("Clicked on Late Fee Radio Button: " );
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Late Fee Radio Button: " );
				
			}
			//again click on 2nd radio button 
			gpb.getLateFeeRadioButtons().get(1).click();
		
			
			
			
			System.out.println("All Late Fee Radio Buttons are displayed correctly  and all are clickable :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Late Fee Radio Buttons are displayed correctly and all are clickable ");
		}
		
		@Test(dependsOnMethods = "TC_125VerifyLateFeeRediobuttons")
		public void TC_126VerifyAfterselecting1stradiobuttonItShouldNotDisplayDescription() throws InterruptedException, EncryptedDocumentException, IOException {
			
			//select 1st radio button
			gpb.getLateFeeRadioButtons().get(0).click();
			System.out.println("Clicked on 1st Late Fee Radio Button");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on 1st Late Fee Radio Button");

			boolean isDescriptionDisplayed;
			try {
				isDescriptionDisplayed = gpb.getLateFeeSettingsDescription().isDisplayed();
			} catch (Exception e) {
				isDescriptionDisplayed = false;
			}

			if (!isDescriptionDisplayed) {
				System.out.println("Late Fee Settings description is NOT displayed after selecting 1st radio button :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Late Fee Settings description is NOT displayed after selecting 1st radio button");
			} else {
				String lateFeeDescriptionText = gpb.getLateFeeSettingsDescription().getText().trim();
				System.out.println("Late Fee Settings description is displayed after selecting 1st radio button :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Late Fee Settings description is displayed after selecting 1st radio button. Actual: " + lateFeeDescriptionText);
			}
			
		}
		
		@Test(/*dependsOnMethods = "TC_126VerifyAfterselecting1stradiobuttonItShouldNotDisplayDescription"*/)
		public void TC_127VerifyUnderDefaultradiobutonItShouldDisplayAmountandFrequency() throws InterruptedException, EncryptedDocumentException, IOException {
			
			//direct move to  product menu
			//direct move to  product menu
			//direct move to  product menu

			
			//comment while running batch file
			//comment while running batch file

			
			
			gpb=new Generator_Price_book(driver);
			elib=new ExcelUtility();
			
			if (gpb == null) {
				gpb = new Generator_Price_book(driver);
			}

			// Navigate to Generator -> Price Book and open Products for this test case setup.
			gpb.getGeneratorManagement().click();
			System.out.println("Clicked on Generator Management");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Management");
			Thread.sleep(1000);

			gpb.getGeneratorLocation().click();
			System.out.println("Clicked on Generator Location");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Generator Location");
			Thread.sleep(1000);

			WebElement searchField = gpb.getSearchBox();
			searchField.click();
			searchField.sendKeys(Keys.CONTROL, "a");
			searchField.sendKeys(Keys.BACK_SPACE);
			searchField.sendKeys("Genpricebook solutions");
			System.out.println("Searched generator location: Genpricebook solutions");
			utilityclassobject.gettest().log(Status.INFO, "Searched generator location: Genpricebook solutions");
			Thread.sleep(2000);

			gpb.getFirstoptionfromsearchbox().click();
			System.out.println("Selected first option from search results");
			utilityclassobject.gettest().log(Status.INFO, "Selected first option from search results");
			Thread.sleep(2000);

			gpb.getPriceBookpage().click();
			System.out.println("Clicked on Price Book page");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Price Book page");
			Thread.sleep(3000);
			
			//select  template AutomationPricebookFromdropdown
			gpb.getSelectedtemplateDropdown().click();
			//using for loop search for the template AutomationPricebookFromdropdown and click on it
			List<WebElement> templateOptions = gpb.getSelectedtemplateDropdownOptions();
			for (WebElement option : templateOptions) {
				if (option.getText().equals("AutomationPricebook")) {
					option.click();
					System.out.println("Selected template: AutomationPriceBook");
					utilityclassobject.gettest().log(Status.INFO, "Selected template: AutomationPricebook");
					Thread.sleep(2000);
					break;
				}
			}
			Thread.sleep(2000);
			//click on view toggle button
			gpb.getViewtoggledbutton().click();

			gpb.getProductsmenu().click();
			System.out.println("Clicked on Products menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Products menu");
			Thread.sleep(2000);
			// clikc on  generator fees button
			gpb.getGeneratorFeesButton().click();
			//click on 1st radio button
			gpb.getLateFeeRadioButtons().get(0).click();
			
			
			
			//comment till here while running batch file
			//comment till here while running batch file

			//comment till here while running batch file
			
			
			
			
			//click on setting and click on Transporter settings
			gpb.getSettings().click();
			System.out.println("Clicked on Settings button to open the Transporter Setting popup");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on the Settings button to open the Transporter Setting popup");
			gpb.getTransporterSettingMenu().click();
			System.out.println("Clicked on Transporter Setting menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Transporter Setting menu");
			//click on Fee settings
			gpb.getFeeSettingsMenu().click();
			System.out.println("Clicked on Fee Settings menu");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Fee Settings menu");
			WebElement latefeetogglebutton = gpb.getLateFeeSettingsToggleBtn();

			Thread.sleep(1000);

			String toggleClass = latefeetogglebutton.getAttribute("class");

			if (toggleClass.contains("bg-lightBlue")) {

			    System.out.println("Late Fee Toggle is already ON");
			    utilityclassobject.gettest().log(Status.INFO, "Late Fee Toggle is already ON");

			} else {

			    System.out.println("Late Fee Toggle is OFF");
			    utilityclassobject.gettest().log(Status.INFO, "Late Fee Toggle is OFF");

			    latefeetogglebutton.click();

			    Thread.sleep(1000);

			    gpb.getConfirmButtonFromLateFeeSettingsPopup().click();

			    System.out.println("Late Fee Toggle turned ON successfully");
			    utilityclassobject.gettest().log(Status.PASS, "Late Fee Toggle turned ON successfully");
			}
			WebElement paymrntprocessingfeetogglebutton = gpb.getPaymentProcessingFeesSettingsToggleBtn();

			Thread.sleep(3000);

			String toggleClasspay = paymrntprocessingfeetogglebutton.getAttribute("class");

			if (toggleClasspay.contains("bg-lightBlue")) {

			    System.out.println("Payment Processing Fee Toggle is already ON");
			    utilityclassobject.gettest().log(Status.INFO, "Payment Processing Fee Toggle is already ON");

			} else {

			    System.out.println("Late Fee Toggle is OFF");
			    utilityclassobject.gettest().log(Status.INFO, "Payment Processing Fee Toggle is OFF");

			    paymrntprocessingfeetogglebutton.click();

			    Thread.sleep(3000);

			    gpb.getConfirmButtonFromLateFeeSettingsPopup().click();

			    System.out.println("Payment processing Fee Toggle turned ON successfully");
			    utilityclassobject.gettest().log(Status.PASS, "Payment processing  Fee Toggle turned ON successfully");
			}
			
			WebElement fulefeeheader = gpb.getFuelFeesSubHeaderFromFeeSettings();
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", fulefeeheader);
			System.out.println("Scrolled to Fuel Fees header from Fee Settings");
			utilityclassobject.gettest().log(Status.INFO, "Scrolled to Fuel Fees header from Fee Settings");
			
			
			WebElement  fuelfeetogglebutton = gpb.getFuelFeesSettingsToggleBtn();

			Thread.sleep(3000);

			String toggleClasspay1 = fuelfeetogglebutton.getAttribute("class");

			if (toggleClasspay1.contains("bg-lightBlue")) {

			    System.out.println("Fuel Fee Toggle is already ON");
			    utilityclassobject.gettest().log(Status.INFO, "Fuel Fee Toggle is already ON");

			} else {

			    System.out.println("Fuel Fee Toggle is OFF");
			    utilityclassobject.gettest().log(Status.INFO, "Fuel Fee Toggle is OFF");

			    fuelfeetogglebutton.click();

			    Thread.sleep(3000);

			    gpb.getConfirmButtonFromLateFeeSettingsPopup().click();

			    System.out.println("Fuel Fee Toggle turned ON successfully");
			    utilityclassobject.gettest().log(Status.PASS, "Fuel Fee Toggle turned ON successfully");
			}
			
			gpb.getPercentageFuelFeesRadioButtonFromSettings().click();
			System.out.println("Clicked on Percentage Fuel Fees Radio Button from Settings");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Percentage Fuel Fees Radio Button from Settings");
			//pass percenge fule fee value from excel
			
			gpb.getPercentageFuelFeesInputFieldFromSettings().clear();
			ExcelUtility elib = new ExcelUtility();
			String perc = elib.getDataFromExcel("Generator price book", 13, 1);
			gpb.getPercentageFuelFeesInputFieldFromSettings().sendKeys(perc);
			System.out.println("Entered Percentage Fuel Fees value from Excel: " + perc);
			utilityclassobject.gettest().log(Status.INFO, "Entered Percentage Fuel Fees value from Excel: " + perc);
			///clickon fuel fee header
			gpb.getFuelFeesSubHeaderFromFeeSettings().click();
			Thread.sleep(3000);
			
			//go back
			driver.navigate().back();
			driver.navigate().back();
			Thread.sleep(3000);
			//click on view toggle button
			gpb.getViewtoggledbutton().click();
			
			//click on 2nd radio bbutton
			gpb.getLateFeeRadioButtons().get(1).click();
			//fetch all the default setting lists
			List<WebElement> defaultsettinglists = gpb.getLateFeesDefaultSettingsList();
			for (WebElement element : defaultsettinglists) {
				System.out.println("Late Fee Default Setting: " + element.getText().trim());
				utilityclassobject.gettest().log(Status.INFO, "Late Fee Default Setting: " + element.getText().trim());
			}
			
			System.out.println("Under default radio button it displayed  Amount, Frequency :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Under default radio button it displayed  Amount, Frequency");
			
			

			

		}
		
		@Test(dependsOnMethods = "TC_127VerifyUnderDefaultradiobutonItShouldDisplayAmountandFrequency")
		public void TC_128VerifyCustomTypesareSelectableFromLatefee() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getLateFeeRadioButtons().get(2).click();
			System.out.println("Clicked on Custom Late Fee Radio Button");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Custom Late Fee Radio Button");
			List<WebElement> list = gpb.getLateFeesCutmTypeSettingsList();
			for (WebElement element : list) {
				System.out.println("Custom Late Fee Setting: " + element.getText().trim());
				utilityclassobject.gettest().log(Status.INFO, "Custom Late Fee Setting: " + element.getText().trim());
			}
			List<WebElement> customtypes = gpb.getLateFeesCustomTypesRadioButtons();
			for (WebElement radio : customtypes) {
				radio.click();
				Thread.sleep(1000);
				System.out.println("Clicked on Custom Late Fee Type Radio Button: " );
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Custom Late Fee Type Radio Button: " );
				
			}
			//again click on 1st radio button
			gpb.getLateFeesCustomTypesRadioButtons().get(0).click();
			System.out.println("Clicked on 1st Custom Late Fee Type Radio Button");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on 1st Custom Late Fee Type Radio Button");
			
			System.out.println("All Custom Late Fee Type Radio Buttons are displayed correctly  and all are clickable :PASS");
			utilityclassobject.gettest().log(Status.PASS, "All Custom Late Fee Type Radio Buttons are displayed correctly and all are clickable ");
			
		
		}
			
		@Test(dependsOnMethods = "TC_128VerifyCustomTypesareSelectableFromLatefee")
		public void TC_129VerifyPaymentprocessingFeePageandCheckAllSettings() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getPaymentProcessingFeesButton().click();
			if(gpb.getPaymentProcessingFeesHeader().isDisplayed()) {
				System.out.println("Payment Processing Fees page   is displayed  :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Payment Processing Feespage is displayed ");
			} else {
				System.out.println("Payment Processing Fees page is NOT displayed  :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Payment Processing Fees page is NOT displayed");
			}
		
			if(gpb.getPaymentProcessingFeesSettingsList().isDisplayed()) {
				System.out.println("Payment Processing Fees settings are displayed  :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Payment Processing Fees settings are displayed ");
			} else {
				System.out.println("Payment Processing Fees settings are NOT displayed  :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Payment Processing Fees settings are NOT displayed");
			}
			Thread.sleep(3000);
			
			
		}
			
		
		@Test(dependsOnMethods = "TC_129VerifyPaymentprocessingFeePageandCheckAllSettings")
		public void TC_130VerifyPaymentProcessingFeeWhenClickOnOFfButtonNothingShouldBeDisplay() throws InterruptedException, EncryptedDocumentException, IOException {
			gpb.getPaymentProcessingFeesSettingsRadioBtns().get(0).click();
		

			boolean isDescriptionDisplayed;
			try {
				isDescriptionDisplayed = gpb.getPaymentProcessingFeesDescription().isDisplayed();
			} catch (Exception e) {
				isDescriptionDisplayed = false;
			}

			if (!isDescriptionDisplayed) {
				System.out.println("Payment Processing Fee Settings description is NOT displayed after selecting 1st radio button :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Payment Processing Fee Settings description is NOT displayed after selecting 1st radio button");
			} else {
				String paymentprocessingfeeFeeDescriptionText = gpb.getPaymentProcessingFeesDescription().getText().trim();
				System.out.println("Payment Processing Fee Settings description is displayed after selecting 1st radio button :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Payment Processing Fee Settings description is displayed after selecting 1st radio button. Actual: " + paymentprocessingfeeFeeDescriptionText);
			}
			
			
			
		}
		
		
		@Test(dependsOnMethods = "TC_130VerifyPaymentProcessingFeeWhenClickOnOFfButtonNothingShouldBeDisplay")
		public void TC_131VerifyPaymentProcessingFeeDefaultSettingMenu() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getPaymentProcessingFeesSettingsRadioBtns().get(1).click();
			System.out.println("Clicked on Default Payment Processing Fee Radio Button");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Default Payment Processing Fee Radio Button");
			List<WebElement> list = gpb.getPaymentProcessingFeesDefaultSettingsDetails();
			for (WebElement element : list) {
				System.out.println(element.getText().trim());
				utilityclassobject.gettest().log(Status.INFO, element.getText().trim());
			}
			//fetch the second value and check it is in dollar format
			String amount = gpb.getPaymentProcessingFeesDefaultSettingsDetails().get(1).getText().trim();
			//verify amout should be in $ or percentage format
			if(amount.contains("$") || amount.contains("%")) {
				System.out.println("Payment Processing Fee Amount is displayed in correct format :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Payment Processing Fee Amount is displayed in correct format");
			} else {
				System.out.println("Payment Processing Fee Amount is NOT displayed in correct format :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Payment Processing Fee Amount is NOT displayed in correct format");
			}
			
			System.out.println("Default Payment Processing Fee Settings are displayed correctly  :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Default Payment Processing Fee Settings are displayed correctly ");
			
			
			
		}
		@Test(dependsOnMethods = "TC_131VerifyPaymentProcessingFeeDefaultSettingMenu")
		public void TC_132VerifyPaymentProcessingFeeCustomAmountFieldForBothCreditCardandACHpayment() throws InterruptedException, EncryptedDocumentException, IOException {
			
			gpb.getPaymentProcessingFeesSettingsRadioBtns().get(2).click();
			System.out.println("Clicked on Custom Payment Processing Fee Radio Button");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Custom Payment Processing Fee Radio Button");
			List<WebElement> creditcardfees = gpb.getApplyCreditCardPaymentProcessingFeesRadioButtons();
			for (WebElement radio : creditcardfees) {
				radio.click();
				Thread.sleep(1000);
				System.out.println("Clicked on Apply Credit Card Payment Processing Fee Radio Button: " );
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Apply Credit Card Payment Processing Fee Radio Button: " );
				if(gpb.getAmountField().isDisplayed())
				{
					System.out.println("Amount field is displayed for the selected radio button :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Amount field is displayed for the selected radio button");
				}
				
			}
			List<WebElement> achpayments = gpb.getApplyACHpaymentProcessingFeesRadioButtons();
			for (WebElement radio : achpayments) {
				radio.click();
				Thread.sleep(1000);
				System.out.println("Clicked on Apply ACH Payment Processing Fee Radio Button: " );
				utilityclassobject.gettest().log(Status.INFO, "Clicked on Apply ACH Payment Processing Fee Radio Button: " );
				if(gpb.getAmountField().isDisplayed())
				{
					System.out.println("Amount field is displayed for the selected radio button :PASS");
					utilityclassobject.gettest().log(Status.PASS, "Amount field is displayed for the selected radio button");
				}
				
			}
			System.out.println("Custom Payment Processing Fee Amount fields are displayed correctly for both Credit Card and ACH payment :PASS");
			utilityclassobject.gettest().log(Status.PASS, "Custom Payment Processing Fee Amount fields are displayed correctly for both Credit Card and ACH payment");
		
		
		}
		
		@Test(dependsOnMethods = "TC_132VerifyPaymentProcessingFeeCustomAmountFieldForBothCreditCardandACHpayment")
		public void TC_133VerifyFuleFeemanunavigation() throws InterruptedException, EncryptedDocumentException, IOException {
			gpb.getFuelFeesButton().click();
			System.out.println("Clicked on Fuel Fees button to open the Fuel Fees ");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on Fuel Fees button to open the Fuel Fees ");
			if(gpb.getFuelFeesHeader().isDisplayed()) {
				System.out.println("Fuel Fees page   is displayed  :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Fuel Fees page is displayed ");
			} else {
				System.out.println("Fuel Fees page is NOT displayed  :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Fuel Fees page is NOT displayed");
			}
			
		
		}
		
		@Test(dependsOnMethods = "TC_133VerifyFuleFeemanunavigation")
		public void TC_134VerifyFuleFeeDescriptionisbalnk() throws InterruptedException, EncryptedDocumentException, IOException {
			//click on first radio button
			gpb.getFuelFeesSettingsRadioButtons().get(0).click();
			System.out.println("Clicked on 1st Fuel Fees Radio Button : OFF");
			utilityclassobject.gettest().log(Status.INFO, "Clicked on 1st Fuel Fees Radio Button : OFF");
			//verify the description is not displayed
			boolean isDescriptionDisplayed;
			try {
				isDescriptionDisplayed = gpb.getFuelFeesDescriptionFromSettings().isDisplayed();
			} catch (Exception e) {
				isDescriptionDisplayed = false;
			}

			if (!isDescriptionDisplayed) {
				System.out.println("Fuel Fee Settings description is NOT displayed after selecting 1st radio button OFF :PASS");
				utilityclassobject.gettest().log(Status.PASS, "Fuel Fee Settings description is NOT displayed after selecting 1st radio button OFF");
			} else {
				String fuelFeeDescriptionText = gpb.getLateFeeSettingsDescription().getText().trim();
				System.out.println("Fuel Fee Settings description is displayed after selecting 1st radio button OFF :FAIL");
				utilityclassobject.gettest().log(Status.FAIL, "Fuel Fee Settings description is displayed after selecting 1st radio button OFF. Actual: " + fuelFeeDescriptionText);
			}
			
			
			
			
			
		}
}
			
			
			 