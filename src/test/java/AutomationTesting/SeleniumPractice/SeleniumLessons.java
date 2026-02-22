package AutomationTesting.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class SeleniumLessons
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.leafground.com/file.xhtml");
		
//		WebElement testing = driver.findElement(By.xpath("//input[@id=\"male\"]/parent::form/preceding-sibling::p[3]/child::input"));
//		testing.sendKeys("Aathi");
//		WebElement button = driver.findElement(By.xpath("//button[@id=\"idOfButton\"]"));
//		button.click();
//		WebElement radio = driver.findElement(By.xpath("//input[@value=\"male\"]"));
//		radio.click();
//		WebElement checkbox = driver.findElement(By.xpath("//input[@class=\"Automation\"]"));
//		checkbox.click();
//		WebElement checkbox1 = driver.findElement(By.xpath("//div[@id=\"commonWebElements\"]/child::form[2]/child::input[2]"));
//		checkbox1.click();
//	
//		WebElement dropdown = driver.findElement(By.id("testingDropdown"));
//		Select sl = new Select(dropdown);
//		//sl.selectByValue("database");
//		//sl.selectByIndex(3);
//		sl.selectByVisibleText("Manual Testing");
//		Thread.sleep(3000);
//		sl.deselectByIndex(0);
//		sl.deselectAll();		
		
	    WebElement upload = driver.findElement(By.xpath("//input[@id=\"j_idt88:j_idt89_input\"]"));
	    upload.sendKeys("C:\\Users\\subas\\Downloads\\xpath techniques2 (3).txt");
	}
}