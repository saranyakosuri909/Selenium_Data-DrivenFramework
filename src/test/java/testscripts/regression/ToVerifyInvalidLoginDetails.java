package testscripts.regression;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ToVerifyInvalidLoginDetails extends BaseTest{
	
	@Test
	public void toVerifyValidUserNameValidPassword() 
	{
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("veera1234");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Techm@123");
        driver.findElement(By.xpath("//input[@name='login']")).click();

        Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
		
	}
	
	@Test
	
	public void toVerifyValidUserNameInValidPassword() 
	{
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("veera1234");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("1234");
        driver.findElement(By.xpath("//input[@name='login']")).click();

        Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	
	@Test
	
	public void toVerifyInValidUserNameValidPassword() 
	{
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("veera12349");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Techm@123");
        driver.findElement(By.xpath("//input[@name='login']")).click();

        Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	
	@Test
	
	public void toVerifyInValidUserNameInValidPassword() 
	{
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("veera12345");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Techm@1234");
        driver.findElement(By.xpath("//input[@name='login']")).click();

        Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	
	

}
