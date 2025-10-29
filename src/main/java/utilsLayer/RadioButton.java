package utilsLayer;

import java.util.List;

import org.openqa.selenium.WebElement;

import iHelper.IRadio;

public class RadioButton implements IRadio{

	private Wait wait=new Wait();
	@Override
	public void selectValue(List<WebElement> listWb, String expectedValue) {
		// TODO Auto-generated method stub
		
		for(WebElement value:wait.visibilityOfAllElement(listWb)) 
		{
			String actualValue=value.getText();
			if(actualValue.equals(expectedValue))
			{
				value.click();
				break;
			}
		}
		
	}

}
