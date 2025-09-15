package testng;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class demo1 {

	@BeforeClass
	public static void setUpBeforeClass() {
		System.out.println(1);
	}
	@After
	public void before() {
		System.out.println(3);
	}
	@Test
	public void test() {
		System.out.println(5);
	}
	@Before
	public void after() {
		System.out.println(4);
	}
	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		System.out.println(2);
	}

	

	

}
