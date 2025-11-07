package day10;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datepicker {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("03/14/2025");
		// method 2
		String year = "2025";
		String month = "September";
		String day = "27";

		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		while (true) {
			String curntmnth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']\r\n")).getText();
			String curntyearh = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if (curntmnth.equals(month) && curntyearh.equals(year)) {

				break;

			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		List<WebElement> dates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td"));

		for (WebElement dt : dates) {
			if (dt.getText().equals(day)) {
				dt.click();
				break;
			}

		}
	}
}
