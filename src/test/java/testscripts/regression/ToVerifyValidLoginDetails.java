package testscripts.regression;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ToVerifyValidLoginDetails extends BaseTest{
	
	@Test
	
	public void toVerifyLoginDetailsTest() {
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("veera1234");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Techm@123");
		driver.findElement(By.xpath("//input[@name='login']")).click();
		
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
		
	}
	
	

}
