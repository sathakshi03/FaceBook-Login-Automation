package Facebook;
public class FacebookSignUp extends BaseTest {
    public static void main(String[] args) throws InterruptedException {
        FacebookSignUp test = new FacebookSignUp();
        test.runTest();
    }
    public void runTest() throws InterruptedException {
        setUp();
        ExplicitWaitDec();  
        SignUp signup = new SignUp(driver,wait);
        // Opening the form
        signup.openSignUpForm();
        // Filling details
        signup.enterFirstName("Sathakshi");
        signup.enterLastName("Gilakamsetti");
        // Select DOB
        signup.selectDay(15);       
        signup.selectMonth("August");         
        signup.selectYear("2003");    
        // Select gender
        signup.selectGender("Female");
        //MobileNumber
        signup.enterMobile("987654321");     
        // Submit
        signup.clickSignUp();
        // Print errors
        System.out.println("Mobile Error: " + signup.getMobileError());
        signup.clickSignUp();
        System.out.println("Password Error: " + signup.getPasswordError());
        Thread.sleep(5000);      
        driver.quit();
    }
}

