package seleniumProject.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class ThankyouPage extends AbstractComponent{

	WebDriver driver;
	public ThankyouPage(WebDriver driver) 
	{

		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//tr[3]/td[@class='em-spacer-1']/label")
	List<WebElement> orders;
	
	public void orderDetails()
	{
		orders.stream().forEach(s->System.out.println("Order ID is "+s.getText()));
	}

}
