package day6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkboxalert {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://testautomationpractice.blogspot.com/");
driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Pnkj");
//driver.findElement(By.xpath("//input[@id='sunday']")).click();
List<WebElement> tyu=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
/*for(int i =0;i<3;i++) {
	tyu.get(i).click();
}*/
for(int i =4;i<tyu.size();i++) {
	tyu.get(i).click();
}
Thread.sleep(3000);
for(WebElement t:tyu) {
	if(t.isSelected()){
		
	
	t.click();
}
	
}}
	}
