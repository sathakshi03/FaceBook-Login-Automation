package Facebook;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class SignUp {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor jse;    
    // Locators
    private By createAccountBtn = By.linkText("Create new account");
    private By firstNameField = By.id("_R_1cl2p4jikacppb6amH1_");
    private By lastNameField = By.id("_R_1kl2p4jikacppb6amH1_");
    private By mobileField = By.id("_R_6ad8p4jikacppb6amH1_");
    private By dayDropdown = By.xpath("(//*[name()='svg'][@class='x1lliihq x2lah0s x1k90msu x2h7rmj x1qfuztq x198g3q0 xxk0z11 xvy4d1p'])[2]\r\n"
    		+ " ");
    private By monthDropdown = By.xpath("(//*[name()='svg'][@class='x1lliihq x2lah0s x1k90msu x2h7rmj x1qfuztq x198g3q0 xxk0z11 xvy4d1p'])[3]");
    private By yearDropdown = By.xpath("(//*[name()='svg'][@class='x1lliihq x2lah0s x1k90msu x2h7rmj x1qfuztq x198g3q0 xxk0z11 xvy4d1p'])[4]");
    private By genderDropdown = By.xpath("(//*[name()='svg'][@class='x1lliihq x2lah0s x1k90msu x2h7rmj x1qfuztq x198g3q0 xxk0z11 xvy4d1p'])[6]");
    private By signUpBtn = By.xpath("//span[contains(text(),'Submit')]");
    private By mobileError = By.xpath("//div[@id='_R_6ad8p4jikacppb6am_']//span");
    private By passwordError = By.xpath("//div[@id='_R_clap4jikacppb6am_']//span"); 
    public SignUp(WebDriver driver, WebDriverWait wait) { //Constructor
        this.driver = driver;
        this.wait=wait;
        jse= (JavascriptExecutor) driver;
    }
    // Actions to be performed
    //To Open Sign-Up Form
    public void openSignUpForm() throws InterruptedException {
    	wait.until(ExpectedConditions.elementToBeClickable(createAccountBtn)).click();  
    }
    //Enter First Name
    public void enterFirstName(String fname) throws InterruptedException {
    	Thread.sleep(2000);
    	wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(fname);
    }
    //Enter Last Name
    public void enterLastName(String lname) {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).sendKeys(lname);
    }
    //Enter Mobile
    public void enterMobile(String mobile) {
        driver.findElement(mobileField).sendKeys(mobile);
    }
    // To Select Day
    public void selectDay(int day) throws InterruptedException {	
    	wait.until(ExpectedConditions.elementToBeClickable(dayDropdown)).click();
    	Thread.sleep(2000);
    	List<WebElement> divs=driver.findElements(By.xpath("(//div[@class='xu96u03 xm80bdy x10l6tqk x13vifvy'])[1]"));
    	if(divs.size()!=0){
    		WebElement notePop=driver.findElement(By.xpath("(//div[@role='none'])[2]"));
    		jse.executeScript("arguments[0].click();", notePop);
    	}
    	wait.until(ExpectedConditions.elementToBeClickable(dayDropdown)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='_r_1___"+(day-1)+"']//div[text()='"+day+"']"))).click();
    }
    //To Select Month
    public void selectMonth(String month) {
    	wait.until(ExpectedConditions.elementToBeClickable(monthDropdown)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(text(),'"+month+"')])[1]"))).click();
    }
    //To Select Year
    public void selectYear(String year) {
    	wait.until(ExpectedConditions.elementToBeClickable(yearDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'"+year+"')]"))).click();
    }
    //To Select Gender
    public void selectGender(String gender) throws InterruptedException {
    	Thread.sleep(2000);
    	wait.until(ExpectedConditions.elementToBeClickable(genderDropdown)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='"+gender+"']"))).click();	
    }
    //To Click Sign Up
    public void clickSignUp() {
    	wait.until(ExpectedConditions.elementToBeClickable(signUpBtn)).click();
    }
    //To Get Mobile Error
    public String getMobileError() {
        try {
        	return wait.until(ExpectedConditions.visibilityOfElementLocated(mobileError)).getText();
        } catch (Exception e) {
            return "Mobile error not found.";
        }
    }
    //To Get Password Error
    public String getPasswordError() {
        try {
        	return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
        } catch (Exception e) {
            return "Password not found.";
        }
    }
}