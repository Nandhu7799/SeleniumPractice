package AutomationTesting.SeleniumPractice;

//import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class TestngPractice 
{
	public static void main(String[] args)
	{
		String name1 = "AATHI";
		String name2="aathi";
		
		//Assert.assertEquals(name1,name2);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(name1, name2);
		System.out.println("Hi");
		soft.assertAll();
		System.out.println("Hi all");
	}

}
