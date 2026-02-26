package testBaseClass;

import java.time.Duration;

import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.commons.text.RandomStringGenerator;

public class DriverBaseClass {

	private WebDriver driver;

	public DriverBaseClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		
		PageFactory.initElements(driver,this);
	}
	
}