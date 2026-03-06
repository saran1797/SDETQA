package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.github.javafaker.Faker;

public class TestBaseClass {

	public Logger logger;

	public static WebDriver driver;
	public Properties prop;

	@BeforeMethod (groups ={"smoke","sanity"})
	public void setup() throws IOException {
		
		FileReader file = new FileReader("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(file);

		Logger logger = LogManager.getLogger(this.getClass());

		/*
		 * switch(br.toLowerCase()) { case "chrome" : driver =new ChromeDriver(); break;
		 * case "edge" : driver =new EdgeDriver(); break; default :
		 * System.out.println("Invalid Browser"); return;
		 */

		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(prop.getProperty("url")); //reading url from properties file
		driver.manage().window().maximize();

	}

	@AfterMethod (groups ="smoke")
	public void teardown() {
		// TODO Auto-generated method stub
		driver.quit();
	}

	public String randomstrings() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('a', 'z').build();

		String random = generator.generate(5);
		return random;
	}

	public String randomnumeric() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('0', '9').build();

		String random = generator.generate(10);
		return random;
	}
	
	public String faker() {
		// TODO Auto-generated method stub
          Faker faker = new Faker();
          
          String firstName = faker.name().firstName();
      
          return firstName;
	}
}
