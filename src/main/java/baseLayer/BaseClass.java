package baseLayer;

import org.openqa.selenium.WebDriver;

import utilsLayer.DriverManager;
import utilsLayer.Element;
import utilsLayer.RadioButton;
import utilsLayer.SelectDropdown;
import utilsLayer.WebDriverUtils;

public class BaseClass {

	protected WebDriver driver;
	protected Element element;
	protected SelectDropdown dropdown;
	protected RadioButton radiobutton;
	protected WebDriverUtils webdriver;
	public BaseClass()
	{
	 driver=DriverManager.getInstance().getDriver();
	 element =new Element();
	 dropdown=new SelectDropdown();
	 radiobutton=new RadioButton();
	 webdriver=new WebDriverUtils();
	}
	
	
}
