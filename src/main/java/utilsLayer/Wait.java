package utilsLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import iHelper.IWait;

public class Wait implements IWait {

	private WebDriver driver;
	
	public Wait() 
	{
		driver=DriverManager.getInstance().getDriver();
		
	}
	
	public WebDriverWait getWait() 
	{
	return new WebDriverWait(driver , Duration.ofSeconds(30));	
	
	}
	
	
	@Override
	public WebElement visibilityOf(WebElement wb) {
		// TODO Auto-generated method stub
		return getWait().until(ExpectedConditions.visibilityOf(wb));
	}

	@Override
	public List<WebElement> visibilityOfAllElement(List<WebElement> listWb) {
		// TODO Auto-generated method stub
		return getWait().until(ExpectedConditions.visibilityOfAllElements(listWb));
	}

	@Override
	public WebElement elementToBeClickable(WebElement wb) {
		// TODO Auto-generated method stub
		return getWait().until(ExpectedConditions.elementToBeClickable(wb));
	}

	@Override
	public Alert alertIsPresent() {
		// TODO Auto-generated method stub
		return getWait().until(ExpectedConditions.alertIsPresent());
	}

}
