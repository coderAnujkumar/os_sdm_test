package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SnapdealLoginTest {

    @Test
    public void validLoginTest() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.snapdeal.com");

        driver.findElement(By.xpath("//span[text()='Sign In']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='login']")).click();
        Thread.sleep(3000);

        driver.switchTo().frame("loginIframe");

        driver.findElement(By.id("userName"))
                .sendKeys("testuser@example.com");

        driver.findElement(By.id("password"))
                .sendKeys("Test@123");

        driver.findElement(By.id("checkUser")).click();

        Thread.sleep(5000);
        driver.quit();
    }
}
