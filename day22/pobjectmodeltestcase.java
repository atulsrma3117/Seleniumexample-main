package day22;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import day12.newtablink;

public class pobjectmodeltestcase {
	WebDriver driver;

	@BeforeClass
	void setup() {
		 driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}

	@Test(priority = 1)
	void testcase() {
		pobjectmodel po = new pobjectmodel(driver);
		po.username("admin");
		po.password("admin");
		po.click();
	}
	
	@Test(priority = 2)
	void testcase1() {
		Assert.assertEquals(driver.getTitle(), "orange");
	}
	
	

	@AfterClass
	void close() {
		driver.close();
	}
}
