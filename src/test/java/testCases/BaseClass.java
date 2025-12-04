package testCases;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import io.github.bonigarcia.wdm.WebDriverManager;
public class BaseClass {
	
	public static WebDriver driver;
	public Properties p;
	
	@Parameters({"browser"})
	@BeforeClass(groups= {"Sanity","Regression", "Master"})
	public void setUp(String br) throws IOException {
		
		//loading config.properties file 
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		String browserName=System.getProperty("browser")!=null ? System.getProperty("browser"):p.getProperty("browser");
		if(browserName.contains("chrome")) {
			
			if(browserName.contains("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver=new ChromeDriver();
				
			}
			else if(browserName.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				driver=new EdgeDriver();
			}
			else if(browserName.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver=new FirefoxDriver();
			}
			else {
				System.out.println("Invalid browser");
			}
			
			
		}
	/*	switch( br.toLowerCase()) {		
		
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		break;
		case "firefox":
			driver=new FirefoxDriver();
		break;
		case "edge":
			driver=new EdgeDriver();
		break;
		default:
			System.out.println("Invalid browser");
		return;
 		
		}*/
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	@AfterClass(groups= {"Sanity","Regression", "Master"})
	public void tearDown()	{
		driver.quit();
	}

	public String randomeString(){
		String generatedstring=RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
		}
	public String randomeNumber() {
		String generatednumber=RandomStringUtils.randomNumeric(10);
		return generatednumber;
		}
	
	public String randomeAlphaNumberic() {
		String generatedstring=RandomStringUtils.randomAlphabetic(3);
		String generatednumber=RandomStringUtils.randomNumeric(3);
		return (generatedstring+"@"+generatednumber);
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp +".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}

}
