package com.daraz.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {
    @FindBy(xpath = "//div[contains(text(), 'Free Shipping') or contains(text(), 'free shipping')]")
    private WebElement freeShippingText;

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFreeShippingAvailable() {
        try {
            return freeShippingText.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}