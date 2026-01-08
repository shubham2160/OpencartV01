package testBase;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"Regression", "Sanity", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException{
		
		//loding config.properties
		FileReader file =  new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		String s = p.getProperty("appURL").trim();
		System.out.println("reading from properties file: "+ s);
		
		 logger = LogManager.getLogger(BaseClass.class);
		 //running tests on selenium grid
		 if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			 DesiredCapabilities cap = new DesiredCapabilities();
			 
			 //set OS
			 
			 if(os.equalsIgnoreCase("windows")) {
				 cap.setPlatform(Platform.WIN11);
			 }
			 
			 else if(os.equalsIgnoreCase("mac")) {
				 cap.setPlatform(Platform.WIN11);
			 }
			 else {
				 System.out.println("No matching OS");
				 return;
			 }
			 
			 //browser
			 
			 if(br.equalsIgnoreCase("chrome")) {
				 cap.setBrowserName("chrome");
			 }
			 else if(br.equalsIgnoreCase("edge")) {
				 cap.setBrowserName("MicrosoftEdge");
			 }
			 else{
				 System.out.println("No matching browser");
			 }
			 
			 driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
			
		 }
		 
		 //running locally
		 
		 if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			 if(br.equalsIgnoreCase("chrome")) {
				 driver = new ChromeDriver();
			 }
			 else if(br.equalsIgnoreCase("edge")) {
				 driver = new EdgeDriver();
			 }
			 else if(br.equalsIgnoreCase("firefox")) {
				 driver = new FirefoxDriver();
			 }
			 else {
			 System.out.println("Invalid browser"); 
			 return;
			 }
		 }
		 
//		switch(br)
//		{
//		case "chrome": driver = new ChromeDriver();
//		case "edge": driver = new EdgeDriver();
//		case "firefox": driver = new FirefoxDriver();
//		default: System.out.println("Invalid browser"); 
//		return;
//		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//here URL is coming from config.properties file
		driver.get(s);
//		Thread.sleep(30000);
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Regression", "Sanity", "Master"})
	public void tearDown() {
		driver.close();
	}
	
	//some methods to create random strings, nums, emails for using within test
	public String randomeString() {
		String generatedString= RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomeNumber() {
		String generatedString= RandomStringUtils.randomNumeric(10);
		return generatedString;
	}
	
	public String randomAlphaNum(){
		String str = RandomStringUtils.randomAlphabetic(5);
		String num = RandomStringUtils.randomNumeric(10);
		
		return(str +"@"+ num);
	}
}
