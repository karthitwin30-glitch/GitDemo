package seleniumProject.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import seleniumProject.TestComponents.BaseTest;
import seleniumProject.pageObjects.CartPage;
import seleniumProject.pageObjects.CheckoutPage;
import seleniumProject.pageObjects.OrderPage;
import seleniumProject.pageObjects.ProductPage;
import seleniumProject.pageObjects.ThankyouPage;

public class Ecommerce extends BaseTest{
	
	@Test(dataProvider="credentials",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException
	{
		
//		ProductPage pdt=new ProductPage(driver);
//		CartPage cp=new CartPage(driver);
//		CheckoutPage chk=new CheckoutPage(driver);
//		ThankyouPage tk=new ThankyouPage(driver);		
//		lp.goTo("https://rahulshettyacademy.com/client");

		//Landing page
		ProductPage pdt=lp.login(input.get("email"),input.get("password"));
		//Product page
		CartPage cp=pdt.addTocart(input.get("product"));
		//CartPage cp=pdt.addTocartStreams(pdtname);
		//Cart page
		CheckoutPage chk=cp.checkStatus();
		//Checkout page
		ThankyouPage tk=chk.placeOrder();
		//Thankyou page
		tk.orderDetails();

	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void pdtverify() throws InterruptedException
	{
		ProductPage pdt=lp.login("karthitwin30@gmail.com","Karthi123");
		OrderPage op=lp.orders();
		Thread.sleep(4000);
		Assert.assertEquals("iphone 13 pro", op.productName("iphone 13 pro"));
		
	}
	
	@DataProvider(name="credentials")
	public Object[][] getData() throws IOException
	{
	
		List<HashMap<String,String>> data=getJsonData(System.getProperty("user.dir")+"\\src\\test\\java\\seleniumProject\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
//	Object[][] obj= 
//	{
//		{"karthitwin30@gmail.com","Karthi123","ADIDAS ORIGINAL"},
//		{"shetty14@gmail.com","Shetty123","ZARA COAT 3"}
//	};

}
