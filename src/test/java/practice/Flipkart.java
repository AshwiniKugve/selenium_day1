package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'_1psv1zeb9 ')])[2]")));
				//(//div[contains(@class,'_1psv1zeb9 ')])[2]
		driver.findElement(By.xpath("//div[contains(text(),'Mobiles')]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//div[contains(text(),'iPhone ')]")).click();
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		
		
		driver.findElement(By.xpath("//img[contains(@src,'9fb03bc33273a6d1.png')]")).click();
		String memory=driver.findElement(By.xpath("(//div[@class='v1zwn21k v1zwn25 _1psv1zeb9 _1psv1ze0 _1psv1ze99'])[3]")).getText();
		System.out.println(memory);
		
	}
}
