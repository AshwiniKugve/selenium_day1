package test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTest {
	public static void main(String[] args) throws InterruptedException {
  
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.t-mobile.com/cell-phones");
        driver.manage().window().maximize();

        WebElement e = driver.findElement(By.className("tnt25287box"));
        e.click();
        WebElement e1= driver.findElement(By.id("upf-card-title-195950626179"));
        e1.click();
       // e.sendKeys("dell laptop i7");
       // searchBox.submit();
        
        Thread.sleep(3000);
    }
    
}
