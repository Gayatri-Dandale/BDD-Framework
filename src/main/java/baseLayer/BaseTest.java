package baseLayer;

import java.time.Duration;

import utilsLayer.DriverManager;
import utilsLayer.WebDriverUtils;

public class BaseTest {

	static  WebDriverUtils webdriver;
	public static  void setUp(String drivername) 
	{
		
		DriverManager.getInstance().setDriver(drivername);
		webdriver=new WebDriverUtils();
		webdriver.get("https://copyright.gov.in/UserRegistration/frmNewUser.aspx");
		webdriver.maximize();
		webdriver.implicitlyWait(Duration.ofSeconds(30));
		webdriver.pageLoadTimerOut(Duration.ofSeconds(20));
		//webdriver.deleteAllCookies();
	}
	
}
