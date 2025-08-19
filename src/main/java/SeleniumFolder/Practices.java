package SeleniumFolder;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practices {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://techbeamers.com/websites-to-practice-selenium-webdriver-online/");
		driver.switchTo().newWindow(WindowType.WINDOW);	
		String title=driver.getTitle();
		System.out.println(title);
		
		driver.findElement(By.id(""));
		driver.findElements(By.id(""));
		
		Set<Cookie> cookiesSet=driver.manage().getCookies();
		for(Cookie c:cookiesSet)
			System.out.println(c.getValue());
	}
}
