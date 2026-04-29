package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConfigReader {

    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 👉 Click anywhere to close login popup
        driver.findElement(By.tagName("body")).click();

        // 👉 Wait and click Cabs menu
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".menu_Cabs"))).click();

        // 👉 Click From field
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'From')]"))).click();

        // 👉 Enter city
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='From']"))).sendKeys("Bangalore");

        // 👉 Select first suggestion
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[contains(text(),'Bangalore')])[1]"))).click();
    }
}