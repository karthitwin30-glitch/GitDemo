package seleniumProject.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class ProductPage extends AbstractComponent{
	
	WebDriver driver;
	
	public ProductPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//h5[@style='text-transform: uppercase;']")
	List<WebElement> pdt;
	
	@FindBy(xpath="//button[@class='btn w-10 rounded']")
	List<WebElement> cart;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartpage;
	
	public CartPage addTocart(String product) throws InterruptedException
	{
		waitTime(By.id("toast-container"));
		//Using conventional method
		for(int i=0;i<pdt.size();i++)
		{
			String name=pdt.get(i).getText();
			if(name.equalsIgnoreCase(product))
			{
				Thread.sleep(3000);
				cart.get(i).click();
				break;
			}
		}
		Thread.sleep(3000);
		cartpage.click();
		CartPage cp=new CartPage(driver);
		return cp;
	}
	
	public CartPage addTocartStreams(String pdtname) throws InterruptedException
	{
		
		waitTime(By.id("toast-container"));
		
		//Using streams
		WebElement prod=pdt.stream().filter(s->s.getText().equalsIgnoreCase(pdtname)).findFirst().orElse(null);
		prod.findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
		Thread.sleep(3000);
		
		cartpage.click();
		CartPage cp=new CartPage(driver);
		return cp;
		
	}

}
