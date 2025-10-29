package utilsLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import iHelper.ISelect;

public class SelectDropdown implements ISelect {

	private Wait wait=new Wait();
	public Select getSelect(WebElement wb) 
	{
		return new Select(wait.visibilityOf(wb));
		
	}
	
	@Override
	public void selectByVisisbleText(WebElement wb, String idOrName) {
		// TODO Auto-generated method stub
		getSelect(wb).selectByVisibleText(idOrName);
	}

	@Override
	public void selectByValue(WebElement wb, String value) {
		// TODO Auto-generated method stub
		getSelect(wb).selectByValue(value);
	}

	@Override
	public void selectByIndex(WebElement wb, int index) {
		// TODO Auto-generated method stub
		getSelect(wb).selectByIndex(index);
	}

}
