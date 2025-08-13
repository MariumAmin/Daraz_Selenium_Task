package com.daraz.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    @FindBy(id = "q")
    private WebElement searchInput;

    @FindBy(css = ".search-box__button--1oH7")
    private WebElement searchButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchForItem(String item) {
        searchInput.sendKeys(item);
        searchButton.click();
    }
}