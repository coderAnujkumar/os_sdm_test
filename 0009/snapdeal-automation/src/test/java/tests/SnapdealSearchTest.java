package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SnapdealSearchTest {

    @Test
    public void searchMobilePhoneTest() throws InterruptedException {

        // Step 1: Setup browser
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 2: Open Snapdeal
        driver.get("https://www.snapdeal.com");

        // Step 3: Enter search keyword
        String searchKeyword = "mobile phone";
        driver.findElement(By.id("inputValEnter"))
              .sendKeys(searchKeyword);

        // Step 4: Click search button
        driver.findElement(By.className("searchformButton")).click();

        // Step 5: Wait for results to load
        Thread.sleep(5000);

        // Step 6: Capture all product titles
        List<WebElement> productTitles =
                driver.findElements(By.xpath("//p[@class='product-title']"));

        // Step 7: Validate results are not empty
        Assert.assertTrue(productTitles.size() > 0,
                "No search results displayed");

        // Step 8: Validate relevance of results
        for (WebElement product : productTitles) {
            String title = product.getText().toLowerCase();
            Assert.assertTrue(
                    title.contains("mobile") || title.contains("phone"),
                    "Irrelevant product found: " + title
            );
        }

        // Step 9: Close browser
        driver.quit();
    }
}
