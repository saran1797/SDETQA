package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import testBaseClass.DriverBaseClass;

public class Register_Page extends DriverBaseClass{
	
	public Register_Page(WebDriver driver) {
		super(driver);	// TODO Auto-generated constructor stub
	}
	
@FindBy(xpath="//input[@id='customer.firstName']")
WebElement txtfirstname;

@FindBy(xpath="//input[@id='customer.lastName']")
WebElement txtlastname;

@FindBy(xpath="//input[@id='customer.address.street']")
WebElement txtaddress;


@FindBy(xpath="//input[@id='customer.address.city']")
WebElement txtcity;

@FindBy(xpath="//input[@id='customer.address.state']")
WebElement txtstate;

@FindBy(xpath="//input[@id='customer.address.zipCode']")
WebElement txtZipCode;


@FindBy(xpath="//input[@id='customer.phoneNumber']")
WebElement txtphonenumber;

@FindBy(xpath="//input[@id='customer.ssn']")
WebElement txtCustomerssn;

@FindBy(xpath="//input[@id='customer.username']")
WebElement txtUsername;


@FindBy(xpath="//input[@id='customer.password']")
WebElement txtpassword;

@FindBy(xpath="//input[@id='repeatedPassword']")
WebElement txtconfirmpassword;

@FindBy(xpath="(//input[@type='submit'])[2]")
WebElement btnclicksubmit;



public void setfirstname(String firstname) {
	// TODO Auto-generated method stub
  txtfirstname.sendKeys(firstname);
  
}

public void setlastname(String lastname) {
	// TODO Auto-generated method stub
  txtlastname.sendKeys(lastname);
  
}

public void setaddress(String address) {
	// TODO Auto-generated method stub
  txtaddress.sendKeys(address);
  
}

public void setcity(String city) {
	// TODO Auto-generated method stub
  txtcity.sendKeys(city);
  
}

public void setState(String state) {
	// TODO Auto-generated method stub
  txtstate.sendKeys(state);
}

public void setpincode(String zipcode) {
	// TODO Auto-generated method stub
  txtZipCode.sendKeys(zipcode);
  
}

 

public void setphonenumber(String phnumber) {
	// TODO Auto-generated method stub
  txtphonenumber.sendKeys(phnumber);
  
}

public void setcustomerssn(String customerssn) {
	// TODO Auto-generated method stub
  txtCustomerssn.sendKeys(customerssn);
  
}

public void setusername(String username) {
	// TODO Auto-generated method stub
  txtUsername.sendKeys(username);
  
}

public void setpwd(String pwd) {
	// TODO Auto-generated method stub
  txtpassword.sendKeys(pwd);
  
}
public void setconfirmpwd(String confirmpwd) {
	// TODO Auto-generated method stub
  txtconfirmpassword.sendKeys(confirmpwd);
  
}
public void settclick() {
	// TODO Auto-generated method stub
  btnclicksubmit.click();
  
}

}
