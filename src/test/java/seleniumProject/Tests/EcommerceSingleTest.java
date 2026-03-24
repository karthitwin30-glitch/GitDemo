package seleniumProject.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EcommerceSingleTest {
	
	@Test
	public void test() throws InterruptedException, IOException
	{

		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		

		
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
		driver.findElement(By.id("userEmail")).sendKeys("karthitwin30@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Karthi123");
		driver.findElement(By.xpath("//input[@id='login']")).click();

	
		List<WebElement> pdt=driver.findElements(By.xpath("//h5[@style='text-transform: uppercase;']"));
		List<WebElement> cart=driver.findElements(By.xpath("//button[@class='btn w-10 rounded']"));
		
		//Using conventional method
		for(int i=0;i<pdt.size();i++)
		{
			String name=pdt.get(i).getText();
			if(name.equalsIgnoreCase("iphone 13 pro"))
			{
				Thread.sleep(3000);
				cart.get(i).click();
				break;
			}
		}
		
		//wait for the page to load
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
		
		//Using streams
		WebElement prod=pdt.stream().filter(s->s.getText().equals("ADIDAS ORIGINAL")).findFirst().orElse(null);
		prod.findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
	
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		
		
		WebElement ckt=driver.findElement(By.xpath("//div[@class='cart']"));
		List<WebElement> chktname=ckt.findElements(By.xpath(".//h3"));
		List<WebElement> status=ckt.findElements(By.xpath("//p[@class='stockStatus']"));
		
		System.out.println(chktname.size());
		
		for(int i=0;i<chktname.size();i++)
		{
			String title=chktname.get(i).getText();
			String stock=status.get(i).getText();
			
			System.out.println("Status of the product "+title+" is "+stock);
		}
		
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
		List<WebElement> ctylist=driver.findElements(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted']"));
		
		WebElement country=ctylist.stream().filter(s->s.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		country.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
		
		
//		
		List<WebElement> orders=driver.findElements(By.xpath("//tr[3]/td[@class='em-spacer-1']/label"));
		orders.stream().forEach(s->System.out.println("Order ID is "+s.getText()));
		
		driver.close();
		
	}

}
