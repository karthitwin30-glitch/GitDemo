package seleniumProject.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import seleniumProject.TestComponents.BaseTest;
import seleniumProject.pageObjects.ProductPage;

public class ErrorValidationTest extends BaseTest{
	
	@Test(groups= {"ErrorHandling"})
	public void errorValidation()
	{
		ProductPage pdt=lp.login("karthitwin30@gmail.com","sdfasdf");
		Assert.assertEquals("Incorrect email or password.", lp.getErrormsg());

	}

}
