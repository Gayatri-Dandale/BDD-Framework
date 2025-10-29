package pageLayer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import baseLayer.BaseClass;

public class GovermentRegister extends BaseClass {
	
	@FindBy(id="ctl00_ContentPlaceHolder1_ddlTitle")
	WebElement Title;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtFName")
	WebElement fisdtName;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtLName")
	WebElement sirname;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtAddress")
	WebElement adress;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtCity")
	WebElement city;
	@FindBy(id="ctl00_ContentPlaceHolder1_ddlCountry")
	WebElement country;
	@FindBy(id="ctl00_ContentPlaceHolder1_ddlState")
	WebElement state;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtNationality")
	WebElement nationality;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtPinCode")
	WebElement pincode;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtEmail")
	WebElement email;
	@FindBy(id="ctl00_ContentPlaceHolder1_txtMobileNum")
	WebElement mobileNo;
	@FindBys(@FindBy(xpath="//input[@type='radio']/following-sibling::label"))
	List<WebElement> usertype;
	
	
	public GovermentRegister()
	{
		PageFactory.initElements(driver,this);
	}
	
	//Associated Methods
	
	public void userEnterTitleFirstNameAndLastName(String title,String fname,String lname) 
	{
		dropdown.selectByVisisbleText(Title, title);
		element.sendKeys(fisdtName, fname);
		element.sendKeys(sirname, lname);
	}
	
	public void userEnterAdressAndCity(String add,String cityy) 
	{
		element.sendKeys(adress, add);
		element.sendKeys(city, cityy);
	}
	
	public void userSelectCountrytAndState(String countryy,String statee) 
	{
		dropdown.selectByVisisbleText(country, countryy);
		dropdown.selectByVisisbleText(state, statee);
	}
	public void userselectNationalityAndZip(String nationalityy, String zipp) 
	{
		element.clear(nationality);
		element.sendKeys(nationality, zipp);
		element.sendKeys(pincode, zipp);
	}
	
	public void userEnterMailAndMobileNo(String mail, String phoneNOO)
	{
		element.sendKeys(email, mail);
		element.sendKeys(mobileNo, phoneNOO);
	}
	public void userSelectUserType(String userTypee) 
	{
		radiobutton.selectValue(usertype, userTypee);
	}
	
	public void userValidateCurrentURL() 
	{
		webdriver.getCurrentUrl();
	}

	
	
	
	
}
