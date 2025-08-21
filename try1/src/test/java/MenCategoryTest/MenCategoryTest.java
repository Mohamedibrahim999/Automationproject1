package MenCategoryTest;

import base.Basetest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Homepage;
import pages.MenTshirtsProducts;

public class MenCategoryTest extends Basetest {

    @Test
    public void testAddMenTshirtToCart() {
        Homepage homepage = new Homepage(driver);
        homepage.clickMen();
        homepage.clickTshirts();

        MenTshirtsProducts products = new MenTshirtsProducts(driver);
        products.addFirstProductToCart();


        String message = products.getAddedMessage();


        Assert.assertEquals(message, "Added!", "Product was not added successfully!");
    }
}
