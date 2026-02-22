package TestngTutorial;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SeliniumTestNG {
    
	WebDriver driver;

	@BeforeMethod()
	public void launchApp()
	{
		ChromeOptions options = new ChromeOptions();
	    Map<String, Object> prefs = new HashMap<>();
        options.setExperimentalOption("prefs", prefs);
	    options.addArguments("--incognito");

		driver = new ChromeDriver(options);
		driver.manage().window().maximize();	
		driver.manage().deleteAllCookies();	
		driver.get("https://practice.expandtesting.com/login");
	}
	
	@Test(dataProvider="userCred")
	public void testCase1(String username, String password)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()",userField);
		userField.clear();
	    userField.sendKeys(username);

		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		js.executeScript("arguments[0].scrollIntoView()",passwordField);
		passwordField.clear();
		passwordField.sendKeys(password);
		
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit-login")));
		js.executeScript("arguments[0].scrollIntoView()",loginBtn);
		loginBtn.click();
		
		if(driver.getCurrentUrl().contains("/secure"))
		{
			Assert.assertTrue(driver.getCurrentUrl().contains("secure"));
			System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText());
			WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class=\"icon-2x icon-signout\"]")));
			Assert.assertTrue(logoutBtn.isDisplayed());
			logoutBtn.click();
		}
		else
		{
			WebElement status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
			System.out.println(status.getText());
		}
	}
	
	@DataProvider(name="userCred")
	public static Object[][] dataSet()
	{
		return new Object[][]
				{
			         {"practic","SuperSecretPassword!"},
			         {"practice","SuperSecretPassword!"},
			         {"practice","WrongPassword"}
				};
	}
		
	@AfterMethod
	public void tearDown() 
	    {
	       driver.quit();
	    }
	     
}