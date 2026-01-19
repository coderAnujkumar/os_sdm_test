package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SnapdealAddToCartTest {

    @Test
    public void addProductToCartTest() throws InterruptedException {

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
        driver.findElement(
                By.xpath("(//p[@class='product-title'])[1]")).click();

        // Step 5: Switch to product tab
        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }
        Thread.sleep(5000);

        // Step 6: Click Add to Cart
        driver.findElement(By.xpath("//span[text()='add to cart']"))
              .click();
        Thread.sleep(5000);

        // Step 7: Verify product added message
        WebElement cartHeader =
                driver.findElement(By.className("cart-heading"));
        Assert.assertTrue(cartHeader.isDisplayed(),
                "Product not added to cart");

        // Step 8: Verify product quantity
        WebElement quantity =
                driver.findElement(By.className("item-quantity"));
        Assert.assertEquals(quantity.getAttribute("value"), "1",
                "Product quantity is incorrect");

        // Step 9: Verify total price is displayed
        WebElement totalPrice =
                driver.findElement(By.className("you-pay"));
        Assert.assertTrue(totalPrice.isDisplayed(),
                "Total price not displayed");

        // Step 10: Close browser
        driver.quit();
    }
}
