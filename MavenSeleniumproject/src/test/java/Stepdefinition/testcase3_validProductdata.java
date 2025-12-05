package Stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import PageObject.productdata;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import utilities.Report;
import utilities.screenshot;

public class testcase3_validProductdata extends Report{
	
productdata pd=new productdata(hooks.driver);
	

	@When("User select valid start data and select valid insurance sum")
	public void user_select_valid_start_data_and_select_valid_insurance_sum() {
		 pd.selectStartdate();
		 pd.selectInsurancesum();
	}
	@When("select valid Damage Insurance and select valid Optional Products")
	public void select_valid_damage_insurance_and_select_valid_optional_products() {
		 pd.selectDamageinsurance();
		 pd.selectOptionalproduct();
	    
	}
	@When("click next with valid product data")
	public void click_next_with_valid_product_data() {
		 pd.clickPNext();
	}
	@Then("System navigates to next price option module")
	public void system_navigates_to_next_price_option_module() throws IOException {
		Report.logger=Report.extent.startTest("Test6");
		String title=hooks.driver.getTitle();
		boolean expResult=true,actResult=title.equals("Select Price Option")? true:false;
		try {
		assertEquals(actResult, expResult);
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
