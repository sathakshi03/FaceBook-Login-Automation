package Facebook;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
public class BaseTest {
	protected WebDriver driver;
    protected WebDriverWait wait;

    public void setUp() {
        driver = new ChromeDriver();   
        driver.manage().window().maximize();
        //Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.facebook.com/");
    }   
    public void ExplicitWaitDec() {
    	//Explicit wait
    	 wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}