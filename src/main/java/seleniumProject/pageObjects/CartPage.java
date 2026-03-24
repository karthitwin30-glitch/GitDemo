package seleniumProject.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='cart']")
	WebElement ckt;
	
	@FindBy(css=".totalRow button")
	WebElement checkout;
	
	public CheckoutPage checkStatus() throws InterruptedException
	{
		List<WebElement> chktname=ckt.findElements(By.xpath(".//h3"));
		List<WebElement> status=ckt.findElements(By.xpath("//p[@class='stockStatus']"));
		
		System.out.println(chktname.size());
		
		for(int i=0;i<chktname.size();i++)
		{
			String title=chktname.get(i).getText();
			String stock=status.get(i).getText();
			
			System.out.println("Status of the product "+title+" is "+stock);
		}
		
		Thread.sleep(30000);
		checkout.click();
		CheckoutPage chk=new CheckoutPage(driver);
		return chk;
	}

	
	

}
