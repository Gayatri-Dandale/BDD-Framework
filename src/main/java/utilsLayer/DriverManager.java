package utilsLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {

	
	private static ThreadLocal<WebDriver> td=new ThreadLocal<WebDriver>();
	
	private DriverManager()
	{
		
	}
	
	public static DriverManager getInstance() 
	{
		return new DriverManager();
		
	}
	
	public void setDriver(String drivername) 
	{
		
		WebDriver driver=null;
		
		if(drivername.equals("Chrome")) 
		{
			driver=new ChromeDriver();
		}
		
		else if(drivername.equals("Edge"))
		{
			System.setProperty("webdriver.edge.driver","D:\\Eclips-workspac-selenium-project\\UI_Automation_BDD-Framework5\\AllWebdrivers\\msedgedriver.exe");
			driver=new EdgeDriver();
		}
		
		else if (drivername.equals("incognito")) 
		{
			ChromeOptions opt= new ChromeOptions();
			opt.addArguments("--incognito");
			driver=new ChromeDriver(opt);
		}
		else if (drivername.equals("headless")) 
		{
			ChromeOptions opt= new ChromeOptions();
			opt.addArguments("--headless");
			driver=new ChromeDriver(opt);
		}
		else if (drivername.equals("disable-notifications")) 
		{
			ChromeOptions opt= new ChromeOptions();
			opt.addArguments("--disable-notifications");
			driver=new ChromeDriver(opt);
		}
		else 
		{
			throw new IllegalArgumentException("drivername is invalid"+drivername);
		}
		
		td.set(driver);
		
	}
	
	public WebDriver getDriver() 
	{
		return td.get();
	}
	
	
}
