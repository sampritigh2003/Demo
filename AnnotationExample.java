package SELENIUM_PACKAGE;

import org.testng.annotations.AfterMethod; 

import org.testng.annotations.BeforeMethod; 

import org.testng.annotations.BeforeTest; 

import org.testng.annotations.Test; 


public class AnnotationExample {
	 
	 

	 @Test 

	 public void testC() { 

	 System.out.println("TestC: Default priority test case"); 

	 } 

	 

	 

	@Test(priority = 2) 

	public void testA() { 

	System.out.println("TestA: Priority 2"); 

	} 

	 

	@Test(priority = 1) 

	public void testB() { 

	System.out.println("TestB: Priority 1"); 

	} 

	 

	 @BeforeTest 

	 public void beforeTest() { 

	 System.out.println("BeforeTest: Runs once before all tests in the suite."); 

	 } 

	 

	 @BeforeMethod 

	 public void beforeMethod() { 

	 System.out.println("BeforeMethod: Runs before each @Test method."); 

	 } 

	 

	 @AfterMethod 

	 public void afterMethod() { 

	 System.out.println("AfterMethod: Runs after each Test method."); 

	 } 

	 

	} 

