 import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Saucedemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
	        driver.get("https://www.saucedemo.com/");

	        // 1. Locate Username + Password + Login
	        WebElement username = driver.findElement(By.id("user-name"));
	        WebElement password = driver.findElement(By.id("password"));
	        WebElement loginBtn = driver.findElement(By.id("login-button"));

	        username.sendKeys("standard_user");
	        Thread.sleep(1000);
	        password.sendKeys("secret_sauce");
	        Thread.sleep(1000);
	        loginBtn.click();

	        // 2. Print page title
	        String title = driver.findElement(By.className("title")).getText();
	        System.out.println("Page title is: " + title);

	        Thread.sleep(1000);
	        // 3. Print all products
	        List<WebElement> products = driver.findElements(By.className("inventory_item_name"));
	        for (WebElement p : products) {
	            System.out.println(p.getText());
	        }

	        Thread.sleep(1000);
	        // 4. Validate Add to Cart buttons
	        List<WebElement> addButtons = driver.findElements(By.xpath("//button"));
	        for (WebElement b : addButtons) {
	            System.out.println(b.isEnabled());
	            Thread.sleep(1000);
	        }

	        driver.quit();
		
	}

}
