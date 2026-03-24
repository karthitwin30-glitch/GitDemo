package seleniumProject.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumProject.pageObjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage lp;
	
	public WebDriver initialiseDriver() throws IOException
	{
		Properties prop=new Properties();
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\seleniumProject\\resources\\GlobalData.properties");
		prop.load(file);
		
		String browser=prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("Chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();

		}
		else if(browser.equalsIgnoreCase("Firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		else 
		{
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		return driver;

	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApp() throws IOException
	{
		driver=initialiseDriver();
		lp=new LandingPage(driver);
		//Landing page
		lp.goTo("https://rahulshettyacademy.com/client");
		return lp;
	}
	
	public List<HashMap<String, String>> getJsonData(String filePath) throws IOException 
	{
		String jsoncontent=FileUtils.readFileToString(new File(filePath),
				StandardCharsets.UTF_8);
		
		//String to hashmap using Jackson databind dependency
		
		ObjectMapper mp=new ObjectMapper();	
		
		List<HashMap<String, String>> data=mp.readValue(jsoncontent, new TypeReference<List<HashMap<String,String>>>(){
			
		});
		return data;
	}
	
	
	
	@AfterMethod(alwaysRun=true)
	public void close() throws InterruptedException
	{
		driver.quit();	
	}
	
	

}
