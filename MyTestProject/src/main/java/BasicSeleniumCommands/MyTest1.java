package BasicSeleniumCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyTest1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Webdriver is interface which extends to childclass chromedriver
		
		 driver.navigate().to("https://www.google.com/");
		 driver.manage().window().maximize();
		 
		 Thread.sleep(3000);
		 driver.navigate().back();
		 

}
}