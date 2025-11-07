package day1;

import org.openqa.selenium.chrome.ChromeDriver;

public class firsttestcase {

	public static void main(String[] args) throws InterruptedException {
		//lunch browser
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.opencart.com");
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		if(title.equals("Your Store")) {
			System.out.println("Passed");
		}else {
			System.out.println("Filed");
		}
		driver.close();
	}

}
