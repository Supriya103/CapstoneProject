package tests;

import org.testng.annotations.Test;

import capstone_Project.NewProductsPage;

public class NewProductsTest extends BaseTest{

    @Test
    public void testNewProductsPage() {
        NewProductsPage newProductsPage = new NewProductsPage(driver);

        // Click New Products link
        newProductsPage.clickNewProductsLink();

        // Wait and simulate viewing products
        newProductsPage.waitForNewProductsPage();

        System.out.println("New Products page opened and viewed successfully.");
    }
}
