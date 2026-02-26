package testBaseClass;

import org.testng.annotations.Test;

import testCases.TC01_AccRegister;

public class TestNG_Class {

	@Test(priority = -1)
	public void tc001() {
		// TODO Auto-generated method stub
  System.out.println("tc001");
	}

	@Test(priority = -1)
	public void tc002() {
		// TODO Auto-generated method stub
  System.out.println("tc002");
	}
	
	@Test(groups =  "hh")
	public void tc003() {
		// TODO Auto-generated method stub
  System.out.println("tc003");
	}
	
	@Test(priority = 2)
	public void tc004() {
		// TODO Autgenerated method stub
  System.out.println("tc004");
	}
	
	@Test(priority = 3)
	public void tc005() {
		// TODO Auto-generated method stub
  System.out.println("tc005");
	}
	
	@Test
	public void tc006() {
		// TODO Auto-generated method stub
  System.out.println("tc006");
	}
}
