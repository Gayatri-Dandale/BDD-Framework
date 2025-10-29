package iHelper;

import org.openqa.selenium.WebElement;

public interface ISelect {

	void selectByVisisbleText(WebElement wb,String idOrName);
	void selectByValue(WebElement wb,String value);
	void selectByIndex(WebElement wb, int index);
	
}
