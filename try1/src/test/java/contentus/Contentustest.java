package contentus;

import base.Basetest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Contentuspage;
public class Contentustest extends Basetest {
    @Test
    public void testContactUsForm() {
        driver.findElement(By.linkText("Contact us")).click();

        Contentuspage contactPage = new Contentuspage(driver);

        contactPage.setNameField("Mohamed");
        contactPage.setEmailField("mohamed@test.com");
        contactPage.setSubjectField("Test Automation");
        contactPage.setMessageField("This is a test message");

        // استخدم المسار الكامل
        String filePath = System.getProperty("user.dir") + "/src/main/resources/test-files/Screenshot 2025-08-21 222053.png";
        contactPage.uploadFile(filePath);

        contactPage.clickSubmit();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert text: " + alert.getText());
        alert.accept();
        WebElement successMsg = driver.findElement(By.cssSelector(".status.alert.alert-success"));

        // 🔹 Assertion to check success
        Assert.assertTrue(successMsg.isDisplayed(), "Success message not displayed!");
        Assert.assertEquals(successMsg.getText().trim(),
                "Success! Your details have been submitted successfully.");
    }
}




