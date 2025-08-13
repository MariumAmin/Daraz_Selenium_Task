package com.daraz.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class SearchResultsPage extends BasePage {
    @FindBy(css = ".ant-checkbox-input")
    private List<WebElement> brandFilters;

    @FindBy(css = ".ant-input-number-input")
    private List<WebElement> priceInputs;

    @FindBy(css = ".ant-btn-primary")
    private WebElement applyFilterButton;

    @FindBy(css = ".gridItem--Ygbrcu4")
    private List<WebElement> productItems;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void selectBrandFilter(String brandName) {
        driver.findElement(By.xpath("//span[text()='" + brandName + "']/../..//input")).click();
    }

    public void applyPriceFilter(String minPrice, String maxPrice) {
        priceInputs.get(0).sendKeys(minPrice);
        priceInputs.get(1).sendKeys(maxPrice);
        applyFilterButton.click();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void clickFirstProduct() {
        if (!productItems.isEmpty()) {
            productItems.get(0).click();
        }
    }
}