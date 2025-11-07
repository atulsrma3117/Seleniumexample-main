package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class csslocaters {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com");
		// tag#id
		// driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("java");
//tag.classname
		// driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("j1ava");
		// tag attributes
		//driver.findElement(By.cssSelector("input[name='q']")).sendKeys("j21ava");
//tag class attribute
		driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("j213ava");

	}

}
