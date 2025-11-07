package day18;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class annotation2 {
	@BeforeSuite
	void befores() {
		System.out.println("beforesuite");
	}
	@AfterSuite
	void afterclass() {
		System.out.println("aftersuite");
	}
}
