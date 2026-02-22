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
import org.testng.annotations.Test;

public class DataProviderPrep {
    
	WebDriver driver;
	
	@BeforeMethod
	public void launchApp() 
	{
		ChromeOptions options = new ChromeOptions();
	    Map<String, Object> prefs = new HashMap<>();
	    prefs.put("credentials_enable_service", false);
	    prefs.put("profile.password_manager_enabled", false);
	    options.setExperimentalOption("prefs", prefs);
	    options.addArguments("--incognito");
	        

		driver = new ChromeDriver(options);
		driver.manage().window().maximize();	
	}
	
	@BeforeMethod
	public void navigateApp()
	{
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/login");
	}
	
	
	@Test
	public void testCase1()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", userField);

			userField.sendKeys("practice");
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", passwordField);

			passwordField.sendKeys("SuperSecretPassword!");
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit-login")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", loginBtn);
		loginBtn.click();
		wait.until(ExpectedConditions.urlContains("secure"));
		Assert.assertTrue(driver.getCurrentUrl().contains("secure"));
		System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText());
		WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class=\"icon-2x icon-signout\"]")));
		Assert.assertTrue(logoutBtn.isDisplayed());
		logoutBtn.click();
	}
	
	@Test
	public void testCase2()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", userField);

			userField.sendKeys("wrongUser");
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", passwordField);

			passwordField.sendKeys("SuperSecretPassword!");
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit-login")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", loginBtn);
		loginBtn.click();
		String status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
		Assert.assertTrue(status.toLowerCase().contains("password is invalid"));
		System.out.println(status);
	}
	
	@Test
	public void testCase3()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", userField);

			userField.sendKeys("practice");
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", passwordField);

			passwordField.sendKeys("WrongPassword");
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit-login")));
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", loginBtn);
		loginBtn.click();
		String status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
		Assert.assertTrue(status.toLowerCase().contains("password is invalid"));
		System.out.println(status);
	}
	
	  @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }}
	     
}