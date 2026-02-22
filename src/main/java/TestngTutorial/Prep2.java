package TestngTutorial;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Prep2 {
	
	WebDriver driver;
	
	@BeforeMethod
	public void launchApp()
	{
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	@Test(dataProvider="userCred")
	public void login(String userName, String password)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		userNameField.sendKeys(userName);
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		passwordField.sendKeys(password);
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		loginBtn.click();
		if(driver.getCurrentUrl().contains("dashboard"))
		{
			Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
			System.out.println("Login Successfull");
		}
		else
		{
			WebElement status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Invalid credentials']")));
			System.out.println(status.getText());
		}
	}
	
	
	@DataProvider(name="userCred")
	public static Object[][] dataSet()
	{
		return new Object[][]
				{
			        {"admin","admin"},
			        {"Adm","Admin123"},
			        {"Admin","admin123"}
				};
	}
	
	
	@AfterMethod
	public void exitApp()
	{
		driver.quit();
	}

}
