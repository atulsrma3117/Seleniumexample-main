package day20;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import day12.newtablink;

public class dataprovider {
	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.manage().window().maximize();

	}

	@Test(dataProvider = "ld")
	void login(String email, String Pass) throws InterruptedException {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(Pass);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		boolean boo = driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/h2[1]")).isDisplayed();
		if (boo == true) {
			driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/aside[1]/div[1]/a[13]")).click();
			Assert.assertTrue(true);
		} else {

			Assert.fail();

		}
	}

	@AfterClass
	void close() {
		driver.close();
	}

	@DataProvider(name = "ld",indices = {0,3})
	Object[][] logindata() {
		Object data[][] = {

				{ "abc311227@yopmail.com", "Admine51%%" }, { "abc3117111@yopmail.com", "Admine51111%%" },
				{ "abc113117@yopmail.com", "Admine511%%" }, { "abc3117@yopmail.com", "Admine51%%" }

		};
		return data;

	}
}
