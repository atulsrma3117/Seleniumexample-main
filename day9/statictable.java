package day9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class statictable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		int as = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("row = " + as);
		int ats = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("Column = " + ats);

		String atts = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[3]")).getText();
		System.out.println("read data = " + atts);
		for (int r = 2; r <= as; r++) {
			for (int c = 1; c <= ats; c++) {
				String attss = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[" + c + "]"))
						.getText();
				System.out.print(attss + "\t");

			}
			System.out.println();
		}

//print specific names form the static table
		for (int r = 2; r <= as; r++) {
			String authorname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[2]"))
					.getText();
			if (authorname.equals("Mukesh")) {
				String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[1]"))
						.getText();
				System.out.print(bookname + "\t" + authorname);

			}
			// total price of the books
			int total = 0;
			for (int p = 2; p <= as; p++) {
				String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + p + "]//td[4]"))
						.getText();
				total = total + Integer.parseInt(price);

			}
			System.out.println(total);

			break;
		}

	}

}
