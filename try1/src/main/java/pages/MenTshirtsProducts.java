package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MenTshirtsProducts {
    private WebDriver driver;
    private By firstProductAddToCart = By.cssSelector("a[data-product-id='2']");
    private By addedMessage = By.cssSelector("h4.modal-title.w-100");

    public MenTshirtsProducts(WebDriver driver) {
        this.driver = driver;
    }

    public void addFirstProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ Try to close ad iframe if present
        try {
            driver.switchTo().frame("aswift_1");
            WebElement closeBtn = driver.findElement(By.cssSelector("button[aria-label='Close']"));
            closeBtn.click();
            driver.switchTo().defaultContent(); // return to main page
        } catch (NoSuchFrameException | NoSuchElementException | ElementClickInterceptedException e) {
            driver.switchTo().defaultContent(); // even if fail, go back to main content
        }

        // ✅ Now wait until the "Add to Cart" button is clickable
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(firstProductAddToCart));
        addButton.click();
    }

    public String getAddedMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addedMessage)).getText();
    }
}
