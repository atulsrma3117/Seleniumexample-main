package day8;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement rr = driver.findElement(By.xpath("//select[@id='country']"));
		Select rr1 = new Select(rr);
	//	rr1.selectByVisibleText("Germany");
		//rr1.selectByValue("germany");
		//rr1.selectByIndex(3);
	List<WebElement> option=	rr1.getOptions();
		System.out.println(option.size());
		for(int i=0;i<=option.size();i++) {
			System.out.println(option.get(i).getText());
		}
	}

}
