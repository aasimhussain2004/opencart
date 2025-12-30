package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI; // Added this import
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions; // Added this import
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups= {"Sanity","Regression","Master"})
    @Parameters({"os", "browser"})
    public void setUp(String os, String browser) throws IOException, java.net.URISyntaxException // Added exception
    {
        // 1. Load Config.properties
        FileReader file = new FileReader("./src//test//resources//config.properties");
        p = new Properties();
        p.load(file);
        
        logger = LogManager.getLogger(this.getClass());

        // 2. CHECK EXECUTION ENVIRONMENT (Remote vs Local)
        if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            
            // os logic 
            if(os.equalsIgnoreCase("windows")) {
                capabilities.setPlatform(Platform.WIN11);
            }
            else if (os.equalsIgnoreCase("mac")) {
                capabilities.setPlatform(Platform.MAC);
            }
            else if (os.equalsIgnoreCase("linux")) {
                capabilities.setPlatform(Platform.LINUX);
            }
            else {
                System.out.println("No matching OS");
                return;
            }
            
            // browser logic
            switch(browser.toLowerCase()) {
                case "chrome": capabilities.setBrowserName("chrome"); break;
                case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
                case "firefox": capabilities.setBrowserName("firefox"); break;
                default: System.out.println("No matching browser"); return;
            }
            
            // Connect to the Grid URL (FIXED DEPRECATION ERROR)
            // Using URI.create to avoid the deprecated URL constructor
            driver = new RemoteWebDriver(new URI("http://localhost:4444/wd/hub").toURL(), capabilities);
        }
        else if(p.getProperty("execution_env").equalsIgnoreCase("local"))
        {
            // Local Execution Logic
            switch(browser.toLowerCase()) {
                case "chrome": 
                    // FIXED CHROME CRASH (Added ChromeOptions)
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--remote-allow-origins=*");
                    driver = new ChromeDriver(options); 
                    break;
                    
                case "edge": driver = new EdgeDriver(); break;
                case "firefox": driver = new FirefoxDriver(); break;
                default : System.out.println("Invalid browser name"); return;    
            }
        }

        // Common Setup
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }
    
    // ... Keep the rest of your methods (tearDown, randomString, etc.) exactly as they are ...
    
    @AfterClass(groups= {"Sanity","Regression","Master"})
    public void tearDown() 
    {
        driver.quit();
    }
    
    public String randomstring() {
        return RandomStringUtils.randomAlphabetic(5);
    }
    
    public String randomnumbers() {
        return RandomStringUtils.randomNumeric(10);
    }
    
    public String randomAlphaNumeric() {
        return (RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(4));
    }
    
    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String target = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(target);
        source.renameTo(targetFile);
        return target;
    }
}