package day18;

import org.apache.commons.exec.LogOutputStream;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Annotations {
	/*@BeforeClass
	void beforeclass() {
		System.out.println("Beforeclass");
	}
	@AfterClass
	void afterclass() {
		System.out.println("Afterclass");
	}
	
  @BeforeMethod
  public void login() {
	  System.out.println("login");
  }
  @Test
  void Search() {
	  System.out.println("search");
  }
  @Test
  void advancesearch() {
	  System.out.println("advance search");
  }
  @AfterMethod
  void logout() {
	  System.out.println("logout");
  }*/
  @AfterTest
  void aftertest() {
	  System.out.println("AfterTest");
  }
}
