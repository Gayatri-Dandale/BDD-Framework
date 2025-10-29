package stepDefination;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import baseLayer.BaseTest;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageLayer.GovermentRegister;
import utilsLayer.DriverManager;

public class GovermentStepDefination {

	static GovermentRegister register;
	
	static WebDriver driver;
	@AfterStep
	public void screenshot(Scenario scenario) 
	{
		driver=DriverManager.getInstance().getDriver();
		TakesScreenshot ts=(TakesScreenshot)driver;
		byte[] source=ts.getScreenshotAs(OutputType.BYTES);
		scenario.attach(source,"image/png",scenario.getName());
	}
	
	@Given("user is on register page of goverment website")
	public void user_is_on_register_page_of_goverment_website() {
		BaseTest.setUp("Chrome");
	}

	@When("user enter title as {string} and firstname as {string} and lastname as {string}")
	public void user_enter_title_as_and_firstname_as_and_lastname_as(String titel, String fanme, String lname) {
	    register=new GovermentRegister();
	    register.userEnterTitleFirstNameAndLastName(titel, fanme, lname);
	}

	@When("user adresss as {string} and town as {string}")
	public void user_adresss_as_and_town_as(String adress, String city) {
	    register.userEnterAdressAndCity(adress, city);
	}

	@When("user select  contrii as {string} and statee as {string}")
	public void user_select_contrii_as_and_statee_as(String country, String state) {
	    register.userSelectCountrytAndState(country, state);
	}

	@When("user select nationalityy as {string} and zip as {string}")
	public void user_select_nationalityy_as_and_zip_as(String nationality, String zipcode) {
	    register.userselectNationalityAndZip(nationality, zipcode);
	}

	@When("user enter mail as {string} and Number As {string}")
	public void user_enter_mail_as_and_number_as(String mailid, String mobileno) {
	    register.userEnterMailAndMobileNo(mailid, mobileno);
	}

	@When("user select UserButton as {string}")
	public void user_select_user_button_as(String userbutton) {
	    register.userSelectUserType(userbutton);
	}

	@When("user validate currentURL")
	public void user_validate_current_url() {
	    register.userValidateCurrentURL();
	}
}
