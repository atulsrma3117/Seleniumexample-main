package day18;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation1 {
	@Test
	void beforeclass() {
		System.out.println("test");
	}
	@BeforeTest
	void afterclass() {
		System.out.println("beforetest");
	}
	
}
