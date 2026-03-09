package tests;
import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils.ConfigReader;
import utils.WebDriverFactory;
import utils.ExtentManager;
public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    @BeforeSuite
    public void initReport() {
        extent = ExtentManager.getInstance();
    }
    @BeforeMethod
    public void setUp(Method method) {
        test = extent.createTest(method.getName());
        driver = WebDriverFactory.createDriver();
        driver.manage().window().maximize();
        // faster element detection
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(ConfigReader.get("url"));
    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @AfterSuite
    public void tearDownReport() {
        if (extent != null) {
            extent.flush();}
        }
    }
