package SauceDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class EcommerceSelectProject {

    public static void main(String[] args) {

        // =========================
        // MODULE 1: BROWSER SETUP
        // =========================

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {

            // =========================
            // MODULE 2: NAVIGATE
            // =========================

            driver.get("https://www.saucedemo.com/");

            // =========================
            // MODULE 3: LOGIN
            // =========================

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            System.out.println("Login Successful");

            // =========================
            // MODULE 4: SORT DROPDOWN
            // =========================

            WebElement sortDropdown =
                    driver.findElement(By.className("product_sort_container"));

            Select select = new Select(sortDropdown);

            select.selectByVisibleText("Price (low to high)");
            System.out.println("Selected by Visible Text");

            select.selectByValue("hilo");
            System.out.println("Selected by Value");

            select.selectByIndex(0);
            System.out.println("Selected by Index");

            WebElement selectedOption = select.getFirstSelectedOption();
            System.out.println("Currently Selected: "
                    + selectedOption.getText());

            // =========================
            // MODULE 5: ADD PRODUCT
            // =========================

            driver.findElement(
                    By.xpath("(//button[contains(text(),'Add to cart')])[1]"))
                    .click();

            System.out.println("Product Added to Cart");

            driver.findElement(By.className("shopping_cart_link")).click();

            // =========================
            // MODULE 6: CHECKOUT
            // =========================

            driver.findElement(By.id("checkout")).click();

            driver.findElement(By.id("first-name")).sendKeys("Sudarshan");
            driver.findElement(By.id("last-name")).sendKeys("PM");
            driver.findElement(By.id("postal-code")).sendKeys("500001");

            driver.findElement(By.id("continue")).click();
            driver.findElement(By.id("finish")).click();

            // =========================
            // MODULE 7: VALIDATION
            // =========================

            String successMessage =
                    driver.findElement(By.className("complete-header")).getText();

            if (successMessage.equals("Thank you for your order!")) {
                System.out.println("Order Completed Successfully ✅");
            } else {
                System.out.println("Order Failed ❌");
            }

        } catch (Exception e) {

            System.out.println("Test Failed: " + e.getMessage());
            e.printStackTrace();

        } finally {

            // Close Browser
            driver.quit();
            System.out.println("Browser Closed");

        }
    }
}
