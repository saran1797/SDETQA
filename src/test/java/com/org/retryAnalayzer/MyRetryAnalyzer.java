package com.org.retryAnalayzer;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetryAnalyzer implements IRetryAnalyzer {
	int count =0;
	int maxtry =3;
	
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		
		
	
		while(count<maxtry) {
			count++;
			return true;
		}
		return false;
	}

}
