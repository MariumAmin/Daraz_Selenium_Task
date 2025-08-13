package com.daraz.tests;
import com.daraz.pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class DarazTest {
    private WebDriver driver;
    private HomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductDetailsPage productDetailsPage;

    @BeforeTest

    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.daraz.pk/");
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void testSearchAndFilter() {
        // Step 3: Search for "electronics"
        homePage.searchForItem("electronics");
        searchResultsPage = new SearchResultsPage(driver);
        
        // Step 4: Choose a "Brand"
        searchResultsPage.selectBrandFilter("Philips");
        
        // Step 5: Apply price filter
        searchResultsPage.applyPriceFilter("500", "5000");
    }

    @Test(priority = 2)
    public void testProductCount() {
        // Step 6: Find product count
        int productCount = searchResultsPage.getProductCount();
        System.out.println("Number of products found: " + productCount);
        Assert.assertTrue(productCount > 0, "Product count is not greater than 0.");
    }

    @Test(priority = 3)
    public void testFreeShipping() {
        // Step 7: Click on a product
        searchResultsPage.clickFirstProduct();
        productDetailsPage = new ProductDetailsPage(driver);
        
        // Step 8: Check for free shipping
        boolean isFreeShipping = productDetailsPage.isFreeShippingAvailable();
        Assert.assertTrue(isFreeShipping, "Free shipping is not available for the product.");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}