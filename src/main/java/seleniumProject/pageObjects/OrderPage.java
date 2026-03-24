package seleniumProject.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{

	WebDriver driver;
	
	public OrderPage(WebDriver driver) 
	{
		
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover ng-star-inserted']/tbody/tr/td[2]")
	List<WebElement> table;
	
	public String productName(String name)
	{
		WebElement pdt=table.stream().filter(s->s.getText().equals(name)).findFirst().orElse(null);
		return pdt.getText();
		
	}
	

}
