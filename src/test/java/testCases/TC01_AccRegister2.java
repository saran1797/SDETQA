package testCases;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;


import pageObjects.Register_Page;
import utilities.TestBaseClass;


public class TC01_AccRegister2 extends TestBaseClass{
 
	Logger logger = (Logger) LogManager.getLogger(TC01_AccRegister2.class);
  
	@Test (groups = "sanity")
	public void validateTC02() {
		
		logger.info("******Test Started");
		Register_Page rp = new Register_Page(driver);
		rp.setfirstname(randomstrings());
		logger.info("setted first name");
		System.out.println();
		rp.setlastname(randomstrings());
		rp.setaddress(randomstrings() + "@gmail.com");
		rp.setcity(randomstrings());
		logger.info("setted city");
		rp.setState(randomstrings());
		String pcode = randomnumeric();
		System.out.println(pcode);
		rp.setpincode(randomnumeric());
		rp.setcustomerssn(randomstrings());
		String username = randomstrings();
		System.out.println(username);
		rp.setusername(username);
		String password = randomstrings();
		System.out.println(password);
		rp.setpwd(password);
		
		rp.setconfirmpwd(password);
		logger.info("confirmed password");
		
		logger.info("*********Test Completed******");
	}
    
 
	



	}
