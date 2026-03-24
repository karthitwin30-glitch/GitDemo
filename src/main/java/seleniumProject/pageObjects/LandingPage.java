package seleniumProject.pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumProject.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Page Factory
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(xpath="//input[@id='login']")
	WebElement login;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement error;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement orderpage;
	
	public void goTo(String url)
	{
		driver.get(url);

	}
	
	public ProductPage login(String mail, String pwd)
	{
		email.sendKeys(mail);
		password.sendKeys(pwd);
		login.click();
		ProductPage pdt=new ProductPage(driver);
		return pdt;
	}
	
	public String getErrormsg()
	{
		waitTime(By.cssSelector("[class*='flyInOut']"));
		return error.getText();
	}
	

	public OrderPage orders()
	{
		orderpage.click();
		OrderPage op=new OrderPage(driver);
		return op;
	}
	

	


}
