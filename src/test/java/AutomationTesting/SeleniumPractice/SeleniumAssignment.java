package AutomationTesting.SeleniumPractice;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumAssignment {

	public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		WebElement username=driver.findElement(By.xpath("//input[@id=\"username\"]"));
		username.sendKeys("rahulshettyacademy");
		
		WebElement password=driver.findElement(By.xpath("//input[@id=\"password\"]"));
		password.sendKeys("Learning@830$3mK2");
		
		WebElement radiobutton=driver.findElement(By.xpath("//div[@class=\"form-check-inline\"]/child::label[2]/span[2]"));
		radiobutton.click();
	    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.id("okayBtn"))).click();
	
		WebElement dropdown = driver.findElement(By.xpath("//select[@class=\"form-control\"]"));
		Select sl = new Select(dropdown);
		sl.selectByIndex(2);
		
		WebElement conditions = driver.findElement(By.xpath("//input[@id=\"terms\"]"));
		conditions.click();
		
		WebElement signin = driver.findElement(By.id("signInBtn"));
		signin.click();
	}

}
