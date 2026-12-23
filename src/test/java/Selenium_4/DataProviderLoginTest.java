package Selenium_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderLoginTest {
	
	 WebDriver driver;
	 
	 @BeforeMethod
		public void setUp() throws InterruptedException {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.saucedemo.com/");
			Thread.sleep(1500);
	 }
	 
	@DataProvider(name = "credentials"	)
	public Object[][] getData() {
		
		return new Object[][] {
		{"standard_user", "secret_sauce", "Products"},
		{"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."},
		{"problem_user", "secret_sauce", "Products"},
	};
}
	@Test(dataProvider = "credentials")
	public void loginTest(String username, String password,
	                      String expectedResult) {

	    driver.findElement(By.id("user-name")).sendKeys(username);

	    driver.findElement(By.id("password")).sendKeys(password);

	    driver.findElement(By.id("login-button")).click();

//if-else conditon applied with assertion
	    if (expectedResult.equals("Products")) {
	        Assert.assertEquals(
	            driver.findElement(By.className("title")).getText(),expectedResult);
	    } else {
	        Assert.assertEquals(driver.findElement(By.cssSelector("h3[role='alert']")).getText(), expectedResult);
	    }
	}

	@AfterMethod
	public void teardown() {
	    driver.quit();
	}
}
