package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SnapdealCheckoutTest {

    @Test
    public void proceedToCheckoutTest() throws InterruptedException {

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

        // Step 4: Select first product
        driver.findElement(
                By.xpath("(//p[@class='product-title'])[1]")).click();

        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }
        Thread.sleep(5000);

        // Step 5: Add to cart
        driver.findElement(By.xpath("//span[text()='add to cart']")).click();
        Thread.sleep(5000);

        // Step 6: Proceed to checkout
        driver.findElement(By.xpath("//a[contains(text(),'Proceed')]")).click();
        Thread.sleep(5000);

        // Step 7: Verify checkout page opened
        WebElement checkoutHeader =
                driver.findElement(By.xpath("//span[contains(text(),'Checkout')]"));
        Assert.assertTrue(checkoutHeader.isDisplayed(),
                "Checkout page not displayed");

        // Step 8: Enter shipping details (dummy data)
        driver.findElement(By.id("fullName")).sendKeys("Test User");
        driver.findElement(By.id("address")).sendKeys("Test Address");
        driver.findElement(By.id("zip")).sendKeys("400001");
        driver.findElement(By.id("mobile")).sendKeys("9999999999");

        // Step 9: Continue to payment
        driver.findElement(By.xpath("//button[contains(text(),'Continue')]"))
              .click();
        Thread.sleep(5000);

        // Step 10: Verify payment page
        WebElement paymentSection =
                driver.findElement(By.xpath("//div[contains(text(),'Payment')]"));
        Assert.assertTrue(paymentSection.isDisplayed(),
                "Payment page not reached");

        // Step 11: Close browser
        driver.quit();
    }
}
