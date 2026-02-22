package TestngTutorial;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestngPrep {
	
	WebDriver driver;
	
	@BeforeClass
	public void startbrowser()
	{
		driver = new ChromeDriver();
		System.out.println("==============Browser started==============");
	}
	
	@Test(priority=1)
	public void navigate()
	{
		
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("practice-test-login"));
		System.out.println("Navigated to the login page successfully");
	}
	
	@Test(dependsOnMethods="navigate()",priority=2)
	public void loginPage()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		username.sendKeys("student");
		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		password.sendKeys("Password123");
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
		boolean status = driver.findElement(By.className("post-title")).isDisplayed();
		Assert.assertTrue(status);
		System.out.println("Login is successful");
		
	}
	
	@Test(dependsOnMethods="loginPage()",priority=3)
	public void dashboard()
	{
		Assert.assertTrue(driver.findElement(By.id("menu-primary-items")).isDisplayed());
		System.out.println("Login page is displayed");
	}
	
	@Test(dependsOnMethods="dashboard()",priority=4)
	public void logoutPage()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement submit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Log out']")));
		submit.click();
		boolean status = driver.findElement(By.xpath("//h2[text()='Test login']")).isDisplayed();
		Assert.assertTrue(status);
		System.out.println("Logout is successful");
	}
	
	@AfterClass
	public void closebrowser()
	{
		driver.quit();
		System.out.println("================Browser closed=================");
	}

}
