package Stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import PageObject.insurancedata;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import utilities.Report;
import utilities.screenshot;

public class testcase2_invalidIinsurancedata extends Report{
insurancedata id=new insurancedata(hooks.driver);
	

	
    @When("User enter invalid First Name {string} and enter invalid last name {string}")
	public void user_enter_invalid_first_name_and_enter_invalid_last_name(String fname, String lname) {
		id.enterFirstname(fname);
	    id.enterLastname(lname);
	    
	}
	@When("select invalid dob and select invalid country")
	public void select_invalid_dob_and_select_invalid_country() {
		id.selectDOB();
	    id.selectCountry();
	   
	}
	@When("enter invalid zipcode {string} and select invalid occupation and select invalid hobbies")
	public void enter_invalid_zipcode_and_select_invalid_occupation_and_select_invalid_hobbies(String zipcode) {
		id.enterZipcode(zipcode);
	    id.selectOccupation();
	    id.selectHobby();
	    
	}
	@When("click next with invalid insurant data")
	public void click_next_with_invalid_insurant_data() {
		 id.clickINext();
		
	}
	@Then("System display error message for insurance data")
	public void system_display_error_message_for_insurance_data() throws IOException {
		Report.logger=Report.extent.startTest("Test5");
		String title=hooks.driver.getTitle();
		boolean expResult=false,actResult=title.equals("Enter Product Data")? true:false;
		System.out.println(title+" "+actResult);
		try {
		 assertEquals(actResult, null);
		Report.logger.log(LogStatus.PASS, "Test is pass");
		Allure.step("Valid Login Passed");
		}
		catch(AssertionError e) {
			Report.logger.log(LogStatus.FAIL, "Test is Fail");
			screenshot.bugScreenshot(hooks.driver);
			Allure.addAttachment("Valid Login Failed", e.getMessage());
			//throw e;
		}
		finally {
			Report.extent.endTest(Report.logger);
		}
	   
	}


}
