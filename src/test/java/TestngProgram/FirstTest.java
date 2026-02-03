package TestngProgram;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FirstTest {
	
	@BeforeSuite
	public void bs() {
		System.out.println("before suit");
	}
	
	@AfterSuite
	public void as() {
		System.out.println("after suit");
	}
	@BeforeTest
	public void bt() {
		System.out.println("before each test");
	}
	
	@AfterTest
	public void at() {
		System.out.println("after each test");
	}
	@BeforeClass
	public void bc() {
		System.out.println("before each class");
	}
	
	@AfterClass
	public void ac() {
		System.out.println("after each class");
	}
	
	@BeforeMethod
	public void bm() {
		System.out.println("before each method");
	}
	
	@AfterMethod
	public void am() {
		System.out.println("after each method");
	}
	@Test(groups= "regression",dependsOnMethods="test2")
	public void test1() {
		System.out.println("Test case 1");
	}
	
	@Test(groups="sanity")
	@Parameters({"x","y"})
	public void test2(int a, int b) {
		System.out.println("Test case 2");
		System.out.println(a+b);
	}
	
	@Test(groups="regression")
	public void test3() {
		System.out.println("Test case 3");
	}
}
