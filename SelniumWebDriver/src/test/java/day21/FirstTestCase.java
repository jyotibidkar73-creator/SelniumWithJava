package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.print("Hello");	      
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
	}

}
