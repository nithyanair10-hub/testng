package testng;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class Demo {

	static int a = 10;
	static ArrayList b = new ArrayList();
	
	@Before
	public void setUp()  {
		a = 15;
		b.add(a);
	}

	@Test
	public void test() {
		a = a+20;
		System.out.println(a);
		System.out.println(b);
	}
	@Test
	public void test1() {
		a = a+30;
		System.out.println(a);
		System.out.println(b);
	}

}
