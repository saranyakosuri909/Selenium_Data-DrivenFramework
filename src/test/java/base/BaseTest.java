package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseTest {
	
public WebDriver driver;
public FileInputStream fis1;
public Properties configProp;

@BeforeTest

public void fileSetUp() throws IOException 
{
	 fis1 = new FileInputStream("src\\test\\resources\\properties\\config.properties");
	 configProp = new Properties();
	 configProp.load(fis1);
}

	
	@BeforeMethod
	
	public void setUp() 
	{
		String browserName = configProp.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("firefox")){
			
			driver = new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("Edge")){
			
			driver = new EdgeDriver();
		}
		
		//driver.get("https://adactinhotelapp.com/");
		driver.get(configProp.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(configProp.getProperty("implicitwait"))));
		
	}
	
@AfterMethod
	
	public void tearDown() 
{
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.quit();
		
	}

}
