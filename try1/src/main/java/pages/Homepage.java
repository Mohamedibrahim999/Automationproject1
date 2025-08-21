package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Homepage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By menCategory = By.cssSelector("a[href='#Men']");
    private By tshirts  = By.cssSelector("a[href='/category_products/3']");
private By contactUsLink = By.linkText("Contact us");
    public Homepage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickMen() {

        driver.findElement(menCategory).click();
    }

    public void clickTshirts() {
        WebElement tshirtLink = wait.until(ExpectedConditions
                .elementToBeClickable(tshirts));
        tshirtLink.click();
    }
    public void clickcontentus (){
        driver.findElement(contactUsLink).click();
    }

}
