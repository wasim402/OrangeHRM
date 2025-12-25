package com.orangehrm.test;

import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;

public class DummyTest2 extends BaseClass{
	@Test
	public void dummyTest2() {
		
		String title=driver.getTitle();
		assert title.equals("AI Scriptless Automation Testing Tool | FireFlink"):"Test Failed - Title is Not Matching";
		
		System.out.println("Test Passed - Title is Matching");
	}

}
