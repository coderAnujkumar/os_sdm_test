package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SnapdealProductDetailsTest {

    @Test
    public void verifyProductDetailsPage() throws InterruptedException {

        // Step 1: Setup browser
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 2: Open Snapdeal
        driver.get("https://www.snapdeal.com");

        // Step 3: Search product
        driver.findElement(By.id("inputValEnter"))
              .sendKeys("mobile phone");

        driver.findElement(By.className("searchformButton")).click();
        Thread.sleep(5000);

        // Step 4: Click first product
        WebElement firstProduct = driver.findElement(
                By.xpath("(//p[@class='product-title'])[1]"));
        firstProduct.click();

        // Step 5: Switch to product details tab
        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }

        Thread.sleep(5000);

        // Step 6: Verify product name
        WebElement productName =
                driver.findElement(By.xpath("//h1"));
        Assert.assertTrue(productName.isDisplayed(),
                "Product name is not displayed");

        // Step 7: Verify product price
        WebElement productPrice =
                driver.findElement(By.className("payBlkBig"));
        Assert.assertTrue(productPrice.isDisplayed(),
                "Product price is not displayed");

        // Step 8: Verify product description
        WebElement productDescription =
                driver.findElement(By.xpath("//div[contains(@class,'spec-body')]"));
        Assert.assertTrue(productDescription.isDisplayed(),
                "Product description is not displayed");

        // Step 9: Close browser
        driver.quit();
    }
}
