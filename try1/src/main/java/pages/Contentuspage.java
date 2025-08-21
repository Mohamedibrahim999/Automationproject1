package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Contentuspage {
    private WebDriver driver;

    // Locators
    private By name = By.name("name");
    private By email = By.name("email");
    private By subject = By.name("subject");
    private By textarea = By.id("message");
    private By upload_file = By.name("upload_file");
    private By submit = By.name("submit");

    // Constructor
    public Contentuspage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods to interact with elements
    public void setNameField(String username) {
        driver.findElement(name).sendKeys(username);
    }

    public void setEmailField(String useremail) {
        driver.findElement(email).sendKeys(useremail);
    }

    public void setSubjectField(String usersubject) {
        driver.findElement(subject).sendKeys(usersubject);
    }

    public void setMessageField(String message) {
        driver.findElement(textarea).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        driver.findElement(upload_file).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submit).click();
    }
}
