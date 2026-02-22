package AutomationTesting.SeleniumPrep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumPrep1 {
	
	public static void main (String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		username.sendKeys("student");
		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		password.sendKeys("Password123");
		WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
		submit.click();
		WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("max-width")));
		if(dashboard.isDisplayed())
		{
			System.out.println(dashboard.getText());
		}
		else
		{
			System.out.println("Dashboard is empty");
		}
		driver.quit();
			
	}

}
